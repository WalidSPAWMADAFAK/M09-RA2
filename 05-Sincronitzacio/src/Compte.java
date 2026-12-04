public class Compte {

    private static volatile Compte instancia;
    private float saldo;

    private Compte() {
        this.saldo = 0f;
    }

    public static Compte getInstance() {
        if (instancia == null) {
            synchronized (Compte.class) {
                if (instancia == null) {
                    instancia = new Compte();
                }
            }
        }
        return instancia;
    }

    public synchronized float getSaldo() {
        return saldo;
    }

    public synchronized void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public synchronized void ingressar(float quantitat) {
        this.saldo += quantitat;
    }

    public synchronized void retirar(float quantitat) {
        this.saldo -= quantitat;
    }
}