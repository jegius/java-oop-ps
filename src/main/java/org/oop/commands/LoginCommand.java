package org.oop.commands;

import org.oop.App;
import org.oop.api.ICommand;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;
import org.oop.model.User;
import org.oop.service.AuthService;

public class LoginCommand extends BaseCommand {
    private final AuthService authService;

    public LoginCommand() {
        this.authService = new AuthService();
    }

    @Override
    public ICommand execute() {
        ioService.printLine("Авторизация:");
        String username = ioService.prompt("Логин: ");
        String password = ioService.prompt("Пароль: ", true);

        User user = authService.authenticate(username, password);
        if (user != null) {
            App.getInstance().setCurrentUser(user);
            ioService.printLine("Вы успешно вошли в систему.");
        } else {
            ioService.printLine("Неверный логин или пароль.");
        }

        return new MainMenu();
    }

    @Override
    public String getDescription() {
        return "Авторизация";
    }
}
