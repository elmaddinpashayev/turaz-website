package az.turaz.web.admin;

import az.turaz.domain.PageContent;
import az.turaz.service.PageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/sehifeler")
@RequiredArgsConstructor
public class PageAdminController {

    private final PageService pageService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pages", pageService.all());
        model.addAttribute("active", "pages");
        return "admin/pages/list";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("page", pageService.byId(id));
        model.addAttribute("active", "pages");
        return "admin/pages/form";
    }

    @GetMapping("/yeni")
    public String createForm(Model model) {
        model.addAttribute("page", new PageContent());
        model.addAttribute("active", "pages");
        return "admin/pages/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("page") PageContent page, RedirectAttributes redirect) {
        pageService.save(page);
        redirect.addFlashAttribute("ok", "Sehife yadda saxlanildi");
        return "redirect:/admin/sehifeler";
    }
}
