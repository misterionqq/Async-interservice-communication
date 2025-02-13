package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {

    @Test
    void testAnimalConstructorAndGetters() {
        Animal animal = new Tiger(10, 7);
        assertEquals(10, animal.getFood());
        assertEquals(7, animal.getHealth());
    }

    @Test
    void testAnimalSetters() {
        Animal animal = new Tiger(5, 3);
        animal.setFood(8);
        animal.setHealth(6);

        assertEquals(8, animal.getFood());
        assertEquals(6, animal.getHealth());
    }
}