package az.turaz.repository;

import az.turaz.domain.GalleryImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GalleryImageRepository extends JpaRepository<GalleryImage, Long> {
    List<GalleryImage> findAllByOrderBySortOrderAscIdDesc();
    List<GalleryImage> findByAlbumOrderBySortOrderAsc(String album);
}
