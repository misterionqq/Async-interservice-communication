package edu.hse.sd.service;

import edu.hse.sd.entity.animal.Animal;
import edu.hse.sd.entity.animal.Herbo;
import edu.hse.sd.entity.inventory.Thing;

import java.util.List;
import java.util.ArrayList;

public class Zoo {
    private List<Animal> animals;
    private List<Thing> things;
    private VeterinaryClinic veterinaryClinic;

    public Zoo(VeterinaryClinic veterinaryClinic) {
        this.veterinaryClinic = veterinaryClinic;
        this.animals = new ArrayList<>();
        this.things = new ArrayList<>();
    }

    public void addAnimal(Animal animal) {
        if (veterinaryClinic.isHealthy(animal)) {
            this.animals.add(animal);
            System.out.println("Животное добавлено в зоопарк.");
        } else {
            System.out.println("Животное не прошло ветеринарный контроль.");
        }
    }

    public void addThing(Thing thing) {
        this.things.add(thing);
    }

    public int getTotalFoodConsumption() {
        /*
        int totalFoodConsumption = 0;
        for (Animal animal : animals) {
            totalFoodConsumption += animal.getFood();
        }
        return totalFoodConsumption;
         */
        return animals.stream().mapToInt(Animal::getFood).sum(); // Круто, да?
    }

    public List<Animal> getContactAnimals() {
        List<Animal> contactAnimals = new ArrayList<>();
        for (Animal animal : animals) {
            if (animal instanceof Herbo) {
                Herbo herbo = (Herbo) animal;
                if (herbo.getKindness() > 5) {
                    contactAnimals.add(animal);
                }
            }
        }
        return contactAnimals;
    }

    public List<Animal> getAllAnimals() {
        return animals;
    }

    public List<Thing> getAllThings() {
        return things;
    }


}
