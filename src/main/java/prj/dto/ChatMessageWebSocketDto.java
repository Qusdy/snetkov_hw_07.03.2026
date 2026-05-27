package prj.dto;

public class ChatMessageWebSocketDto {
    private Long id;
    private String content;
    private String sentAt;
    private String authorName;
    private Long authorId;

    public ChatMessageWebSocketDto() {}

    public ChatMessageWebSocketDto(Long id, String content, String sentAt, String authorName, Long authorId) {
        this.id = id;
        this.content = content;
        this.sentAt = sentAt;
        this.authorName = authorName;
        this.authorId = authorId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSentAt() { return sentAt; }
    public void setSentAt(String sentAt) { this.sentAt = sentAt; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}