package az.turaz.repository;

import az.turaz.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrueOrderBySortOrderAscIdAsc();
    List<Product> findAllByOrderBySortOrderAscIdAsc();
    Optional<Product> findBySlug(String slug);
    boolean existsBySlug(String slug);
    long countByActiveTrue();
}
