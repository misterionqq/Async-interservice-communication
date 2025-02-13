package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TigerTest {

    @Test
    void testTigerCreation() {
        Tiger tiger = new Tiger(6, 7);
        assertEquals(6, tiger.getFood());
        assertEquals(7, tiger.getHealth());
    }

    @Test
    void testTigerInheritance() {
        Tiger tiger = new Tiger(3, 3);
        assertInstanceOf(Predator.class, tiger);
        assertInstanceOf(Animal.class, tiger);
    }
}