package edu.hse.sd.factory;

import edu.hse.sd.entity.inventory.Computer;
import edu.hse.sd.entity.inventory.Table;
import edu.hse.sd.service.Zoo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.mockito.Mockito.*;

class ThingFactoryTest {

    private Zoo zoo;
    private ThingFactory thingFactory;
    private InputStream sysInBackup;
    private Scanner scanner;

    @BeforeEach
    void setUp() {
        zoo = mock(Zoo.class);
        thingFactory = new ThingFactory(zoo);
        sysInBackup = System.in; // Backup System.in to restore it later
    }

    void restoreStreams() {
        System.setIn(sysInBackup);
    }

    @Test
    void testAddTable() {
        String input = "table\n"; // Simulate user input "table" followed by newline
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        scanner = new Scanner(in); // Create Scanner with the input stream

        thingFactory.addThing(scanner); // Pass the scanner

        verify(zoo).addThing(Mockito.any(Table.class));
        restoreStreams();
        if (scanner != null) {
            scanner.close();
        }

    }

    @Test
    void testAddComputer() {
        String input = "computer\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        scanner = new Scanner(in);

        thingFactory.addThing(scanner);

        verify(zoo).addThing(Mockito.any(Computer.class));
        restoreStreams();
        if (scanner != null) {
            scanner.close();
        }
    }

    @Test
    void testAddInvalidThingType() {
        String input = "invalid\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        scanner = new Scanner(in);

        thingFactory.addThing(scanner);

        verify(zoo, never()).addThing(Mockito.any());
        restoreStreams();
        if (scanner != null) {
            scanner.close();
        }
    }
}