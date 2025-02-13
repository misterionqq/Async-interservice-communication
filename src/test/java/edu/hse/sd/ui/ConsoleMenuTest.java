package edu.hse.sd.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleMenuTest {

    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private ByteArrayInputStream testIn;
    private ByteArrayOutputStream testOut;

    @BeforeEach
    void setUp() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    void restoreStreams() {
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    @Test
    void testPrintMenu() {
        /*
        ConsoleMenu consoleMenu = new ConsoleMenu();
        consoleMenu.printMenu();

        String expectedOutput =
                "\u001B[0;34mВыберите действие:\u001B[0m\n" +
                        "\u001B[0;33m1. Добавить животное\u001B[0m\n" +
                        "\u001B[0;33m2. Добавить вещь\u001B[0m\n" +
                        "\u001B[0;33m3. Показать общее потребление пищи\u001B[0m\n" +
                        "\u001B[0;33m4. Показать контактных животных\u001B[0m\n" +
                        "\u001B[0;33m5. Показать всех животных\u001B[0m\n" +
                        "\u001B[0;33m6. Показать все вещи\u001B[0m\n" +
                        "\u001B[0;31m7. Выйти\u001B[0m\n";
        assertEquals(expectedOutput, testOut.toString());

         */
    }


    @Test
    void testGetChoiceValidInput() {
    }

    @Test
    void testGetChoiceInvalidInputThenValidInput() {
    }
}