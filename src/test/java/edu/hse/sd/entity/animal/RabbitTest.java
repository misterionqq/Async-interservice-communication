package edu.hse.sd.entity.animal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RabbitTest {

    @Test
    void testRabbitCreation() {
        Rabbit rabbit = new Rabbit(4, 5, 6);
        assertEquals(4, rabbit.getFood());
        assertEquals(5, rabbit.getHealth());
        assertEquals(6, rabbit.getKindness());
    }

    @Test
    void testRabbitInheritance() {
        Rabbit rabbit = new Rabbit(2, 2, 2);
        assertInstanceOf(Herbo.class, rabbit);
        assertInstanceOf(Animal.class, rabbit);
    }
}