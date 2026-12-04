public class Associacio {
    private int numSocis;
    private Soci socis[];

    public static void main(String[] args) {
        Associacio a = new Associacio();
        a.iniciaCompteTempsSocis();
        a.esperaPeriodeSocis();
        a.mostraBalancComptes();

    }

    public Associacio() {
        numSocis = 1000;
        socis = new Soci[numSocis];
        int i = 0;
        while (i < 1000) {
            socis[i] = new Soci("Soci-" + i);
            i++;
        }

    }

    public void iniciaCompteTempsSocis() {
        for(Soci s : socis) {
            s.start();
        }
    }

    public void esperaPeriodeSocis() {
        for(Soci s : socis) {
            try {
                s.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void mostraBalancComptes() {
        Compte compte = socis[0].getCompte();
        System.out.printf("Saldo: %.2f", compte.getSaldo());
    }


}
