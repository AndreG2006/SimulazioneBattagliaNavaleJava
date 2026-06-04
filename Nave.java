import java.awt.*;
public class Nave {
    private final String nome;
    private final String nomeAbbreviato;
    private final int lunghezza;
    private boolean disponibile;
    private final Color colore;
    private Posizione posizioneInizialeNave;
    private Posizione posizioneFinaleNave;

    public PezzoDellaNave[] pezziDellaNave;
    public Nave(String nome, int lunghezza, String nomeAbbreviato, Color colore){
        this.nome = nome;
        this.lunghezza = lunghezza;
        this.nomeAbbreviato = nomeAbbreviato;
        this.colore = colore;

        pezziDellaNave = new PezzoDellaNave[lunghezza];
        disponibile = true;
    }

    public boolean isAffondata(){ //Se almeno un pezzo della nave non è stato colpito la nave è considerata integra
        for(PezzoDellaNave p : pezziDellaNave){
            if(!p.isColpito()){
                return false;
            }
        }
        return true;
    }

    public void setPosizioniNave(Posizione posizioneInizialeNave, Posizione posizioneFinaleNave, boolean isOrizzonatele){
        this.posizioneInizialeNave = posizioneInizialeNave;
        this.posizioneFinaleNave = posizioneFinaleNave;

        int cont = 0;

        if(isOrizzonatele){
            for(int i = posizioneInizialeNave.getPosX(); i <= posizioneFinaleNave.getPosX(); i++){
                pezziDellaNave[cont] = new PezzoDellaNave(new Posizione(i, posizioneInizialeNave.getPosY()));
                cont++;
            }
        }else{
            for(int i = posizioneInizialeNave.getPosY(); i <= posizioneFinaleNave.getPosY(); i++){
                pezziDellaNave[cont] = new PezzoDellaNave(new Posizione(posizioneInizialeNave.getPosX(), i));
                cont++;
            }
        }
    }

    public String getNome() {
        return nome;
    }
    public String getNomeAbbreviato() {
        return nomeAbbreviato;
    }
    public int getLunghezza() {
        return lunghezza;
    }
    public Color getColore() {
        return colore;
    }
    public boolean isDisponibile() {
        return disponibile;
    }
    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }

    public PezzoDellaNave getPezzoDellaNave(Posizione p){
        System.out.println("Posizione scelta: " +p);
        for(PezzoDellaNave pn : pezziDellaNave){
            System.out.println("Posizione pezzo: " + pn.getPosizionePezzo());
            if(pn.getPosizionePezzo().getPosX() == p.getPosX() && pn.getPosizionePezzo().getPosY() == p.getPosY()){
                return pn;
            }
        }
        return null;
    }
}
