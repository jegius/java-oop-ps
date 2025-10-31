package org.oop.commands.article;

import org.oop.api.ICommand;
import org.oop.commands.comment.AddCommentCommand;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;
import org.oop.model.Article;
import org.oop.service.ArticleService;

public class ViewArticleCommand extends BaseCommand {
    private final long articleId;
    private final ArticleService articleService;

    public ViewArticleCommand(long articleId) {
        this.articleId = articleId;
        this.articleService = new ArticleService();
    }

    @Override
    public ICommand execute() {
        Article article = articleService.getArticleById(articleId);

        if (article == null) {
            ioService.printLine("Статья не найдена.");
            return new MainMenu();
        }

        ioService.printLine("\n=== " + article.getTitle() + " ===");
        ioService.printLine("Автор: " + article.getAuthorName());
        ioService.printLine("Дата: " + article.getCreatedAt());
        ioService.printLine("\n" + article.getContent());

        ioService.printLine("\n1. Добавить комментарий");
        ioService.printLine("2. Вернуться к списку статей");
        ioService.printLine("0. Главное меню");

        String choice = ioService.prompt("Выберите действие: ");

        switch (choice) {
            case "1": return new AddCommentCommand(articleId);
            case "2": return new ListArticlesCommand();
            case "0": return new MainMenu();
            default:
                ioService.printLine("Неверный выбор.");
                return new MainMenu();
        }
    }

    @Override
    public String getDescription() {
        return "Просмотр статьи";
    }
}
