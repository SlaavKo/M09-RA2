import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private List<Assistent> assistents;
    private int placesDisp;




    public Esdeveniment(int placesMax) {
        assistents = new ArrayList<>();
        placesDisp = placesMax;
    }

    public synchronized void ferReserva(Assistent a) throws InterruptedException {
        while (placesDisp == 0) {
            wait();
        }
        assistents.add(a);
        placesDisp--;
        System.out.printf("%s ha fet una reserva. Places disponibles: %s\n", a.getName(), placesDisp);
    }

    public synchronized void cancelaReserva(Assistent a) {
        if (assistents.contains(a)) {
            assistents.remove(a);
            placesDisp++;
            System.out.printf("%s ha cancel·lat una reserva. Places disponibles: %s\n", a.getName(), placesDisp);
            notifyAll();
        } else System.out.printf("%s no ha pogut cancel·lar una reserva inexistent. Places disponibles: %s\n", a.getName(), placesDisp);
    }
}