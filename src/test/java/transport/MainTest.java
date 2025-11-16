package test.java.transport;

import transport.Main;
import transport.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private InputStream originalIn;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
    }

    @Test
    @DisplayName("Вибір пасажирського потяга")
    void testSelectPassengerTrain() {
        String input = "1\nTest Train\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        Train train = selectTrainType();

        assertNotNull(train);
        assertInstanceOf(PassengerTrain.class, train);
        assertEquals("Test Train", train.getTrainName());
    }

    @Test
    @DisplayName("Вибір вантажного потяга")
    void testSelectFreightTrain() {
        String input = "2\nFreight Train\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        Train train = selectTrainType();

        assertNotNull(train);
        assertInstanceOf(FreightTrain.class, train);
        assertEquals("Freight Train", train.getTrainName());
    }

    @Test
    @DisplayName("Обробка некоректного вибору типу потяга")
    void testInvalidTrainTypeSelection() {
        String input = "5\n1\nTest Train\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        Train train = selectTrainType();

        assertNotNull(train);
        assertInstanceOf(PassengerTrain.class, train);
    }

    @Test
    @DisplayName("Обробка порожнього вводу назви потяга")
    void testEmptyTrainNameInput() {
        String input = "1\n\nTest Train\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        Train train = selectTrainType();

        assertNotNull(train);
        assertInstanceOf(PassengerTrain.class, train);
        assertEquals("Test Train", train.getTrainName());
    }

    private Train selectTrainType() {
        try {
            Method method = Main.class.getDeclaredMethod("selectTrainType");
            method.setAccessible(true);
            return (Train) method.invoke(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}