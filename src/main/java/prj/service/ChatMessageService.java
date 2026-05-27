package prj.service;

import org.springframework.stereotype.Service;
import prj.dto.ChatMessageDto;
import prj.model.ChatMessage;
import prj.model.User;
import prj.repository.ChatMessageRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChatMessageService {
    private final ChatMessageRepository chatMessageRepository;

    public ChatMessageService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    public List<ChatMessageDto> findTop50ByOrderBySentAtDesc() {
        return chatMessageRepository.findTop50ByOrderBySentAtDesc()
                .stream()
                .map(ChatMessageDto::new)
                .toList();
    }

    public List<ChatMessageDto> searchByContent(String search) {
        return chatMessageRepository.searchByContent(search).stream()
                .map(ChatMessageDto::new)
                .toList();
    }

    public List<ChatMessageDto> findByAuthorOrderBySentAtDesc(User user) {
        return chatMessageRepository.findByAuthorOrderBySentAtDesc(user)
                .stream()
                .map(ChatMessageDto::new)
                .collect(Collectors.toList());
    }

    public Optional<ChatMessage> findById(Long id) {
        return chatMessageRepository.findById(id);
    }

    public void deleteById(Long id) {
        chatMessageRepository.deleteById(id);
    }

    public List<ChatMessageDto> findAll() {
        return chatMessageRepository.findAll().stream()
                .map(ChatMessageDto::new).toList();
    }
}
