package task11;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Task11Main{
    
    public static void main(String[] args) {
        Instant webinar = Instant.parse("2024-06-15T12:00:00Z");
        ZoneId[] zones = {
            ZoneId.of("Asia/Novosibirsk"),
            ZoneId.of("Europe/Berlin"),
            ZoneId.of("America/New_York")
        };

        for(ZoneId item : zones){
            ZonedDateTime displatTime = webinar.atZone(item);
            System.out.println("zone : " + item + ", time : " + displatTime + "\ncheck : " +
            displatTime.toInstant().equals(webinar));
        }
        
        LocalDateTime localStart = LocalDateTime.of(2024, 6, 16, 12, 0);
        ZoneId serverZone = ZoneId.systemDefault();
        ZonedDateTime localTime = localStart.atZone(serverZone);
        Instant serverInstant = localTime.toInstant();
        System.out.println("serverZone : " + serverZone + ", severInstant : " + serverInstant);
    }
}
/*
Instant — конкретный момент на шкале времени.
*/
