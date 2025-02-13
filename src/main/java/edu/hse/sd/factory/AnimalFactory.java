package edu.hse.sd.factory;

import edu.hse.sd.entity.animal.*;
import edu.hse.sd.service.Zoo;
import edu.hse.sd.ui.ConsoleMenu;

import java.util.Scanner;

public class AnimalFactory {

    public void addAnimal(Zoo zoo, Scanner scanner) {
        System.out.println(ConsoleMenu.CYAN + "Введите тип животного (monkey, rabbit, tiger, wolf):" + ConsoleMenu.RESET);
        String animalType = scanner.nextLine();

        Animal animal = null;

        switch (animalType.toLowerCase()) {
            case "monkey":
                animal = createHerbo(new Monkey(0, 0, 0), scanner);
                break;
            case "rabbit":
                animal = createHerbo(new Rabbit(0, 0, 0), scanner);
                break;
            case "tiger":
                animal = createPredator(new Tiger(0, 0), scanner);
                break;
            case "wolf":
                animal = createPredator(new Wolf(0, 0), scanner);
                break;
            default:
                System.out.println(ConsoleMenu.RED + "Неверный тип животного." + ConsoleMenu.RESET);
                return;
        }

        if (animal != null) {
            zoo.addAnimal(animal);
        }
    }

    private Herbo createHerbo(Herbo animal, Scanner scanner) {
        animal.setFood(getFoodFromUser(scanner));
        animal.setKindness(getKindnessFromUser(scanner));
        animal.setHealth(getHealthFromUser(scanner));
        return animal;
    }

    private Predator createPredator(Predator animal, Scanner scanner) {
        animal.setFood(getFoodFromUser(scanner));
        animal.setHealth(getHealthFromUser(scanner));
        return animal;
    }

    private int getFoodFromUser(Scanner scanner) {
        System.out.println(ConsoleMenu.CYAN + "Введите количество еды:" + ConsoleMenu.RESET);
        int food = scanner.nextInt();
        scanner.nextLine();
        return food;
    }

    private int getKindnessFromUser(Scanner scanner) {
        System.out.println(ConsoleMenu.CYAN + "Введите уровень доброты:" + ConsoleMenu.RESET);
        int kindness = scanner.nextInt();
        scanner.nextLine();
        return kindness;
    }

    private int getHealthFromUser(Scanner scanner) {
        System.out.println(ConsoleMenu.CYAN + "Введите уровень здоровья:" + ConsoleMenu.RESET);
        int health = scanner.nextInt();
        scanner.nextLine();
        return health;
    }
}