package az.turaz.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "contact_messages")
public class ContactMessage extends BaseEntity {

    @NotBlank
    @Size(max = 140)
    @Column(nullable = false, length = 140)
    private String name;

    @Size(max = 160)
    @Column(length = 160)
    private String company;

    @NotBlank
    @Email
    @Column(nullable = false, length = 160)
    private String email;

    @Size(max = 40)
    @Column(length = 40)
    private String phone;

    @Size(max = 120)
    @Column(name = "product_interest", length = 120)
    private String productInterest;

    @NotBlank
    @Size(max = 4000)
    @Column(nullable = false, columnDefinition = "text")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MessageStatus status = MessageStatus.NEW;

    @Column(name = "admin_note", columnDefinition = "text")
    private String adminNote;

    /** Spam botlarina qarsi gizli saha - dolu gelirse mesaj atilir. */
    @Transient
    private String website;
}
