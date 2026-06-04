import javax.swing.*;
import java.awt.*;
public class PosizionatoreNavi {
    JButton[][] buttons;
    Navi arrayNavi;
    JFrame frame;

    public PosizionatoreNavi(JButton[][] buttons, Navi arrayNavi, JFrame frame){
        this.buttons = buttons;
        this.arrayNavi = arrayNavi;
        this.frame = frame;
    }
    public Posizione posizioneBottonePremuto(JButton bottonePremuto){
        for (int y = 0; y < buttons.length; y++) {
            for (int x = 0; x < buttons[y].length; x++) {
                if(bottonePremuto == buttons[y][x] && bottonePremuto.getBackground() == Color.cyan){
                    riempi(x,y, Color.red, "");
                    return new Posizione(x, y);
                }
            }
        }
        return null;
    }
    public void controlloValiditaAzione(Posizione firstPos, Posizione secondPos){
        int distanzaX = Math.abs(firstPos.getPosX() - secondPos.getPosX());
        int distanzaY = Math.abs(firstPos.getPosY() - secondPos.getPosY());

        if((distanzaX > 0 && distanzaY == 0) || (distanzaX == 0 && distanzaY > 0)){
            int distanzaMaggiore = Math.max(distanzaX, distanzaY) + 1;
            boolean isOrizzontale = distanzaX > 0;
            switch (distanzaMaggiore){
                case 2:
                    posizionaNave("Torpediniere", isOrizzontale, firstPos, secondPos);
                    break;
                case 3:
                    posizionaNave("Incrociatore", isOrizzontale, firstPos, secondPos);
                    break;
                case 4:
                    posizionaNave("Corazzata", isOrizzontale, firstPos, secondPos);
                    break;
                case 6:
                    posizionaNave("Portaerei", isOrizzontale, firstPos, secondPos);
                    break;
                default:
                    reimpostaColoriPosizioni(firstPos, secondPos);
                    mostraMessaggioErrore("Forma non valida");
            }
        }
        else {
            reimpostaColoriPosizioni(firstPos, secondPos);
            mostraMessaggioErrore("Mossa non valida");
        }
    }
    private void posizionaNave(String nomeNave, boolean isOrizzontale, Posizione firstPos, Posizione secondPos) {
        for (int i = 0; i < Navi.DIMENSIONE; i++) {
            if (arrayNavi.getNave(i).getNome().equals(nomeNave) && arrayNavi.getNave(i).isDisponibile()) {
                int cont = 0;
                if (isOrizzontale) {
                    int max = Math.max(firstPos.getPosX(), secondPos.getPosX());
                    int min = Math.min(firstPos.getPosX(), secondPos.getPosX());

                    if (!isOccupato(min, max, firstPos.getPosY(),true)) {
                        while (cont + min <= max) {
                            riempi(max - cont, firstPos.getPosY(), arrayNavi.getNave(i).getColore(), arrayNavi.getNave(i).getNomeAbbreviato());
                            cont++;
                        }
                        arrayNavi.getNave(i).setPosizioniNave(new Posizione(min, firstPos.getPosY()), new Posizione(max, firstPos.getPosY()), true);
                        arrayNavi.diminuisciDisponibilita(nomeNave);
                    } else{
                        reimpostaColoriPosizioni(firstPos, secondPos);
                        mostraMessaggioErrore("Posizione occupata");
                        break;
                    }
                } else {
                    int max = Math.max(firstPos.getPosY(), secondPos.getPosY());
                    int min = Math.min(firstPos.getPosY(), secondPos.getPosY());

                    if (!isOccupato(min, max, firstPos.getPosX(), false)) {
                        while (cont + min <= max) {
                            riempi(firstPos.getPosX(), max - cont, arrayNavi.getNave(i).getColore(), arrayNavi.getNave(i).getNomeAbbreviato());
                            cont++;
                        }
                        arrayNavi.getNave(i).setPosizioniNave(new Posizione(firstPos.getPosX(),min), new Posizione(firstPos.getPosX(), max), false);
                        arrayNavi.diminuisciDisponibilita(nomeNave);
                    } else{
                        reimpostaColoriPosizioni(firstPos, secondPos);
                        mostraMessaggioErrore("Posizione occupata");
                        break;
                    }
                }
                arrayNavi.getNave(i).setDisponibile(false);
                break;
            }else if (i == 9){
                mostraMessaggioErrore("Navi di quel tipo finite!");
            }
            reimpostaColoriPosizioni(firstPos, secondPos);
        }
    }
    private boolean isOccupato(int pos1, int pos2, int posAsse, boolean isOrizzontale){
        if(isOrizzontale){
            for (int i = pos1; i <= pos2; i++) {
                if (buttons[posAsse][i].getBackground() != Color.cyan && buttons[posAsse][i].getBackground() != Color.red) {
                    return true;
                }
            }
        }
        else {
            for (int i = pos1; i <= pos2; i++) {
                if (buttons[i][posAsse].getBackground() != Color.cyan && buttons[i][posAsse].getBackground() != Color.red) {
                    return true;
                }
            }
        }
        return false;
    }
    private void riempi(int x, int y, Color colore, String nome){
        buttons[y][x].setBackground(colore);
        buttons[y][x].setText(nome);
    }
    private void reimpostaColoriPosizioni(Posizione firstPos, Posizione secondPos){
        riempi(firstPos.getPosX(), firstPos.getPosY(), Color.cyan, "");
        riempi(secondPos.getPosX(), secondPos.getPosY(), Color.cyan, "");
    }
    private void mostraMessaggioErrore(String messaggio){
        JOptionPane.showMessageDialog(frame, messaggio);
    }
}

