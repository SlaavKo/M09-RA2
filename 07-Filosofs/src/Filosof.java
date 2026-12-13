import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random rnd;

    public Filosof(String nom) {
        super(nom);
        gana = 0;
        rnd = new Random();
    }

    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public void setForquillaEsquerra(Forquilla f) { forquillaEsquerra = f; }
    public void setForquillaDreta(Forquilla f) { forquillaDreta = f; }

    public void menjar() throws InterruptedException {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.printf("Filòsof: %s agafa la forquilla esquerra %s\n", getName(), forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.printf("Filòsof: %s agafa la forquilla dreta %s\n", getName(), forquillaDreta.getNumero());
                    System.out.printf("Filòsof: %s menja\n", getName());
                    sleep(1000 + rnd.nextInt(1001));

                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    System.out.printf("Filòsof: %s ha acabat de menjar\n", getName());
                    gana = 0;
                    haMenjat = true;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.printf("Filòsof: %s deixa l'esquerra(%s) i espera (dreta ocupada)\n", getName(), forquillaEsquerra.getNumero());
                }
            }

            if (!haMenjat) {
                gana++;
                System.out.printf("Filòsof: %s gana=%d\n", getName(), gana);
                sleep(500 + rnd.nextInt(501));
            }
        }
    }

    public void pensar() throws InterruptedException {
        System.out.printf("Filòsof: %s pensant\n", getName());
        sleep(1000 + rnd.nextInt(1001));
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
}