package az.turaz.service;

import az.turaz.domain.NewsPost;
import az.turaz.domain.PostStatus;
import az.turaz.repository.NewsPostRepository;
import az.turaz.support.Slugs;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NewsService {

    private final NewsPostRepository repository;
    private final StorageService storage;

    public Page<NewsPost> published(int page, int size) {
        return repository.findByStatusOrderByPublishedAtDesc(PostStatus.PUBLISHED, PageRequest.of(page, size));
    }

    public List<NewsPost> latest() {
        return repository.findTop3ByStatusOrderByPublishedAtDesc(PostStatus.PUBLISHED);
    }

    public NewsPost publishedBySlug(String slug) {
        return repository.findBySlugAndStatus(slug, PostStatus.PUBLISHED)
                .orElseThrow(() -> new IllegalArgumentException("Xeber tapilmadi: " + slug));
    }

    public Page<NewsPost> adminList(String query, Pageable pageable) {
        if (query != null && !query.isBlank()) {
            return repository.search(query.trim(), pageable);
        }
        return repository.findAll(pageable);
    }

    public NewsPost byId(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Xeber tapilmadi: " + id));
    }

    public long countByStatus(PostStatus status) {
        return repository.countByStatus(status);
    }

    @Transactional
    public NewsPost save(NewsPost form, org.springframework.web.multipart.MultipartFile cover) {
        NewsPost entity = form.getId() == null ? new NewsPost() : byId(form.getId());

        entity.setTitleAz(form.getTitleAz());
        entity.setTitleEn(form.getTitleEn());
        entity.setTitleRu(form.getTitleRu());
        entity.setSummaryAz(form.getSummaryAz());
        entity.setSummaryEn(form.getSummaryEn());
        entity.setSummaryRu(form.getSummaryRu());
        entity.setBodyAz(form.getBodyAz());
        entity.setBodyEn(form.getBodyEn());
        entity.setBodyRu(form.getBodyRu());
        entity.setCategory(form.getCategory());
        entity.setStatus(form.getStatus() == null ? PostStatus.DRAFT : form.getStatus());
        entity.setPublishedAt(form.getPublishedAt() == null ? LocalDate.now() : form.getPublishedAt());
        entity.setSlug(uniqueSlug(form.getSlug(), form.getTitleAz(), entity.getId()));

        if (cover != null && !cover.isEmpty()) {
            String stored = storage.store(cover);
            if (stored != null) {
                storage.delete(entity.getCoverImage());
                entity.setCoverImage(stored);
            }
        }
        return repository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        NewsPost post = byId(id);
        storage.delete(post.getCoverImage());
        repository.delete(post);
    }

    @Transactional
    public void toggleStatus(Long id) {
        NewsPost post = byId(id);
        post.setStatus(post.isPublished() ? PostStatus.DRAFT : PostStatus.PUBLISHED);
        if (post.isPublished() && post.getPublishedAt() == null) {
            post.setPublishedAt(LocalDate.now());
        }
    }

    private String uniqueSlug(String requested, String fallbackTitle, Long currentId) {
        String base = Slugs.of(requested == null || requested.isBlank() ? fallbackTitle : requested);
        if (base.isBlank()) {
            base = "xeber";
        }
        String candidate = base;
        int i = 2;
        while (true) {
            var existing = repository.findBySlug(candidate);
            if (existing.isEmpty() || existing.get().getId().equals(currentId)) {
                return candidate;
            }
            candidate = base + "-" + i++;
        }
    }
}
