package az.turaz.web;

import az.turaz.service.SettingService;
import az.turaz.support.Lang;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Map;

/** Her sehifede lazim olan umumi model deyerleri. */
@ControllerAdvice
@RequiredArgsConstructor
public class GlobalModelAdvice {

    private final SettingService settingService;

    @ModelAttribute("settings")
    public Map<String, String> settings() {
        return settingService.asMap();
    }

    @ModelAttribute("lang")
    public String lang() {
        return Lang.current();
    }

    /** Dil deyisdirici linkler ucun cari yol (query-siz). */
    @ModelAttribute("currentPath")
    public String currentPath(HttpServletRequest request) {
        String uri = request.getRequestURI();
        return (uri == null || uri.isBlank()) ? "/" : uri;
    }

    @ModelAttribute("currentYear")
    public int currentYear() {
        return java.time.Year.now().getValue();
    }
}
