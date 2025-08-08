package example.testcontainers.azure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class ServiceBusTestcontainer {

    public static void main(String[] args) {
        SpringApplication.run(ServiceBusTestcontainer.class, args);
    }

}
