package edu.hse.sd.factory;

import edu.hse.sd.entity.animal.*;
import edu.hse.sd.service.Zoo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnimalFactoryTest {

    private Zoo zoo;
    private AnimalFactory animalFactory;
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private ByteArrayInputStream testIn;
    private Scanner scanner;


    @BeforeEach
    void setUp() {
        zoo = mock(Zoo.class);
        animalFactory = new AnimalFactory();
    }

    @AfterEach
    void restoreStreams() {
        System.setIn(systemIn);
        System.setOut(systemOut);
        if(scanner != null) {
            scanner.close();
        }
    }

    @Test
    void testAddMonkey() {
        String input = "monkey\n5\n6\n7\n";
        testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
        scanner = new Scanner(testIn);

        animalFactory.addAnimal(zoo, scanner);
        Mockito.verify(zoo).addAnimal(Mockito.any(Monkey.class));
    }

    @Test
    void testAddRabbit() {
        String input = "rabbit\n5\n6\n7\n";
        testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
        scanner = new Scanner(testIn);

        animalFactory.addAnimal(zoo, scanner);
        Mockito.verify(zoo).addAnimal(Mockito.any(Rabbit.class));
    }

    @Test
    void testAddTiger() {
        String input = "tiger\n5\n6\n";
        testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
        scanner = new Scanner(testIn);

        animalFactory.addAnimal(zoo, scanner);
        Mockito.verify(zoo).addAnimal(Mockito.any(Tiger.class));
    }

    @Test
    void testAddWolf() {
        String input = "wolf\n5\n6\n";
        testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
        scanner = new Scanner(testIn);

        animalFactory.addAnimal(zoo, scanner);
        Mockito.verify(zoo).addAnimal(Mockito.any(Wolf.class));
    }

    @Test
    void testAddInvalidAnimalType() {
        String input = "invalid\n";
        testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
        scanner = new Scanner(testIn);

        animalFactory.addAnimal(zoo, scanner);
        Mockito.verify(zoo, never()).addAnimal(Mockito.any());
    }
}