package az.turaz.web.admin;

import az.turaz.domain.Role;
import az.turaz.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/istifadeciler")
@RequiredArgsConstructor
public class UserAdminController {

    private final UserService userService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.all());
        model.addAttribute("roles", Role.values());
        model.addAttribute("active", "users");
        return "admin/users/list";
    }

    @GetMapping("/yeni")
    public String createForm(Model model) {
        model.addAttribute("user", new az.turaz.domain.User());
        model.addAttribute("roles", Role.values());
        model.addAttribute("active", "users");
        return "admin/users/form";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.byId(id));
        model.addAttribute("roles", Role.values());
        model.addAttribute("active", "users");
        return "admin/users/form";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String email,
                       @RequestParam String fullName,
                       @RequestParam Role role,
                       @RequestParam(defaultValue = "false") boolean enabled,
                       @RequestParam(required = false) String password,
                       RedirectAttributes redirect) {
        try {
            userService.save(id, email, fullName, role, enabled, password);
            redirect.addFlashAttribute("ok", "Istifadeci yadda saxlanildi");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("err", e.getMessage());
        }
        return "redirect:/admin/istifadeciler";
    }

    @PostMapping("/{id}/sil")
    public String delete(@PathVariable Long id,
                         @AuthenticationPrincipal UserDetails principal,
                         RedirectAttributes redirect) {
        try {
            userService.delete(id, principal.getUsername());
            redirect.addFlashAttribute("ok", "Istifadeci silindi");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("err", e.getMessage());
        }
        return "redirect:/admin/istifadeciler";
    }
}
