package az.turaz.service;

import az.turaz.domain.SiteSetting;
import az.turaz.repository.SiteSettingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SettingService {

    private final SiteSettingRepository repository;

    /** Butun parametrler map seklinde - Thymeleaf-de ${settings['contact.phone']}. */
    public Map<String, String> asMap() {
        Map<String, String> map = new LinkedHashMap<>();
        repository.findAll().forEach(s -> map.put(s.getSettingKey(), s.getSettingValue()));
        return map;
    }

    public List<SiteSetting> all() {
        return repository.findAllByOrderBySettingKeyAsc();
    }

    @Transactional
    public void update(Map<String, String> values) {
        values.forEach((key, value) -> repository.findBySettingKey(key).ifPresent(s -> s.setSettingValue(value)));
    }
}
