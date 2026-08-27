package az.turaz.repository;

import az.turaz.domain.PageContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PageContentRepository extends JpaRepository<PageContent, Long> {
    Optional<PageContent> findByPageKey(String pageKey);
    List<PageContent> findAllByOrderByPageKeyAsc();
}
