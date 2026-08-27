package az.turaz.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Ünvan, telefon, e-poct, sosial linkler, hero rəqəmleri - hamisi burada. */
@Getter
@Setter
@Entity
@Table(name = "site_settings")
public class SiteSetting extends BaseEntity {

    @Column(name = "setting_key", nullable = false, unique = true, length = 80)
    private String settingKey;

    @Column(name = "setting_value", columnDefinition = "text")
    private String settingValue;

    @Column(length = 200)
    private String label;
}
