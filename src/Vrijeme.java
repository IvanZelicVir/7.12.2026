import java.time.LocalDateTime;

public class Vrijeme {

    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan: " + dt.getDayOfMonth());
        System.out.println("Mjesec: " + dt.getMonthValue());
        System.out.println("Sat: " + dt.getHour() + ":" + dt.getMinute() + ":" + dt.getSecond());
        System.out.println("Trenutno vrijeme: " + dt);


    }

}
