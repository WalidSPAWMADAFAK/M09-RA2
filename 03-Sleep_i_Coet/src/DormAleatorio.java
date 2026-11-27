package src;
import java.util.Random;

public class DormAleatorio extends Thread {
    private final long instanteCreacion;
    private final Random random = new Random();

    public DormAleatorio(String nom) {
        super(nom);
        this.instanteCreacion = System.currentTimeMillis();
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int intervalAleatori = 10 + random.nextInt(991); // entre 10 y 1000 ms
            long totalTemps = System.currentTimeMillis() - instanteCreacion;

            System.out.printf("%s (%d) a dormir %4dms total %5dms%n",
                    getName(), i, intervalAleatori, totalTemps);

            try {
                Thread.sleep(intervalAleatori);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(getName() + " interrumput.");
                return;
            }
        }
    }

    public static void main(String[] args) {
        DormAleatorio joan = new DormAleatorio("Joan");
        DormAleatorio pep = new DormAleatorio("Pep");

        joan.start();
        pep.start();

        System.out.println("-- Fi de main ----------");
    }
}