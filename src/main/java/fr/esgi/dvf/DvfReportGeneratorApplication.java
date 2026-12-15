// interrupteur général de notre app
package fr.esgi.dvf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // active le reveil qui declenche nos imports auto
public class DvfReportGeneratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(DvfReportGeneratorApplication.class, args);
    }
}