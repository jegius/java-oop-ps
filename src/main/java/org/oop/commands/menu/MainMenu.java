package org.oop.commands.menu;

import org.oop.App;
import org.oop.api.ICommand;
import org.oop.commands.LoginCommand;
import org.oop.commands.LogoutCommand;
import org.oop.commands.article.CreateArticleCommand;
import org.oop.commands.article.ListArticlesCommand;

public class MainMenu extends BaseCommand {

    @Override
    public ICommand execute() {
        ioService.printLine("\n=== Главное меню ===");
        ioService.printLine("1. Просмотреть все статьи");

        if (App.getInstance().getCurrentUser() == null) {
            ioService.printLine("2. Авторизоваться");
            ioService.printLine("3. Зарегистрироваться");
        } else {
            ioService.printLine("2. Создать статью");
            ioService.printLine("3. Разлогиниться");
        }
        ioService.printLine("0. Выход");

        String choice = ioService.prompt("Выберите действие: ");

        switch (choice) {
            case "1": return new ListArticlesCommand();
            case "2":
                if (App.getInstance().getCurrentUser() == null) {
                    return new LoginCommand();
                } else {
                    return new CreateArticleCommand();
                }
            case "3":
                if (App.getInstance().getCurrentUser() == null) {
                    ioService.printLine("Регистрация временно недоступна");
                    return new MainMenu();
                } else {
                    return new LogoutCommand();
                }
            case "0": return null;
            default:
                ioService.printLine("Неверный выбор.");
                return new MainMenu();
        }
    }

    @Override
    public String getDescription() {
        return "Главное меню";
    }
}




