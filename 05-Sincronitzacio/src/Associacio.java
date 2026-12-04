import java.util.Locale;

public class Associacio {

    private final int numSocis = 1000;
    private final Soci[] socis;

    public Associacio() {
        this.socis = new Soci[numSocis];
    }

    public void iniciaCompteTempsSocis() {
        Compte compte = Compte.getInstance();

        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci(compte);
            socis[i].start();
        }
    }

    public void esperaPeriodeSocis() {
        for (Soci soci : socis) {
            if (soci != null) {
                try {
                    soci.join();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void mostraBalancComptes() {
        float saldoFinal = Compte.getInstance().getSaldo();
        System.out.printf(Locale.forLanguageTag("ca-ES"), "Saldo: %.2f%n", saldoFinal);
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}