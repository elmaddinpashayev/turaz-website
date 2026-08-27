package az.turaz.service;

import az.turaz.domain.GalleryImage;
import az.turaz.repository.GalleryImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GalleryService {

    private final GalleryImageRepository repository;
    private final StorageService storage;

    public List<GalleryImage> all() {
        return repository.findAllByOrderBySortOrderAscIdDesc();
    }

    public List<GalleryImage> byAlbum(String album) {
        return repository.findByAlbumOrderBySortOrderAsc(album);
    }

    @Transactional
    public GalleryImage upload(MultipartFile file, String captionAz, String captionEn, String captionRu,
                               String album, Integer sortOrder) {
        String stored = storage.store(file);
        if (stored == null) {
            throw new IllegalArgumentException("Fayl secilmeyib");
        }
        GalleryImage image = new GalleryImage();
        image.setFileName(stored);
        image.setCaptionAz(captionAz);
        image.setCaptionEn(captionEn);
        image.setCaptionRu(captionRu);
        image.setAlbum(album);
        image.setSortOrder(sortOrder == null ? 0 : sortOrder);
        return repository.save(image);
    }

    @Transactional
    public void delete(Long id) {
        repository.findById(id).ifPresent(image -> {
            storage.delete(image.getFileName());
            repository.delete(image);
        });
    }
}
