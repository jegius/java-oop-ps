package org.oop.service;

import java.io.Console;
import java.util.Scanner;

public class IOService {
    private final Scanner scanner;

    public IOService() {
        this.scanner = new Scanner(System.in);
    }

    public void printLine(String message) {
        System.out.println(message);
    }

    public String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public String prompt(String message, boolean isPassword) {
        if (isPassword) {
            Console console = System.console();
            if (console != null) {
                char[] password = console.readPassword(message);
                return new String(password);
            } else {
                System.out.print(message);
                return scanner.nextLine();
            }
        } else {
            return prompt(message);
        }
    }
}

