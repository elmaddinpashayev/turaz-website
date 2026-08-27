package az.turaz.web.admin;

import az.turaz.domain.NewsPost;
import az.turaz.domain.PostStatus;
import az.turaz.service.NewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/xeberler")
@RequiredArgsConstructor
public class NewsAdminController {

    private final NewsService newsService;

    @GetMapping
    public String list(@RequestParam(required = false) String q,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        model.addAttribute("posts", newsService.adminList(q,
                PageRequest.of(page, 15, Sort.by(Sort.Direction.DESC, "createdAt"))));
        model.addAttribute("q", q);
        model.addAttribute("active", "news");
        return "admin/news/list";
    }

    @GetMapping("/yeni")
    public String createForm(Model model) {
        NewsPost post = new NewsPost();
        post.setStatus(PostStatus.DRAFT);
        post.setPublishedAt(java.time.LocalDate.now());
        model.addAttribute("post", post);
        model.addAttribute("active", "news");
        return "admin/news/form";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("post", newsService.byId(id));
        model.addAttribute("active", "news");
        return "admin/news/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("post") NewsPost post,
                       BindingResult binding,
                       @RequestParam(value = "coverFile", required = false) MultipartFile coverFile,
                       Model model,
                       RedirectAttributes redirect) {
        if (binding.hasErrors()) {
            model.addAttribute("active", "news");
            return "admin/news/form";
        }
        try {
            newsService.save(post, coverFile);
            redirect.addFlashAttribute("ok", "Xeber yadda saxlanildi");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("err", e.getMessage());
        }
        return "redirect:/admin/xeberler";
    }

    @PostMapping("/{id}/status")
    public String toggle(@PathVariable Long id, RedirectAttributes redirect) {
        newsService.toggleStatus(id);
        redirect.addFlashAttribute("ok", "Status deyisdirildi");
        return "redirect:/admin/xeberler";
    }

    @PostMapping("/{id}/sil")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        newsService.delete(id);
        redirect.addFlashAttribute("ok", "Xeber silindi");
        return "redirect:/admin/xeberler";
    }
}
