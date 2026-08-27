package az.turaz.config;

import az.turaz.domain.Role;
import az.turaz.domain.User;
import az.turaz.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Bazada hec bir istifadeci yoxdursa, ilk admin hesabini yaradir. */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${turaz.admin.email:admin@turaz.az}")
    private String adminEmail;

    @Value("${turaz.admin.password:Turaz2026!}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }
        User admin = new User();
        admin.setEmail(adminEmail.toLowerCase());
        admin.setFullName("Sistem administratoru");
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);
        admin.setPasswordHash(passwordEncoder.encode(adminPassword));
        userRepository.save(admin);

        log.warn("Ilk admin hesabi yaradildi: {} - ILK GIRISDEN SONRA SIFRENI DEYISIN", adminEmail);
    }
}
