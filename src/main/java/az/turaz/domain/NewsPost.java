package az.turaz.domain;

import az.turaz.support.Lang;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "news_posts")
public class NewsPost extends BaseEntity {

    @Column(nullable = false, unique = true, length = 140)
    private String slug;

    @NotBlank
    @Column(name = "title_az", nullable = false, length = 220)
    private String titleAz;
    @Column(name = "title_en", length = 220)
    private String titleEn;
    @Column(name = "title_ru", length = 220)
    private String titleRu;

    @Column(name = "summary_az", length = 600)
    private String summaryAz;
    @Column(name = "summary_en", length = 600)
    private String summaryEn;
    @Column(name = "summary_ru", length = 600)
    private String summaryRu;

    @Column(name = "body_az", columnDefinition = "text")
    private String bodyAz;
    @Column(name = "body_en", columnDefinition = "text")
    private String bodyEn;
    @Column(name = "body_ru", columnDefinition = "text")
    private String bodyRu;

    /** Yigim / Ixrac / Investisiya / Elan */
    @Column(length = 60)
    private String category;

    @Column(name = "cover_image", length = 255)
    private String coverImage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PostStatus status = PostStatus.DRAFT;

    @Column(name = "published_at")
    private LocalDate publishedAt;

    public String getTitle() {
        return Lang.pick(titleAz, titleEn, titleRu);
    }

    public String getSummary() {
        return Lang.pick(summaryAz, summaryEn, summaryRu);
    }

    public String getBody() {
        return Lang.pick(bodyAz, bodyEn, bodyRu);
    }

    public boolean isPublished() {
        return status == PostStatus.PUBLISHED;
    }
}
