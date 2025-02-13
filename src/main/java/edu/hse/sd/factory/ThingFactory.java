package edu.hse.sd.factory;

import edu.hse.sd.entity.inventory.Computer;
import edu.hse.sd.entity.inventory.Table;
import edu.hse.sd.entity.inventory.Thing;
import edu.hse.sd.service.Zoo;
import edu.hse.sd.ui.ConsoleMenu;

import java.util.Scanner;

public class ThingFactory {
    private final Scanner scanner = new Scanner(System.in);
    private final Zoo zoo;
    private int nextInventoryNumber = 1;

    public ThingFactory(Zoo zoo) {
        this.zoo = zoo;
    }

    public void addThing(Scanner scanner) {
        System.out.println(ConsoleMenu.CYAN + "Введите тип вещи (table, computer):" + ConsoleMenu.RESET);
        String thingType = scanner.nextLine();

        Thing thing = null;

        switch (thingType.toLowerCase()) {
            case "table":
                thing = new Table(getNextInventoryNumber());
                break;
            case "computer":
                thing = new Computer(getNextInventoryNumber());
                break;
            default:
                System.out.println(ConsoleMenu.RED + "Неверный тип вещи." + ConsoleMenu.RESET);
                return;
        }

        if (thing != null) {
            zoo.addThing(thing);
            System.out.println(ConsoleMenu.GREEN + "Вещь успешно добавлена! Инвентарный номер: " + thing.getNumber() + ConsoleMenu.RESET);
        }
    }

    private int getNextInventoryNumber() {
        return nextInventoryNumber++;
    }
}