package edu.hse.sd.service;

import edu.hse.sd.entity.animal.*;
import edu.hse.sd.entity.inventory.Computer;
import edu.hse.sd.entity.inventory.Table;
import edu.hse.sd.entity.inventory.Thing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ZooTest {

    private VeterinaryClinic veterinaryClinic;
    private Zoo zoo;

    @BeforeEach
    void setUp() {
        veterinaryClinic = mock(VeterinaryClinic.class); // Mock the VeterinaryClinic
        zoo = new Zoo(veterinaryClinic);
    }

    @Test
    void testAddAnimalAddsHealthyAnimal() {
        Animal healthyTiger = new Tiger(5, 8);
        when(veterinaryClinic.isHealthy(healthyTiger)).thenReturn(true); // Mock the clinic to return true

        zoo.addAnimal(healthyTiger);
        assertEquals(1, zoo.getAllAnimals().size());
        assertTrue(zoo.getAllAnimals().contains(healthyTiger));

        verify(veterinaryClinic, times(1)).isHealthy(healthyTiger); // Verify the clinic was called
    }

    @Test
    void testAddAnimalDoesNotAddUnhealthyAnimal() {
        Animal unhealthyTiger = new Tiger(5, 4);
        when(veterinaryClinic.isHealthy(unhealthyTiger)).thenReturn(false); // Mock the clinic to return false

        zoo.addAnimal(unhealthyTiger);
        assertEquals(0, zoo.getAllAnimals().size());

        verify(veterinaryClinic, times(1)).isHealthy(unhealthyTiger); // Verify the clinic was called
    }

    @Test
    void testAddThingAddsThingToZoo() {
        Thing table = new Table(1);
        zoo.addThing(table);
        assertEquals(1, zoo.getAllThings().size());
        assertTrue(zoo.getAllThings().contains(table));
    }

    @Test
    void testGetTotalFoodConsumption() {
        Animal tiger = new Tiger(10, 7);
        Animal monkey = new Monkey(5, 8, 6);
        when(veterinaryClinic.isHealthy(any())).thenReturn(true);

        zoo.addAnimal(tiger);
        zoo.addAnimal(monkey);

        assertEquals(15, zoo.getTotalFoodConsumption());
    }

    @Test
    void testGetContactAnimals() {
        Animal monkey = new Monkey(5, 7, 7);
        Animal rabbit = new Rabbit(3, 6, 9);
        Animal wolf = new Wolf(8, 8);

        when(veterinaryClinic.isHealthy(any())).thenReturn(true);

        zoo.addAnimal(monkey);
        zoo.addAnimal(rabbit);
        zoo.addAnimal(wolf);

        List<Animal> contactAnimals = zoo.getContactAnimals();

        assertEquals(2, contactAnimals.size());
        assertTrue(contactAnimals.contains(monkey));
        assertTrue(contactAnimals.contains(rabbit));
        assertFalse(contactAnimals.contains(wolf));
    }

    @Test
    void testGetAllAnimals() {
        Animal tiger = new Tiger(10, 7);
        when(veterinaryClinic.isHealthy(tiger)).thenReturn(true);

        zoo.addAnimal(tiger);
        List<Animal> allAnimals = zoo.getAllAnimals();
        assertEquals(1, allAnimals.size());
        assertTrue(allAnimals.contains(tiger));
    }

    @Test
    void testGetAllThings() {
        Thing computer = new Computer(1);
        Thing table = new Table(2);

        zoo.addThing(computer);
        zoo.addThing(table);

        List<Thing> allThings = zoo.getAllThings();
        assertEquals(2, allThings.size());
        assertTrue(allThings.contains(computer));
        assertTrue(allThings.contains(table));
    }
}