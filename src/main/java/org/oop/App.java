package org.oop;

import org.oop.api.ICommand;
import org.oop.commands.menu.MainMenu;
import org.oop.model.User;

public class App {
    private static App instance;
    private User currentUser;

    private App() {}

    public static App getInstance() {
        if (instance == null) {
            instance = new App();
        }
        return instance;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public static void main(String[] args) {
        App app = App.getInstance();
        ICommand command = new MainMenu();

        while (command != null) {
            command = command.execute();
        }

        System.out.println("До свидания!");
    }
}


