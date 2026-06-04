import javax.swing.*;
import java.awt.*;

public class GestoreSpari {
    Navi navi;
    JButton[][] bottoniPlayer;
    JButton[][] bottoniOpponent;
    BattagliaNavale frame;
    public GestoreSpari(Navi navi, JButton[][] bottoniPlayer, JButton[][] bottoniOpponent, BattagliaNavale frame){
        this.navi = navi;
        this.bottoniPlayer = bottoniPlayer;
        this.bottoniOpponent = bottoniOpponent;
        this.frame = frame;
    }

    public void gestisciInformazioniSparoInviato(Posizione posizioneSparo, String messaggio){
        JButton bottoneColpitoOpponentSide = bottoniOpponent[posizioneSparo.getPosY()][posizioneSparo.getPosX()];
        switch(messaggio){
            case "Acqua":
                setStatoBottoneColpito(bottoneColpitoOpponentSide, ".");
                JOptionPane.showMessageDialog(frame, "Acqua");
                break;
            case "Colpito":
                setStatoBottoneColpito(bottoneColpitoOpponentSide, "X");
                bottoneColpitoOpponentSide.setBackground(Color.red);
                JOptionPane.showMessageDialog(frame, "Colpito");
                break;
            case "Affondata":
                setStatoBottoneColpito(bottoneColpitoOpponentSide, "X");
                bottoneColpitoOpponentSide.setBackground(Color.red);
                JOptionPane.showMessageDialog(frame, "Affondato");
                break;
        }
    }
    public String gestisciSparoRicevuto(Posizione posizioneSparo){
        JButton bottoneColpitoPlayerSide = bottoniPlayer[posizioneSparo.getPosY()][posizioneSparo.getPosX()];
        if(bottoneColpitoPlayerSide.getBackground() == Color.cyan){
            return "Acqua";
        }else{
            Nave naveColpita = null;
            for(int i = 0; i < Navi.DIMENSIONE; i++){
                if(navi.getNave(i).getNomeAbbreviato().equals(bottoneColpitoPlayerSide.getText())){
                    naveColpita = navi.getNave(i);
                    System.out.println(naveColpita.getNomeAbbreviato());
                    break;
                }
            }

            naveColpita.getPezzoDellaNave(posizioneSparo).setColpito(true);

            if(naveColpita.isAffondata()){
                return "Affondata";
            }else{
                return "Colpito";
            }
        }
    }

    private void setStatoBottoneColpito(JButton bottoneColpito, String stato){
        bottoneColpito.setText(stato);
        bottoneColpito.setEnabled(false);
    }

    public boolean isGameOver(){
        for(int i = 0; i < Navi.DIMENSIONE; i++){
            if(!navi.getNave(i).isAffondata()){
                return false;
            }
        }
        return true;
    }
}
