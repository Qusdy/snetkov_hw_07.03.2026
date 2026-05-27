package prj.dto;

import prj.model.ChatMessage;
import java.time.format.DateTimeFormatter;

public class ChatMessageDto {
    private Long id;
    private String content;
    private String sentAt;
    private Long authorId;
    private String authorName;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ChatMessageDto() {}

    public ChatMessageDto(ChatMessage message) {
        this.id = message.getId();
        this.content = message.getContent();
        this.sentAt = message.getSentAt() != null ? message.getSentAt().format(FORMATTER) : "";
        if (message.getAuthor() != null) {
            this.authorId = message.getAuthor().getId();
            this.authorName = message.getAuthor().getName();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSentAt() { return sentAt; }
    public void setSentAt(String sentAt) { this.sentAt = sentAt; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}