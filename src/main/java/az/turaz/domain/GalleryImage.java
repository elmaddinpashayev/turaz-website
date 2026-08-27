package az.turaz.domain;

import az.turaz.support.Lang;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "gallery_images")
public class GalleryImage extends BaseEntity {

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "caption_az", length = 200)
    private String captionAz;
    @Column(name = "caption_en", length = 200)
    private String captionEn;
    @Column(name = "caption_ru", length = 200)
    private String captionRu;

    /** bag / anbar / qablasdirma / ixrac */
    @Column(length = 60)
    private String album;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    public String getCaption() {
        return Lang.pick(captionAz, captionEn, captionRu);
    }
}
