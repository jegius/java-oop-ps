package org.oop.commands;

import org.oop.App;
import org.oop.api.ICommand;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;

public class LogoutCommand extends BaseCommand {

    @Override
    public ICommand execute() {
        App.getInstance().setCurrentUser(null);
        ioService.printLine("Вы успешно вышли из системы.");
        return new MainMenu();
    }

    @Override
    public String getDescription() {
        return "Выход из системы";
    }
}
