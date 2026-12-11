import java.util.Random;

public class Assistant extends Thread {
    private final Esdeveniment esdeveniment;
    private final Random random = new Random();

    public Assistant(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int prob = random.nextInt(100);
                if (prob < 30) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }
                long pausaMs = random.nextInt(1001);
                Thread.sleep(pausaMs);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}