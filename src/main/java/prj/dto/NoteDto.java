package prj.dto;

import prj.model.Note;
import java.time.format.DateTimeFormatter;

public class NoteDto {
    private Long id;
    private String title;
    private String content;
    private boolean isPublic;
    private String createdAt;
    private Long authorId;
    private String authorName;
    
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    public NoteDto() {}
    
    public NoteDto(Note note) {
        this.id = note.getId();
        this.title = note.getTitle();
        this.content = note.getContent();
        this.isPublic = note.isPublic();
        this.createdAt = note.getCreatedAt() != null ? note.getCreatedAt().format(FORMATTER) : "";
        if (note.getAuthor() != null) {
            this.authorId = note.getAuthor().getId();
            this.authorName = note.getAuthor().getName();
        }
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public boolean isPublic() { return isPublic; }
    public void setPublic(boolean isPublic) { this.isPublic = isPublic; }
    
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}