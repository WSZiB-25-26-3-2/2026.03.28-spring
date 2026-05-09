package pl.edu.wszib.spring.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class Watek {

    @Scheduled(cron = "0 0/15 20 * * ?")
    public void zadanie() {
        System.out.println(LocalDateTime.now());
        System.out.println("cos sie dzieje w tle co ileś czasu !!!");
    }
}
