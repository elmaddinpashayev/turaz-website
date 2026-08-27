package az.turaz.repository;

import az.turaz.domain.ContactMessage;
import az.turaz.domain.MessageStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {
    Page<ContactMessage> findAllByOrderByCreatedAtDesc(Pageable pageable);
    Page<ContactMessage> findByStatusOrderByCreatedAtDesc(MessageStatus status, Pageable pageable);
    long countByStatus(MessageStatus status);
}
