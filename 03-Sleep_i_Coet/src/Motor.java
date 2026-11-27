package src;
import java.util.Random;

public class Motor extends Thread {
    private final int id;
    private int potenciaActual = 0;
    private int potenciaObjectiu = 0;
    private boolean haArrancat = false;
    private final Object lock = new Object();
    private final Random random = new Random();

    public Motor(int id) {
        super("Motor " + id);
        this.id = id;
    }

    public void setPotencia(int p) {
        synchronized (lock) {
            this.potenciaObjectiu = p;
            if (p > 0) {
                this.haArrancat = true;
            }
            lock.notifyAll();
        }
    }

    @Override
    public void run() {
        while (true) {
            int objectiu;
            int actual;
            boolean arrancat;

            synchronized (lock) {
                objectiu = this.potenciaObjectiu;
                actual = this.potenciaActual;
                arrancat = this.haArrancat;

                if (arrancat && objectiu == 0 && actual == 0) {
                    break;
                }
            }

            if (actual < objectiu) {
                dormirAleatori();
                synchronized (lock) {
                    if (potenciaActual < potenciaObjectiu) {
                        potenciaActual++;
                        System.out.printf("Motor %d: Incre. Objectiu: %d Actual: %d%n",
                                id, potenciaObjectiu, potenciaActual);
                        if (potenciaActual == potenciaObjectiu) {
                            System.out.printf("Motor %d: FerRes Objectiu: %d Actual: %d%n",
                                    id, potenciaObjectiu, potenciaActual);
                        }
                    }
                }
            } else if (actual > objectiu) {
                dormirAleatori();
                synchronized (lock) {
                    if (potenciaActual > potenciaObjectiu) {
                        potenciaActual--;
                        System.out.printf("Motor %d: Decre. Objectiu: %d Actual: %d%n",
                                id, potenciaObjectiu, potenciaActual);
                        if (potenciaActual == potenciaObjectiu) {
                            System.out.printf("Motor %d: FerRes Objectiu: %d Actual: %d%n",
                                    id, potenciaObjectiu, potenciaActual);
                        }
                    }
                }
            } else {
                synchronized (lock) {
                    try {
                        lock.wait(200);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }
    }

    private void dormirAleatori() {
        int ms = 1000 + random.nextInt(1001); 
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}