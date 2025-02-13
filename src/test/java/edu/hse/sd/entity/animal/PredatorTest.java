package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PredatorTest {

    @Test
    void testPredatorConstructorAndGetters() {
        Predator predator = new Tiger(10, 7);
        assertEquals(10, predator.getFood());
        assertEquals(7, predator.getHealth());
    }

    @Test
    void testPredatorSetters() {
        Predator predator = new Tiger(5, 3);
        predator.setFood(8);
        predator.setHealth(6);

        assertEquals(8, predator.getFood());
        assertEquals(6, predator.getHealth());
    }
}