package prj.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import prj.dto.ChatMessageDto;
import prj.model.ChatMessage;
import prj.model.User;
import prj.repository.ChatMessageRepository;
import prj.repository.UserRepository;
import prj.security.CustomerUserDetails;
import prj.service.ChatMessageService;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/chat")
public class ChatController {

    private final ChatMessageService chatMessageService;
    private final UserRepository userRepository;

    public ChatController(ChatMessageService chatMessageService, UserRepository userRepository) {
        this.chatMessageService = chatMessageService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String chatPage(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        return "chat";
    }

    @GetMapping("/public")
    public String publicChatHistory(@RequestParam(required = false) String search, Model model) {
        List<ChatMessageDto> messages;
        if (search == null || search.isEmpty()) {
            messages = chatMessageService.findTop50ByOrderBySentAtDesc();
        } else {
            messages = chatMessageService.searchByContent(search);
        }
        model.addAttribute("messages", messages);
        return "public_chat";
    }

    @GetMapping("/my")
    public String myMessages(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = getCurrentUser(authentication);
        List<ChatMessageDto> messages = chatMessageService.findByAuthorOrderBySentAtDesc(user);
        model.addAttribute("messages", messages);
        return "my_messages";
    }

    @PostMapping("/{id}/delete")
    public String deleteMessage(@PathVariable("id") Long id, 
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        ChatMessage message = chatMessageService.findById(id).orElse(null);
        if (message == null) {
            redirectAttributes.addFlashAttribute("error", "Message not found");
            return "redirect:/chat/my";
        }

        User currentUser = getCurrentUser(authentication);
        if (!message.getAuthor().getId().equals(currentUser.getId())) {
            redirectAttributes.addFlashAttribute("error", "You can only delete your own messages");
            return "redirect:/chat/my";
        }

        chatMessageService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Message deleted successfully");
        return "redirect:/chat/my";
    }

    private User getCurrentUser(Authentication authentication) {
        CustomerUserDetails userDetails = (CustomerUserDetails) authentication.getPrincipal();
        return userRepository.findByName(userDetails.getUsername());
    }
}