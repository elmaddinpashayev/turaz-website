package az.turaz.web.admin;

import az.turaz.service.GalleryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/qalereya")
@RequiredArgsConstructor
public class GalleryAdminController {

    private final GalleryService galleryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("images", galleryService.all());
        model.addAttribute("active", "gallery");
        return "admin/gallery/list";
    }

    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file,
                         @RequestParam(required = false) String captionAz,
                         @RequestParam(required = false) String captionEn,
                         @RequestParam(required = false) String captionRu,
                         @RequestParam(required = false) String album,
                         @RequestParam(required = false) Integer sortOrder,
                         RedirectAttributes redirect) {
        try {
            galleryService.upload(file, captionAz, captionEn, captionRu, album, sortOrder);
            redirect.addFlashAttribute("ok", "Sekil yuklendi");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("err", e.getMessage());
        }
        return "redirect:/admin/qalereya";
    }

    @PostMapping("/{id}/sil")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        galleryService.delete(id);
        redirect.addFlashAttribute("ok", "Sekil silindi");
        return "redirect:/admin/qalereya";
    }
}
