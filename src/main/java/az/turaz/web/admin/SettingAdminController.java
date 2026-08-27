package az.turaz.web.admin;

import az.turaz.service.SettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@RequestMapping("/admin/parametrler")
@RequiredArgsConstructor
public class SettingAdminController {

    private final SettingService settingService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", settingService.all());
        model.addAttribute("active", "settings");
        return "admin/settings";
    }

    @PostMapping("/save")
    public String save(@RequestParam Map<String, String> form, RedirectAttributes redirect) {
        form.remove("_csrf");
        settingService.update(form);
        redirect.addFlashAttribute("ok", "Parametrler yenilendi");
        return "redirect:/admin/parametrler";
    }
}
