package edu.hse.sd.ui;

import java.util.Scanner;

public class ConsoleMenu {
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String YELLOW = "\033[0;33m";
    public static final String BLUE = "\033[0;34m";
    public static final String PURPLE = "\033[0;35m";
    public static final String CYAN = "\033[0;36m";
    public static final String WHITE = "\033[0;37m";

    private static final Scanner scanner = new Scanner(System.in);

    public void printMenu() {
        System.out.println(BLUE +   "Выберите действие:" + RESET);
        System.out.println(YELLOW + "1. Добавить животное" + RESET);
        System.out.println(YELLOW + "2. Добавить вещь" + RESET);
        System.out.println(YELLOW + "3. Показать общее потребление пищи" + RESET);
        System.out.println(YELLOW + "4. Показать контактных животных" + RESET);
        System.out.println(YELLOW + "5. Показать всех животных" + RESET);
        System.out.println(YELLOW + "6. Показать все вещи" + RESET);
        System.out.println(RED + "7. Выйти" + RESET);
    }

    public int getChoice() {
        String line = scanner.nextLine();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println(RED + "Неверный ввод. Пожалуйста, введите число." + RESET);
            return getChoice();
        }
    }
}