package org.oop.commands.article;

import org.oop.api.ICommand;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;
import org.oop.model.Article;
import org.oop.service.ArticleService;

import java.util.List;

public class ListArticlesCommand extends BaseCommand {
    private final ArticleService articleService;

    public ListArticlesCommand() {
        this.articleService = new ArticleService();
    }

    @Override
    public ICommand execute() {
        List<Article> articles = articleService.getAllArticles();

        if (articles.isEmpty()) {
            ioService.printLine("Статей пока нет.");
        } else {
            ioService.printLine("\n=== Список статей ===");
            for (int i = 0; i < articles.size(); i++) {
                Article article = articles.get(i);
                ioService.printLine((i + 1) + ". " + article.getTitle() +
                        " (Автор: " + article.getAuthorName() +
                        ", Дата: " + article.getCreatedAt() + ")");
            }

            String choice = ioService.prompt("\nВведите номер статьи для просмотра или 0 для выхода: ");
            try {
                int index = Integer.parseInt(choice);
                if (index == 0) {
                    return new MainMenu();
                } else if (index > 0 && index <= articles.size()) {
                    return new ViewArticleCommand(articles.get(index - 1).getId());
                } else {
                    ioService.printLine("Неверный выбор.");
                    return new MainMenu();
                }
            } catch (NumberFormatException e) {
                ioService.printLine("Неверный ввод.");
                return new MainMenu();
            }
        }

        return new MainMenu();
    }

    @Override
    public String getDescription() {
        return "Просмотреть все статьи";
    }
}

