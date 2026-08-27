package az.turaz.service;

import az.turaz.domain.ContactMessage;
import az.turaz.domain.MessageStatus;
import az.turaz.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MessageService {

    private final ContactMessageRepository repository;

    @Transactional
    public void receive(ContactMessage message) {
        // honeypot: bot doldurubsa sessizce atiriq
        if (message.getWebsite() != null && !message.getWebsite().isBlank()) {
            return;
        }
        message.setStatus(MessageStatus.NEW);
        repository.save(message);
    }

    public Page<ContactMessage> list(MessageStatus status, Pageable pageable) {
        return status == null
                ? repository.findAllByOrderByCreatedAtDesc(pageable)
                : repository.findByStatusOrderByCreatedAtDesc(status, pageable);
    }

    public ContactMessage byId(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Muraciet tapilmadi: " + id));
    }

    public long countNew() {
        return repository.countByStatus(MessageStatus.NEW);
    }

    @Transactional
    public void updateStatus(Long id, MessageStatus status, String note) {
        ContactMessage message = byId(id);
        message.setStatus(status);
        message.setAdminNote(note);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
