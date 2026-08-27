package az.turaz.repository;

import az.turaz.domain.NewsPost;
import az.turaz.domain.PostStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface NewsPostRepository extends JpaRepository<NewsPost, Long> {

    Optional<NewsPost> findBySlug(String slug);

    boolean existsBySlug(String slug);

    Page<NewsPost> findByStatusOrderByPublishedAtDesc(PostStatus status, Pageable pageable);

    List<NewsPost> findTop3ByStatusOrderByPublishedAtDesc(PostStatus status);

    Optional<NewsPost> findBySlugAndStatus(String slug, PostStatus status);

    long countByStatus(PostStatus status);

    @Query("""
           select n from NewsPost n
           where lower(n.titleAz) like lower(concat('%', :q, '%'))
              or lower(coalesce(n.titleEn, '')) like lower(concat('%', :q, '%'))
              or lower(coalesce(n.titleRu, '')) like lower(concat('%', :q, '%'))
           """)
    Page<NewsPost> search(String q, Pageable pageable);
}
