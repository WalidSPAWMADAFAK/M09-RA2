import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private final List<Assistant> assistents = new ArrayList<>();
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        this.placesDisponibles = placesMaximes;
    }

    public synchronized void ferReserva(Assistant assistant) throws InterruptedException {
        while (placesDisponibles <= 0) {
            wait();
        }
        assistents.add(assistant);
        placesDisponibles--;
        System.out.println(assistant.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistant assistant) {
        if (assistents.remove(assistant)) {
            placesDisponibles++;
            System.out.println(assistant.getName() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        } else {
            System.out.println(assistant.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
        }
    }
}