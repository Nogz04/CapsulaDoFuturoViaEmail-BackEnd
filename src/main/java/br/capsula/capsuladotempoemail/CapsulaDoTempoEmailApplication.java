package br.capsula.capsuladotempoemail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CapsulaDoTempoEmailApplication {

    public static void main(String[] args) {
        SpringApplication.run(CapsulaDoTempoEmailApplication.class, args);
    }

}
