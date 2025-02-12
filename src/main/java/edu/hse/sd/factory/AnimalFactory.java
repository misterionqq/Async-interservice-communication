package edu.hse.sd.factory;

import edu.hse.sd.entity.animal.*;
import edu.hse.sd.service.Zoo;
import edu.hse.sd.ui.ConsoleMenu;

import java.util.Scanner;

public class AnimalFactory {
    private static final Scanner scanner = new Scanner(System.in);

    public void addAnimal(Zoo zoo) {
        System.out.println(ConsoleMenu.CYAN + "Введите тип животного (monkey, rabbit, tiger, wolf):" + ConsoleMenu.RESET);
        String animalType = scanner.nextLine();

        Animal animal = null;

        switch (animalType.toLowerCase()) {
            case "monkey":
                animal = createHerbo(new Monkey(0, 0, 0));
                break;
            case "rabbit":
                animal = createHerbo(new Rabbit(0, 0, 0));
                break;
            case "tiger":
                animal = createPredator(new Tiger(0, 0));
                break;
            case "wolf":
                animal = createPredator(new Wolf(0, 0));
                break;
            default:
                System.out.println(ConsoleMenu.RED + "Неверный тип животного." + ConsoleMenu.RESET);
                return;
        }

        if (animal != null) {
            zoo.addAnimal(animal);
        }
    }

    private Herbo createHerbo(Herbo animal) {
        animal.setFood(getFoodFromUser());
        animal.setKindness(getKindnessFromUser());
        animal.setHealth(getHealthFromUser());
        return animal;
    }

    private Predator createPredator(Predator animal) {
        animal.setFood(getFoodFromUser());
        animal.setHealth(getHealthFromUser());
        return animal;
    }

    private int getFoodFromUser() {
        System.out.println(ConsoleMenu.CYAN + "Введите количество еды:" + ConsoleMenu.RESET);
        int food = scanner.nextInt();
        scanner.nextLine();
        return food;
    }

    private int getKindnessFromUser() {
        System.out.println(ConsoleMenu.CYAN + "Введите уровень доброты:" + ConsoleMenu.RESET);
        int kindness = scanner.nextInt();
        scanner.nextLine();
        return kindness;
    }

    private int getHealthFromUser() {
        System.out.println(ConsoleMenu.CYAN + "Введите уровень здоровья:" + ConsoleMenu.RESET);
        int health = scanner.nextInt();
        scanner.nextLine();
        return health;
    }
}