import java.awt.*;
public class Navi {
    private final Nave[] arrayNavi;
    public final static int DIMENSIONE = 10;
    private int torDisponibili;
    private int incDisponibili;
    private int corDisponibili;
    private int porDisponibili;
    private int totaleDisponibili;

    public Navi(int tor, int inc, int cor, int por){
        arrayNavi = new Nave[DIMENSIONE];
        generaArray(tor,inc,cor,por);
        torDisponibili = tor;
        incDisponibili = inc;
        corDisponibili = cor;
        porDisponibili = por;
        totaleDisponibili = tor+inc+cor+por;
    }
    private void generaArray(int tor, int inc, int cor, int por){
        int cont = 0;
        for (int i = 0; i < tor; i++) {
            arrayNavi[cont] = new Nave("Torpediniere", 2, "T" +(i+1), Color.magenta);
            cont++;
        }
        for (int i = 0; i < inc; i++) {
            arrayNavi[cont] = new Nave("Incrociatore", 3, "I"+ (i+1), Color.gray);
            cont++;
        }
        for (int i = 0; i < cor; i++) {
            arrayNavi[cont] = new Nave("Corazzata", 4, "C" + (i+1), Color.green);
            cont++;
        }
        for (int i = 0; i < por; i++) {
            arrayNavi[cont] = new Nave("Portaerei", 6, "P" + (i+1), Color.yellow);
            cont++;
        }
    }
    public void diminuisciDisponibilita(String nomeNave){
        switch(nomeNave){
            case "Torpediniere":
                torDisponibili--;
                totaleDisponibili --;
                break;
            case "Incrociatore":
                incDisponibili--;
                totaleDisponibili --;
                break;
            case "Corazzata":
                corDisponibili--;
                totaleDisponibili --;
                break;
            case "Portaerei":
                porDisponibili--;
                totaleDisponibili --;
                break;
        }
    }

    public Nave getNave(int index){
        return arrayNavi[index];
    }
    public int getTorDisponibili() {
        return torDisponibili;
    }
    public int getIncDisponibili() {
        return incDisponibili;
    }
    public int getCorDisponibili() {
        return corDisponibili;
    }
    public int getPorDisponibili() {
        return porDisponibili;
    }
    public int getTotaleDisponibili() {
        return totaleDisponibili;
    }
}

