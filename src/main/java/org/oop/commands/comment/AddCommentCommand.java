package org.oop.commands.comment;

import org.oop.App;
import org.oop.api.ICommand;
import org.oop.commands.article.ViewArticleCommand;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;
import org.oop.model.User;
import org.oop.service.CommentService;

public class AddCommentCommand extends BaseCommand {
    private final long articleId;
    private final CommentService commentService;

    public AddCommentCommand(long articleId) {
        this.articleId = articleId;
        this.commentService = new CommentService();
    }

    @Override
    public ICommand execute() {
        User currentUser = App.getInstance().getCurrentUser();
        if (currentUser == null) {
            ioService.printLine("Вы должны быть авторизованы для добавления комментариев.");
            return new ViewArticleCommand(articleId);
        }

        String content = ioService.prompt("Введите текст комментария: ");

        if (content.trim().isEmpty()) {
            ioService.printLine("Комментарий не может быть пустым.");
            return new ViewArticleCommand(articleId);
        }

        commentService.addComment(articleId, currentUser.getId(), content);
        ioService.printLine("Комментарий добавлен.");

        return new ViewArticleCommand(articleId);
    }

    @Override
    public String getDescription() {
        return "Добавить комментарий";
    }
}
