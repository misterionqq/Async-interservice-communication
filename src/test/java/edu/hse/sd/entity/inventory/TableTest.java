package edu.hse.sd.entity.inventory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TableTest {

    @Test
    void testTableCreation() {
        Table table = new Table(789);
        assertEquals(789, table.getNumber());
    }

    @Test
    void testTableInheritance() {
        Table table = new Table(101);
        assertInstanceOf(Thing.class, table);
    }
}