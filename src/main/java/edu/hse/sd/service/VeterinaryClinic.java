package edu.hse.sd.service;

import edu.hse.sd.entity.animal.Animal;

public class VeterinaryClinic {
    public boolean isHealthy(Animal animal) {
        // return Math.random() > 0.2; // Math.random() returns a float number in [0, 1)
        return animal.getHealth() > 5; // Все животные с health > 5 считаются здоровыми
    }
}
