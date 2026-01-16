package kh.edu.istad.kafkafirst;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class KafkaFirstApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaFirstApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(KafkaTemplate<String, String> kafkaTemplate) {
        return args -> {
            kafkaTemplate.send("testTopic", "Hello Kafka")
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            System.out.println("Failed to send message: " + ex.getMessage());
                        } else {
                            System.out.println("Message sent successfully");
                        }
                    });
        };
    }
}
