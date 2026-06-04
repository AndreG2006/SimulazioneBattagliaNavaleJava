public class Posizione{
    private int posX;
    private int posY;
    public Posizione(int posX, int posY){
        this.posX = posX;
        this.posY = posY;
    }
    public int getPosX() {
        return posX;
    }
    public int getPosY() {
        return posY;
    }

    @Override
    public String toString() {
        return posX + ";" +posY;
    }
}