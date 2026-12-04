public class Compte {
    private static Compte compte;
    private float saldo;

    private Compte() { saldo = 0; }


    public static synchronized Compte getCompte() {
        if(compte == null) compte = new Compte();
        return compte;
    }

    public float getSaldo() { return saldo; }

    public void setSaldo(float saldo) { this.saldo = saldo; }
}
