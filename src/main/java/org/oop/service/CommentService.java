package org.oop.service;

import org.oop.model.Comment;
import org.oop.repository.CommentRepository;

import java.time.LocalDateTime;
import java.util.List;

public class CommentService {
    private final CommentRepository commentRepository;

    public CommentService() {
        this.commentRepository = new CommentRepository();
    }

    public List<Comment> getCommentsByArticleId(long articleId) {
        return commentRepository.findByArticleId(articleId);
    }

    public void addComment(long articleId, long authorId, String content) {
        Comment comment = new Comment();
        comment.setArticleId(articleId);
        comment.setAuthorId(authorId);
        comment.setContent(content);
        comment.setCreatedAt(LocalDateTime.now());

        commentRepository.save(comment);
    }
}


