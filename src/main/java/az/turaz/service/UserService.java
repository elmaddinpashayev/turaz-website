package az.turaz.service;

import az.turaz.domain.Role;
import az.turaz.domain.User;
import az.turaz.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public List<User> all() {
        return repository.findAllByOrderByFullNameAsc();
    }

    public User byId(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Istifadeci tapilmadi: " + id));
    }

    @Transactional
    public User save(Long id, String email, String fullName, Role role, boolean enabled, String rawPassword) {
        User user = id == null ? new User() : byId(id);

        if (id == null && repository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("Bu e-poct artiq istifade olunur");
        }
        user.setEmail(email.trim().toLowerCase());
        user.setFullName(fullName);
        user.setRole(role == null ? Role.EDITOR : role);
        user.setEnabled(enabled);

        if (rawPassword != null && !rawPassword.isBlank()) {
            if (rawPassword.length() < 8) {
                throw new IllegalArgumentException("Sifre en azi 8 simvol olmalidir");
            }
            user.setPasswordHash(passwordEncoder.encode(rawPassword));
        } else if (id == null) {
            throw new IllegalArgumentException("Yeni istifadeci ucun sifre teleb olunur");
        }
        return repository.save(user);
    }

    @Transactional
    public void delete(Long id, String currentEmail) {
        User user = byId(id);
        if (user.getEmail().equalsIgnoreCase(currentEmail)) {
            throw new IllegalArgumentException("Oz hesabinizi sile bilmezsiniz");
        }
        if (user.getRole() == Role.ADMIN && repository.findAll().stream()
                .filter(u -> u.getRole() == Role.ADMIN && u.isEnabled()).count() <= 1) {
            throw new IllegalArgumentException("Sistemde en azi bir admin qalmalidir");
        }
        repository.delete(user);
    }
}
