package prj.controller;

import org.springframework.web.bind.annotation.*;
import prj.dto.ChatMessageDto;
import prj.model.ChatMessage;
import prj.repository.ChatMessageRepository;
import prj.service.ChatMessageService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin/messages")
public class AdminChatController {

    private final ChatMessageService chatMessageService;

    public AdminChatController(ChatMessageService chatMessageService) {
        this.chatMessageService = chatMessageService;
    }

    @GetMapping
    public List<ChatMessageDto> getAllMessages() {
        return chatMessageService.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteMessage(@PathVariable("id") Long id) {
        chatMessageService.deleteById(id);
    }
}