package prj.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import prj.dto.ChatMessageWebSocketDto;
import prj.model.ChatMessage;
import prj.model.User;
import prj.repository.ChatMessageRepository;
import prj.repository.UserRepository;
import prj.security.CustomerUserDetails;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class ChatMessageHandler {

    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;

    public ChatMessageHandler(ChatMessageRepository chatMessageRepository, UserRepository userRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.userRepository = userRepository;
    }

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessageWebSocketDto sendMessage(String content, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        CustomerUserDetails userDetails = (CustomerUserDetails) authentication.getPrincipal();
        User author = userRepository.findByName(userDetails.getUsername());

        ChatMessage message = new ChatMessage(content, author);
        ChatMessage saved = chatMessageRepository.save(message);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return new ChatMessageWebSocketDto(
                saved.getId(),
                saved.getContent(),
                saved.getSentAt().format(formatter),
                saved.getAuthor().getName(),
                saved.getAuthor().getId()
        );
    }
}