import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDretra;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random = new Random();

    public Filosof(String nom, Forquilla forquillaEsquerra, Forquilla forquillaDretra) {
        super(nom);
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDretra = forquillaDretra;
        this.gana = 0;
    }

    public Forquilla getForquillaDretra() {
        return forquillaDretra;
    }

    public void setForquillaDretra(Forquilla forquillaDretra) {
        this.forquillaDretra = forquillaDretra;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public int getGana() {
        return gana;
    }

    public void setGana(int gana) {
        this.gana = gana;
    }

    private void dormirAleatori(int minMs, int maxMs) {
        try {
            int temps = minMs + random.nextInt(maxMs - minMs + 1);
            Thread.sleep(temps);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        dormirAleatori(1000, 2000);
    }

    public void menjar() {
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDretra.isEnUs()) {
                    forquillaDretra.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDretra.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");

                    dormirAleatori(1000, 2000);

                    forquillaDretra.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    break;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    dormirAleatori(500, 1000);
                }
            } else {
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                dormirAleatori(500, 1000);
            }
        }
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}