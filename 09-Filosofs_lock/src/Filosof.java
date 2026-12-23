import java.util.Random;

public class Filosof extends Thread {
    private final Forquilla forquillaEsquerra;
    private final Forquilla forquillaDreta;
    private final Random random = new Random();

    private long iniciGana;
    private long fiGana;
    private long gana;

    public Filosof(String nom, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        super(nom);
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(
            getName() + " té forquilles esq(" + forquillaEsquerra.getNum() +
            ") dreta(" + forquillaDreta.getNum() + ")"
        );
    }

    public void dixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        long ganaActual = calcularGana();
        System.out.println(getName() + " menja amb gana " + ganaActual);
        Thread.sleep(esperaAleatoriaMs(1000, 2000));
        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        dixarForquilles();
    }

    public void pensar() throws InterruptedException {
        resetGana();
        System.out.println(getName() + " pensant");
        Thread.sleep(esperaAleatoriaMs(1000, 2000));
    }

    private long esperaAleatoriaMs(int minMs, int maxMs) {
        return minMs + random.nextInt(maxMs - minMs + 1);
    }

    @Override
    public void run() {
        try {
            resetGana();
            while (!Thread.currentThread().isInterrupted()) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

