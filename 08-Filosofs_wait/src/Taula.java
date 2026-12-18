public class Taula {
    private Filosof[] filosofs;
    private Forquilla[] forquilles;


    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }

    public Taula(int numFilosofs) {
        filosofs = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];


        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            filosofs[i] = new Filosof(i);
            filosofs[i].setForquillaEsquerra(forquilles[i]);
            filosofs[i].setForquillaDreta(forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {
        for (int i = 0; i < filosofs.length; i++) {
            System.out.printf("Comensal:Fil %s esq: %s dret: %s", filosofs[i].getComensal(), filosofs[i].getForquillaEsquerra().getNumero(), filosofs[i].getForquillaDreta().getNumero());
        }
        System.out.println("--------------------------");
    }

    public void cridarATaula() {
        for (Filosof f : filosofs) {
            f.start();
        }
    }

}