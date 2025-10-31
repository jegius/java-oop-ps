package org.oop.service;

import org.oop.model.Article;
import org.oop.repository.ArticleRepository;

import java.time.LocalDateTime;
import java.util.List;

public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService() {
        this.articleRepository = new ArticleRepository();
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Article getArticleById(long id) {
        return articleRepository.findById(id);
    }

    public void createArticle(String title, String content, long authorId) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setAuthorId(authorId);
        article.setCreatedAt(LocalDateTime.now());

        articleRepository.save(article);
    }
}

