package org.oop.repository;

import org.oop.model.Article;
import org.oop.service.DatabaseService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ArticleRepository {
    private final DatabaseService databaseService;

    public ArticleRepository() {
        this.databaseService = new DatabaseService();
    }

    public List<Article> findAll() {
        List<Article> articles = new ArrayList<>();
        String sql = """
            SELECT a.id, a.title, a.content, a.author_id, u.username as author_name, a.created_at 
            FROM articles a 
            JOIN users u ON a.author_id = u.id 
            ORDER BY a.created_at DESC
            """;

        try (Connection conn = databaseService.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                articles.add(new Article(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getLong("author_id"),
                        rs.getString("author_name"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    public Article findById(long id) {
        String sql = """
            SELECT a.id, a.title, a.content, a.author_id, u.username as author_name, a.created_at 
            FROM articles a 
            JOIN users u ON a.author_id = u.id 
            WHERE a.id = ?
            """;

        try (Connection conn = databaseService.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Article(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getLong("author_id"),
                        rs.getString("author_name"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void save(Article article) {
        String sql = "INSERT INTO articles (title, content, author_id, created_at) VALUES (?, ?, ?, ?)";
        try (Connection conn = databaseService.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, article.getTitle());
            stmt.setString(2, article.getContent());
            stmt.setLong(3, article.getAuthorId());
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(article.getCreatedAt()));

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

