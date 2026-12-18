import java.util.Random;

public class Filosof extends Thread {
    private final int numero;
    private final Forquilla forquillaEsquerra;
    private final Forquilla forquillaDreta;
    private final Random random = new Random();
    private int gana;

    public Filosof(int numero, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        super("Fil" + numero);
        this.numero = numero;
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
        this.gana = 0;
    }

    public int getNumero() {
        return numero;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    public void agafarForquillaEsquerra() throws InterruptedException {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait(esperaAleatoriaMs(500, 1000));
            }
            forquillaEsquerra.setPropietari(numero);
        }
    }

    public boolean agafarForquillaDreta() throws InterruptedException {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla dreta en mans de:" + forquillaDreta.getPropietari());
                return false;
            }
            forquillaDreta.setPropietari(numero);
            return true;
        }
    }

    public void agafarForquilles() throws InterruptedException {
        while (true) {
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) {
                System.out.println(
                    getName() + " té forquilles esq(" + forquillaEsquerra.getNumero() +
                    ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana
                );
                return;
            }
            synchronized (forquillaEsquerra) {
                if (forquillaEsquerra.getPropietari() == numero) {
                    forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                    forquillaEsquerra.notifyAll();
                }
            }
            synchronized (this) {
                wait(esperaAleatoriaMs(500, 1000));
            }
        }
    }

    public void menjar() throws InterruptedException {
        System.out.println(getName() + " menja");
        Thread.sleep(esperaAleatoriaMs(1000, 2000));
        gana++;
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void dixarForquilles() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == numero) {
                forquillaDreta.setPropietari(Forquilla.LLIURE);
                forquillaDreta.notifyAll();
            }
        }
        synchronized (forquillaEsquerra) {
            if (forquillaEsquerra.getPropietari() == numero) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }
        }
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        Thread.sleep(esperaAleatoriaMs(1000, 2000));
    }

    private long esperaAleatoriaMs(int minMs, int maxMs) {
        return minMs + random.nextInt(maxMs - minMs + 1);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                agafarForquilles();
                menjar();
                dixarForquilles();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
