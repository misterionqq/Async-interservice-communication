package edu.hse.sd;

import edu.hse.sd.container.DIContainer;
import edu.hse.sd.service.Zoo;
import edu.hse.sd.ui.ConsoleMenu;
import edu.hse.sd.factory.AnimalFactory;
import edu.hse.sd.factory.ThingFactory;

import java.util.Scanner;

public class MainApplication {

    public static void main(String[] args) {
        DIContainer container = new DIContainer();
        Zoo zoo = container.getZoo();
        AnimalFactory animalFactory = container.getAnimalFactory();
        ThingFactory inventoryManager = container.getThingFactory();

        ConsoleMenu consoleMenu = new ConsoleMenu();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            consoleMenu.printMenu();
            int choice = consoleMenu.getChoice();

            System.out.println();
            switch (choice) {
                case 1:
                    animalFactory.addAnimal(zoo, scanner);
                    break;
                case 2:
                    inventoryManager.addThing(scanner);
                    break;
                case 3:
                    System.out.println(ConsoleMenu.PURPLE + "Общее потребление пищи: " + zoo.getTotalFoodConsumption() + ConsoleMenu.RESET);
                    break;
                case 4:
                    System.out.println(ConsoleMenu.PURPLE + "Контактные животные:" + ConsoleMenu.RESET);
                    zoo.getContactAnimals().forEach(a -> System.out.println(ConsoleMenu.GREEN + a.getClass().getSimpleName() + ConsoleMenu.RESET));
                    break;
                case 5:
                    System.out.println(ConsoleMenu.PURPLE + "Все животные:" + ConsoleMenu.RESET);
                    zoo.getAllAnimals().forEach(a -> System.out.println(ConsoleMenu.GREEN + a.getClass().getSimpleName() + ConsoleMenu.RESET));
                    System.out.println(ConsoleMenu.GREEN + "Всего: " + zoo.getAllAnimals().toArray().length + ConsoleMenu.RESET);
                    break;
                case 6:
                    System.out.println(ConsoleMenu.PURPLE + "Все вещи:" + ConsoleMenu.RESET);
                    zoo.getAllThings().forEach(t -> System.out.println(ConsoleMenu.GREEN + t.getClass().getSimpleName() + " с инвентарным номером " + t.getNumber() + ConsoleMenu.RESET));
                    System.out.println(ConsoleMenu.GREEN + "Всего: " + zoo.getAllThings().toArray().length + ConsoleMenu.RESET);
                    break;
                case 7:
                    running = false;
                    System.out.println(ConsoleMenu.RED + "Выход из программы." + ConsoleMenu.RESET);
                    break;
                default:
                    System.out.println(ConsoleMenu.RED + "Неверный выбор." + ConsoleMenu.RESET);
            }

            System.out.println("\n-----------------------------------\n");
        }
    }
}