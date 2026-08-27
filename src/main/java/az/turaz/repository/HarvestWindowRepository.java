package az.turaz.repository;

import az.turaz.domain.HarvestWindow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HarvestWindowRepository extends JpaRepository<HarvestWindow, Long> {
    List<HarvestWindow> findAllByOrderBySortOrderAscIdAsc();
    void deleteByProductId(Long productId);
}
