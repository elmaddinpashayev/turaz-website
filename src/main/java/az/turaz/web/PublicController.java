package az.turaz.web;

import az.turaz.domain.ContactMessage;
import az.turaz.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class PublicController {

    private final NewsService newsService;
    private final ProductService productService;
    private final HarvestService harvestService;
    private final GalleryService galleryService;
    private final PageService pageService;
    private final MessageService messageService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productService.activeProducts());
        model.addAttribute("harvest", harvestService.calendar());
        model.addAttribute("latestNews", newsService.latest());
        model.addAttribute("about", pageService.byKey("about"));
        model.addAttribute("message", new ContactMessage());
        return "public/index";
    }

    @GetMapping("/mehsullar")
    public String products(Model model) {
        model.addAttribute("products", productService.activeProducts());
        return "public/products";
    }

    @GetMapping("/mehsullar/{slug}")
    public String product(@PathVariable String slug, Model model) {
        model.addAttribute("product", productService.bySlug(slug));
        model.addAttribute("others", productService.activeProducts());
        return "public/product";
    }

    @GetMapping("/xeberler")
    public String news(@RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("news", newsService.published(page, 9));
        return "public/news";
    }

    @GetMapping("/xeberler/{slug}")
    public String newsDetail(@PathVariable String slug, Model model) {
        model.addAttribute("post", newsService.publishedBySlug(slug));
        model.addAttribute("latestNews", newsService.latest());
        return "public/news-detail";
    }

    @GetMapping("/haqqimizda")
    public String about(Model model) {
        model.addAttribute("about", pageService.byKey("about"));
        model.addAttribute("quality", pageService.byKey("quality"));
        model.addAttribute("gallery", galleryService.all());
        return "public/about";
    }

    @GetMapping("/qalereya")
    public String gallery(Model model) {
        model.addAttribute("gallery", galleryService.all());
        return "public/gallery";
    }

    @GetMapping("/elaqe")
    public String contact(Model model) {
        model.addAttribute("products", productService.activeProducts());
        if (!model.containsAttribute("message")) {
            model.addAttribute("message", new ContactMessage());
        }
        return "public/contact";
    }

    @PostMapping("/elaqe")
    public String submitContact(@Valid @ModelAttribute("message") ContactMessage message,
                                BindingResult binding,
                                Model model,
                                RedirectAttributes redirect) {
        if (binding.hasErrors()) {
            model.addAttribute("products", productService.activeProducts());
            return "public/contact";
        }
        messageService.receive(message);
        redirect.addFlashAttribute("sent", true);
        return "redirect:/elaqe";
    }
}
