package src;
import java.util.Scanner;

public class Coet {
    private static final int NUM_MOTORS = 4;
    private final Motor[] motors = new Motor[NUM_MOTORS];

    public Coet() {
        for (int i = 0; i < NUM_MOTORS; i++) {
            motors[i] = new Motor(i);
        }
    }

    public boolean passaAPotencia(int p) {
        if (p < 0 || p > 10) {
            System.err.println("Error: la potencia ha d'estar entre 0 i 10.");
            return false;
        }
        System.out.println("Passant a potencia " + p);
        for (Motor m : motors) {
            m.setPotencia(p);
        }
        return true;
    }

    public void arranca() {
        for (Motor m : motors) {
            m.start();
        }
    }

    public void esperarFiMotors() {
        for (Motor m : motors) {
            try {
                m.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        Coet coet = new Coet();
        coet.arranca();

        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNext()) {
                if (!scanner.hasNextInt()) {
                    System.err.println("Error: introdueix un numero enter entre 0 i 10.");
                    scanner.next();
                    continue;
                }
                int potencia = scanner.nextInt();
                if (!coet.passaAPotencia(potencia)) {
                    continue;
                }
                if (potencia == 0) {
                    coet.esperarFiMotors();
                    break;
                }
            }
        }
    }
}