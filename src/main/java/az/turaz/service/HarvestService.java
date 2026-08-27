package az.turaz.service;

import az.turaz.domain.HarvestWindow;
import az.turaz.repository.HarvestWindowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HarvestService {

    private final HarvestWindowRepository repository;
    private final ProductService productService;

    public List<HarvestWindow> calendar() {
        return repository.findAllByOrderBySortOrderAscIdAsc();
    }

    public HarvestWindow byId(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Setir tapilmadi: " + id));
    }

    @Transactional
    public HarvestWindow save(Long id, Long productId, Integer startMonth, Integer endMonth, Integer sortOrder) {
        HarvestWindow entity = id == null ? new HarvestWindow() : byId(id);
        entity.setProduct(productService.byId(productId));
        entity.setStartMonth(clamp(startMonth));
        entity.setEndMonth(clamp(endMonth));
        entity.setSortOrder(sortOrder == null ? 0 : sortOrder);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private int clamp(Integer month) {
        if (month == null) {
            return 1;
        }
        return Math.max(1, Math.min(12, month));
    }
}
