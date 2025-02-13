package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HerboTest {

    @Test
    void testHerboConstructorAndGetters() {
        Herbo herbo = new Rabbit(5, 6, 8);
        assertEquals(5, herbo.getFood());
        assertEquals(6, herbo.getHealth());
        assertEquals(8, herbo.getKindness());
    }

    @Test
    void testHerboKindnessLimit() {
        Herbo herbo = new Rabbit(3, 4, 12);
        assertEquals(10, herbo.getKindness());

        herbo.setKindness(15);
        assertEquals(10, herbo.getKindness());
    }

    @Test
    void testHerboSetters() {
        Herbo herbo = new Rabbit(2, 3, 4);
        herbo.setFood(5);
        herbo.setHealth(6);
        herbo.setKindness(7);

        assertEquals(5, herbo.getFood());
        assertEquals(6, herbo.getHealth());
        assertEquals(7, herbo.getKindness());
    }
}