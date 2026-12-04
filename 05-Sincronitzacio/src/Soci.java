import java.util.Random;

public class Soci extends Thread {
    private Compte compte;
    private float aportacio;
    private int esperaMax = 100;
    private Random rand;
    private int maxAnys;

    public Soci(String nom) {
        super(nom);
        compte = Compte.getCompte();
        aportacio = 10f;
        esperaMax = 100;
        maxAnys = 10;
        rand = new Random();
    }

    public Compte getCompte() { return compte; }

    @Override
    public void run() {
        int any = 0;
        while (any < maxAnys) {
            for(int i = 0; i < 12; i++) {
                synchronized (compte) {
                    if(i % 2 == 0) compte.setSaldo(compte.getSaldo() + aportacio);
                    else compte.setSaldo(compte.getSaldo() - aportacio);
                }

                try {
                    sleep(rand.nextInt(esperaMax));
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }

            }
            any++;
        }
    }
}