package az.turaz.domain;

import az.turaz.support.Lang;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Statik sehifeler: about, quality, career ve s. "key" ile cagirilir. */
@Getter
@Setter
@Entity
@Table(name = "page_contents")
public class PageContent extends BaseEntity {

    @Column(name = "page_key", nullable = false, unique = true, length = 60)
    private String pageKey;

    @Column(name = "title_az", length = 220)
    private String titleAz;
    @Column(name = "title_en", length = 220)
    private String titleEn;
    @Column(name = "title_ru", length = 220)
    private String titleRu;

    @Column(name = "body_az", columnDefinition = "text")
    private String bodyAz;
    @Column(name = "body_en", columnDefinition = "text")
    private String bodyEn;
    @Column(name = "body_ru", columnDefinition = "text")
    private String bodyRu;

    public String getTitle() {
        return Lang.pick(titleAz, titleEn, titleRu);
    }

    public String getBody() {
        return Lang.pick(bodyAz, bodyEn, bodyRu);
    }
}
