package org.oop.model;

import java.time.LocalDateTime;

public class Comment {
    private long id;
    private String content;
    private long articleId;
    private long authorId;
    private String authorName;
    private LocalDateTime createdAt;

    public Comment() {}

    public Comment(long id, String content, long articleId, long authorId, String authorName, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.articleId = articleId;
        this.authorId = authorId;
        this.authorName = authorName;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public long getArticleId() { return articleId; }
    public void setArticleId(long articleId) { this.articleId = articleId; }

    public long getAuthorId() { return authorId; }
    public void setAuthorId(long authorId) { this.authorId = authorId; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
