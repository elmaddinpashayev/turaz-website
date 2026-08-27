package az.turaz.service;

import az.turaz.domain.Product;
import az.turaz.repository.HarvestWindowRepository;
import az.turaz.repository.ProductRepository;
import az.turaz.support.Slugs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository repository;
    private final HarvestWindowRepository harvestRepository;
    private final StorageService storage;

    public List<Product> activeProducts() {
        return repository.findByActiveTrueOrderBySortOrderAscIdAsc();
    }

    public List<Product> all() {
        return repository.findAllByOrderBySortOrderAscIdAsc();
    }

    public Product bySlug(String slug) {
        return repository.findBySlug(slug)
                .orElseThrow(() -> new IllegalArgumentException("Mehsul tapilmadi: " + slug));
    }

    public Product byId(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Mehsul tapilmadi: " + id));
    }

    public long countActive() {
        return repository.countByActiveTrue();
    }

    @Transactional
    public Product save(Product form, MultipartFile cover) {
        Product entity = form.getId() == null ? new Product() : byId(form.getId());

        entity.setNameAz(form.getNameAz());
        entity.setNameEn(form.getNameEn());
        entity.setNameRu(form.getNameRu());
        entity.setDescriptionAz(form.getDescriptionAz());
        entity.setDescriptionEn(form.getDescriptionEn());
        entity.setDescriptionRu(form.getDescriptionRu());
        entity.setVarieties(form.getVarieties());
        entity.setCaliber(form.getCaliber());
        entity.setBrix(form.getBrix());
        entity.setPackaging(form.getPackaging());
        entity.setStorageConditions(form.getStorageConditions());
        entity.setPalletWeight(form.getPalletWeight());
        entity.setAccentColor(form.getAccentColor());
        entity.setSortOrder(form.getSortOrder() == null ? 0 : form.getSortOrder());
        entity.setActive(form.isActive());
        entity.setSlug(uniqueSlug(form.getSlug(), form.getNameAz(), entity.getId()));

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
        Product product = byId(id);
        harvestRepository.deleteByProductId(id);
        storage.delete(product.getCoverImage());
        repository.delete(product);
    }

    private String uniqueSlug(String requested, String fallbackName, Long currentId) {
        String base = Slugs.of(requested == null || requested.isBlank() ? fallbackName : requested);
        if (base.isBlank()) {
            base = "mehsul";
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
