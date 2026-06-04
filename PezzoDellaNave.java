public class PezzoDellaNave {
    private Posizione posizionePezzo;
    private boolean isColpito;

    public PezzoDellaNave(Posizione posizionePezzo){
        this.posizionePezzo = posizionePezzo;
        isColpito = false;
    }

    public Posizione getPosizionePezzo() {
        return posizionePezzo;
    }
    public boolean isColpito() {
        return isColpito;
    }
    public void setColpito(boolean colpito) {
        isColpito = colpito;
    }
}
