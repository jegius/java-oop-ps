package org.oop.commands;

import org.oop.api.IArticleService;
import org.oop.api.ICommand;
import org.oop.commands.menu.ArticleMenu;
import org.oop.commands.menu.BaseCommand;
import org.oop.di.Injector;

public class UpdateArticleCommand  extends BaseCommand {
    private final IArticleService articleService;

    public UpdateArticleCommand() {
        this.articleService = Injector.getInstance().getService(IArticleService.class);
    }

    @Override
    public ICommand execute() {
        long articleId;
        try {
            articleId = Long.parseLong(ioService.prompt("Введите ID статьи для изменения: "));
        } catch (NumberFormatException e) {
            ioService.printLine("Неверно указан ID. Должен быть цифровым. Повторите попытку.");
            return new ArticleMenu();
        }
        String title = ioService.prompt("Введите заголовок статьи для изменения: ");
        String content = ioService.prompt("Введите содержимое статьи для изменения: ");

        boolean isUpdated = articleService.updateArticle(articleId, title, content);
        if (isUpdated) {
            ioService.printLine("Статья с ID " + articleId + " была изменена.");
        } else {
            ioService.printLine("Статью с ID " + articleId + " не удалось найти или иизменить.");
        }

        return new ArticleMenu();
    }

    @Override
    public String getDescription() {
        return "Изменить существующую статью";
    }
}
