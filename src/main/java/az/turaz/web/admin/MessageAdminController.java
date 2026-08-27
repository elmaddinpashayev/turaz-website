package az.turaz.web.admin;

import az.turaz.domain.MessageStatus;
import az.turaz.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/muracietler")
@RequiredArgsConstructor
public class MessageAdminController {

    private final MessageService messageService;

    @GetMapping
    public String list(@RequestParam(required = false) MessageStatus status,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        model.addAttribute("messages", messageService.list(status, PageRequest.of(page, 20)));
        model.addAttribute("status", status);
        model.addAttribute("statuses", MessageStatus.values());
        model.addAttribute("active", "messages");
        return "admin/messages/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("message", messageService.byId(id));
        model.addAttribute("statuses", MessageStatus.values());
        model.addAttribute("active", "messages");
        return "admin/messages/view";
    }

    @PostMapping("/{id}/status")
    public String update(@PathVariable Long id,
                         @RequestParam MessageStatus status,
                         @RequestParam(required = false) String adminNote,
                         RedirectAttributes redirect) {
        messageService.updateStatus(id, status, adminNote);
        redirect.addFlashAttribute("ok", "Muracietin statusu yenilendi");
        return "redirect:/admin/muracietler/" + id;
    }

    @PostMapping("/{id}/sil")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        messageService.delete(id);
        redirect.addFlashAttribute("ok", "Muraciet silindi");
        return "redirect:/admin/muracietler";
    }
}
