package az.turaz.service;

import az.turaz.config.StorageProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/** Sekil yuklemesi: fayllar disk-de saxlanilir, /media/** uzerinden verilir. */
@Slf4j
@Service
@RequiredArgsConstructor
public class StorageService {

    private static final List<String> ALLOWED = List.of("jpg", "jpeg", "png", "webp", "avif");

    private final StorageProperties properties;

    /** @return saxlanmis faylin nisbi adi, mes. "2026/08/uuid.jpg"; fayl bos olsa null. */
    public String store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        String original = StringUtils.cleanPath(file.getOriginalFilename() == null ? "file" : file.getOriginalFilename());
        String ext = StringUtils.getFilenameExtension(original);
        ext = ext == null ? "" : ext.toLowerCase(Locale.ROOT);
        if (!ALLOWED.contains(ext)) {
            throw new IllegalArgumentException("Yalniz jpg, png, webp, avif fayllarina icaze var");
        }
        if (file.getSize() > properties.getMaxImageBytes()) {
            throw new IllegalArgumentException("Fayl olcusu limitden boyukdur");
        }
        LocalDate today = LocalDate.now();
        String relativeDir = "%d/%02d".formatted(today.getYear(), today.getMonthValue());
        String name = UUID.randomUUID() + "." + ext;
        try {
            Path dir = root().resolve(relativeDir);
            Files.createDirectories(dir);
            Path target = dir.resolve(name);
            file.transferTo(target);
            return relativeDir + "/" + name;
        } catch (IOException e) {
            throw new IllegalStateException("Fayl yaddasa yazila bilmedi", e);
        }
    }

    public void delete(String relativeName) {
        if (relativeName == null || relativeName.isBlank()) {
            return;
        }
        try {
            Path target = root().resolve(relativeName).normalize();
            if (target.startsWith(root())) {
                Files.deleteIfExists(target);
            }
        } catch (IOException e) {
            log.warn("Fayl silinmedi: {}", relativeName, e);
        }
    }

    private Path root() {
        return Paths.get(properties.getLocation()).toAbsolutePath().normalize();
    }
}
