package az.turaz.web.admin;

import az.turaz.domain.Product;
import az.turaz.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/mehsullar")
@RequiredArgsConstructor
public class ProductAdminController {

    private final ProductService productService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.all());
        model.addAttribute("active", "products");
        return "admin/products/list";
    }

    @GetMapping("/yeni")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("active", "products");
        return "admin/products/form";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.byId(id));
        model.addAttribute("active", "products");
        return "admin/products/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("product") Product product,
                       BindingResult binding,
                       @RequestParam(value = "coverFile", required = false) MultipartFile coverFile,
                       Model model,
                       RedirectAttributes redirect) {
        if (binding.hasErrors()) {
            model.addAttribute("active", "products");
            return "admin/products/form";
        }
        productService.save(product, coverFile);
        redirect.addFlashAttribute("ok", "Mehsul yadda saxlanildi");
        return "redirect:/admin/mehsullar";
    }

    @PostMapping("/{id}/sil")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        productService.delete(id);
        redirect.addFlashAttribute("ok", "Mehsul silindi");
        return "redirect:/admin/mehsullar";
    }
}
