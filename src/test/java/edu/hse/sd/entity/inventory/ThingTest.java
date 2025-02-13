package edu.hse.sd.entity.inventory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ThingTest {

    @Test
    void testThingConstructorAndGetters() {
        Thing thing = new Thing(42);
        assertEquals(42, thing.getNumber());
    }

    @Test
    void testThingSetters() {
        Thing thing = new Thing(10);
        thing.setNumber(20);
        assertEquals(20, thing.getNumber());
    }
}