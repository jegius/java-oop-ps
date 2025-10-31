package org.oop.commands.article;

import org.oop.App;
import org.oop.api.ICommand;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;
import org.oop.model.User;
import org.oop.service.ArticleService;

public class CreateArticleCommand extends BaseCommand {
    private final ArticleService articleService;

    public CreateArticleCommand() {
        this.articleService = new ArticleService();
    }

    @Override
    public ICommand execute() {
        User currentUser = App.getInstance().getCurrentUser();
        if (currentUser == null) {
            ioService.printLine("Вы должны быть авторизованы для создания статьи.");
            return new MainMenu();
        }

        ioService.printLine("Создание новой статьи:");
        String title = ioService.prompt("Введите заголовок статьи: ");
        String content = ioService.prompt("Введите содержание статьи: ");

        if (title.trim().isEmpty() || content.trim().isEmpty()) {
            ioService.printLine("Заголовок и содержание не могут быть пустыми.");
            return new MainMenu();
        }

        articleService.createArticle(title, content, currentUser.getId());
        ioService.printLine("Статья успешно создана.");

        return new MainMenu();
    }

    @Override
    public String getDescription() {
        return "Создать статью";
    }
}


