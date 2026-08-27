package az.turaz.service;

import az.turaz.domain.PageContent;
import az.turaz.repository.PageContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PageService {

    private final PageContentRepository repository;

    public PageContent byKey(String key) {
        return repository.findByPageKey(key).orElseGet(() -> {
            PageContent empty = new PageContent();
            empty.setPageKey(key);
            return empty;
        });
    }

    public List<PageContent> all() {
        return repository.findAllByOrderByPageKeyAsc();
    }

    public PageContent byId(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Sehife tapilmadi: " + id));
    }

    @Transactional
    public PageContent save(PageContent form) {
        PageContent entity = form.getId() == null
                ? repository.findByPageKey(form.getPageKey()).orElseGet(PageContent::new)
                : byId(form.getId());
        entity.setPageKey(form.getPageKey());
        entity.setTitleAz(form.getTitleAz());
        entity.setTitleEn(form.getTitleEn());
        entity.setTitleRu(form.getTitleRu());
        entity.setBodyAz(form.getBodyAz());
        entity.setBodyEn(form.getBodyEn());
        entity.setBodyRu(form.getBodyRu());
        return repository.save(entity);
    }
}
