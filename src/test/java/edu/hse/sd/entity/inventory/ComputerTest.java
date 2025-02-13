package edu.hse.sd.entity.inventory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComputerTest {

    @Test
    void testComputerCreation() {
        Computer computer = new Computer(123);
        assertEquals(123, computer.getNumber());
    }

    @Test
    void testComputerInheritance() {
        Computer computer = new Computer(456);
        assertInstanceOf(Thing.class, computer);
    }
}