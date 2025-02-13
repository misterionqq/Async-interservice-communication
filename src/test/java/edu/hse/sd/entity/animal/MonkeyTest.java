package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonkeyTest {

    @Test
    void testMonkeyCreation() {
        Monkey monkey = new Monkey(7, 8, 9);
        assertEquals(7, monkey.getFood());
        assertEquals(8, monkey.getHealth());
        assertEquals(9, monkey.getKindness());
    }

    @Test
    void testMonkeyInheritance() {
        Monkey monkey = new Monkey(5, 5, 5);
        assertInstanceOf(Herbo.class, monkey);
        assertInstanceOf(Animal.class, monkey);
    }
}