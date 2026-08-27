package az.turaz.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "turaz.storage")
public class StorageProperties {

    /** Yuklenen fayllarin saxlanildigi qovluq. */
    private String location = "uploads";

    /** Maksimum sekil olcusu (bayt). */
    private long maxImageBytes = 5L * 1024 * 1024;
}
