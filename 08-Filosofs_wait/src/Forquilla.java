public class Forquilla {
    public static final int LLIURE = -1;
    private int propietari;
    private int num;

    public Forquilla(int num) {
        this.propietari = LLIURE;
        this.num = num;
    }

    public int getPropietari() { return propietari; } 
    public void setPropietari(int propietari) { this.propietari = propietari; } 
    
    public int getNumero() { return num; }
    public void setNumero(int num) { this.num = num; }
}
