package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WolfTest {

    @Test
    void testWolfCreation() {
        Wolf wolf = new Wolf(5, 6);
        assertEquals(5, wolf.getFood());
        assertEquals(6, wolf.getHealth());
    }

    @Test
    void testWolfInheritance() {
        Wolf wolf = new Wolf(2, 2);
        assertInstanceOf(Predator.class, wolf);
        assertInstanceOf(Animal.class, wolf);
    }
}