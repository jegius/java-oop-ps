package org.oop.repository;

import org.oop.model.Comment;
import org.oop.service.DatabaseService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CommentRepository {
    private final DatabaseService databaseService;

    public CommentRepository() {
        this.databaseService = new DatabaseService();
    }

    public List<Comment> findByArticleId(long articleId) {
        List<Comment> comments = new ArrayList<>();
        String sql = """
            SELECT c.id, c.content, c.article_id, c.author_id, u.username as author_name, c.created_at 
            FROM comments c 
            JOIN users u ON c.author_id = u.id 
            WHERE c.article_id = ? 
            ORDER BY c.created_at ASC
            """;

        try (Connection conn = databaseService.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, articleId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                comments.add(new Comment(
                        rs.getLong("id"),
                        rs.getString("content"),
                        rs.getLong("article_id"),
                        rs.getLong("author_id"),
                        rs.getString("author_name"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comments;
    }

    public void save(Comment comment) {
        String sql = "INSERT INTO comments (content, article_id, author_id, created_at) VALUES (?, ?, ?, ?)";
        try (Connection conn = databaseService.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, comment.getContent());
            stmt.setLong(2, comment.getArticleId());
            stmt.setLong(3, comment.getAuthorId());
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(comment.getCreatedAt()));

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


