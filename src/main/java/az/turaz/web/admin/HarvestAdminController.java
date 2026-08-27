package az.turaz.web.admin;

import az.turaz.service.HarvestService;
import az.turaz.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/teqvim")
@RequiredArgsConstructor
public class HarvestAdminController {

    private final HarvestService harvestService;
    private final ProductService productService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("windows", harvestService.calendar());
        model.addAttribute("products", productService.all());
        model.addAttribute("active", "harvest");
        return "admin/harvest/list";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long productId,
                       @RequestParam Integer startMonth,
                       @RequestParam Integer endMonth,
                       @RequestParam(required = false) Integer sortOrder,
                       RedirectAttributes redirect) {
        harvestService.save(id, productId, startMonth, endMonth, sortOrder);
        redirect.addFlashAttribute("ok", "Teqvim yenilendi");
        return "redirect:/admin/teqvim";
    }

    @PostMapping("/{id}/sil")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        harvestService.delete(id);
        redirect.addFlashAttribute("ok", "Setir silindi");
        return "redirect:/admin/teqvim";
    }
}
