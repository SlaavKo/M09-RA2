public class Forquilla {
    private final int LLUIRE = -1;
    private int propietari;
    private int num;

    public Forquilla(int num) {
        this.propietari = LLUIRE;
        this.num = num;
    }

    public int getPropietari() { return propietari; } 
    public void setPropietari(int propietari) { this.propietari = propietari; } 
    
    public int getNumero() { return num; }
    public void setNumero(int num) { this.num = num; }
}
