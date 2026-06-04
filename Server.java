import javax.swing.*;
import java.io.*;
import java.net.*;

public class Server extends Thread{
    ServerSocket serverSocket;
    private Socket socket;
    private BattagliaNavale bn;
    private GestoreSpari gs;
    private BufferedWriter bw;
    private BufferedReader br;
    Posizione posizioneSparo;

    public Server(int porta, BattagliaNavale bn, GestoreSpari gs){
        try{
            serverSocket = new ServerSocket(porta);
            System.out.println("Server in attesa di connessione...");

            this.bn = bn;
            bn.setYourTurn(false);

            this.gs=gs;

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void run(){
        try {
            socket = serverSocket.accept();
            OutputStreamWriter osw = new OutputStreamWriter(socket.getOutputStream());
            bw = new BufferedWriter(osw);

            InputStreamReader isr = new InputStreamReader(socket.getInputStream());
            br = new BufferedReader(isr);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Client connesso");

        while (true){
            try {
                String input = br.readLine();
                if(input.equals("Fine")){
                    JOptionPane.showMessageDialog(bn, "Hai vinto!");
                    chiudiConnessione();
                }else{
                    riceviSparo();
                }

                String messaggioDiRisposta = null;
                messaggioDiRisposta = br.readLine();
                System.out.println(messaggioDiRisposta);
                gs.gestisciInformazioniSparoInviato(posizioneSparo, messaggioDiRisposta);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void mandaSparo(Posizione posizioneSparo) {
        this.posizioneSparo = posizioneSparo;
        System.out.println("Mandando posizione: " + posizioneSparo);
        try {
            bw.write(posizioneSparo.toString());
            bw.newLine(); // Importante per inviare una nuova riga
            bw.flush();

            System.out.println("Posizione inviata: " + posizioneSparo);
            bn.setYourTurn(false);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void riceviSparo() {
        try {
            String posizioneRicevutaString = br.readLine();
            System.out.println(posizioneRicevutaString);
            String[] posizioni = posizioneRicevutaString.split(";");
            Posizione posizioneRicevuta = new Posizione(Integer.parseInt(posizioni[0]), Integer.parseInt(posizioni[1]));
            System.out.println("Posizione ricevuta: " + posizioneRicevuta);

            bw.write(gs.gestisciSparoRicevuto(posizioneRicevuta));
            bw.newLine();
            bw.flush();

            if(gs.isGameOver()){
                bw.write("Fine");
                bw.newLine();
                bw.flush();
                JOptionPane.showMessageDialog(bn, "Hai perso!");
                chiudiConnessione();
            }else{
                try {
                    bw.write("Continua");
                    bw.newLine();
                    bw.flush();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        bn.setYourTurn(true);
    }

    public void chiudiConnessione() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
