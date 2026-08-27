package az.turaz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import az.turaz.config.StorageProperties;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class TurazApplication {
    public static void main(String[] args) {
        SpringApplication.run(TurazApplication.class, args);
    }
}
