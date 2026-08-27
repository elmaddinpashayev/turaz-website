package az.turaz.web.admin;

import az.turaz.domain.PostStatus;
import az.turaz.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class DashboardController {

    private final NewsService newsService;
    private final ProductService productService;
    private final MessageService messageService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("publishedCount", newsService.countByStatus(PostStatus.PUBLISHED));
        model.addAttribute("draftCount", newsService.countByStatus(PostStatus.DRAFT));
        model.addAttribute("newMessages", messageService.countNew());
        model.addAttribute("productCount", productService.countActive());
        model.addAttribute("recentNews", newsService.adminList(null, PageRequest.of(0, 5)));
        model.addAttribute("recentMessages", messageService.list(null, PageRequest.of(0, 5)));
        model.addAttribute("active", "dashboard");
        return "admin/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "admin/login";
    }
}
