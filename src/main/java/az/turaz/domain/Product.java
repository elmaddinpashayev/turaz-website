package az.turaz.domain;

import az.turaz.support.Lang;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @Column(nullable = false, unique = true, length = 140)
    private String slug;

    @NotBlank
    @Column(name = "name_az", nullable = false, length = 160)
    private String nameAz;
    @Column(name = "name_en", length = 160)
    private String nameEn;
    @Column(name = "name_ru", length = 160)
    private String nameRu;

    @Column(name = "description_az", columnDefinition = "text")
    private String descriptionAz;
    @Column(name = "description_en", columnDefinition = "text")
    private String descriptionEn;
    @Column(name = "description_ru", columnDefinition = "text")
    private String descriptionRu;

    /** Spesifikasiya setirleri - alici ucun en vacib hisse. */
    @Column(length = 200)
    private String varieties;
    @Column(length = 80)
    private String caliber;
    @Column(length = 60)
    private String brix;
    @Column(length = 120)
    private String packaging;
    @Column(name = "storage_conditions", length = 120)
    private String storageConditions;
    @Column(name = "pallet_weight", length = 60)
    private String palletWeight;

    @Column(name = "cover_image", length = 255)
    private String coverImage;

    /** Kartin fon rengi - sekil olmayanda istifade olunur. */
    @Column(name = "accent_color", length = 20)
    private String accentColor = "#16412F";

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    public String getName() {
        return Lang.pick(nameAz, nameEn, nameRu);
    }

    public String getDescription() {
        return Lang.pick(descriptionAz, descriptionEn, descriptionRu);
    }
}
