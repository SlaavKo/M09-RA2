import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private int comensal;
    Random rnd;

    public Filosof(int comensal) {
        this.comensal = comensal;
        gana = 0;
        rnd = new Random();
    }

    private void pensar() throws InterruptedException {
    
        System.out.printf("Fil%d pensant\n", comensal);
        sleep(1000 + rnd.nextInt(1001));
        
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();
        System.out.printf("Fil%d menja\n", comensal);
        sleep(1000 + rnd.nextInt(1001));

        System.out.printf("Fil%d ha acabat de menjar\n", comensal);
        dixarForquilles();
    }

    private void agafarForquilles() throws InterruptedException {
        while (true) {
            System.out.printf("Fil%d intenta agafar forquilla esquerra\n", comensal);
            agafarForquillaEsquerra();

            if(agafarForquillaDreta()) {
                System.out.printf("Fil%d té forquilles esq(%d) dreta(%d) i gana:%d\n", comensal, forquillaEsquerra.getNumero(), forquillaDreta.getNumero(), gana);
                break;
            } else {
                dixarForquillaEsquerra();
                sleep(500 + rnd.nextInt(501));
            }
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    private void agafarForquillaEsquerra() throws InterruptedException {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.printf("Fil%d espera forquilla esq en mans de: %d\n", comensal, forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();   
            }
            forquillaEsquerra.setPropietari(comensal);
            
        }
    }
    private boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if(forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(comensal);
                return true;
            } else return false;
        }

    }
    
    
    private void dixarForquillaEsquerra() {
        synchronized (forquillaEsquerra) {
    
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
    }

    private void dixarForquillaDreta() {
        synchronized (forquillaDreta) {
    
            forquillaDreta.setPropietari(Forquilla.LLIURE);
    
            forquillaDreta.notifyAll();
        }
    }

    private void dixarForquilles() {
        dixarForquillaDreta();
        dixarForquillaEsquerra();
    }

    public void setForquillaDreta(Forquilla forquilla) { forquillaDreta = forquilla; }

    public void setForquillaEsquerra(Forquilla forquilla) { forquillaEsquerra = forquilla; }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public int getGana() {
        return gana;
    }

    public void setGana(int gana) {
        this.gana = gana;
    }

    public int getComensal() {
        return comensal;
    }

    public void setComensal(int comensal) {
        this.comensal = comensal;
    }
}
