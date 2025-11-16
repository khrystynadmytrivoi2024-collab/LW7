package test.java.transport.command;

import transport.java.command.EditWagonCommand;
import transport.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EditWagonCommandTest {
    @Mock
    private Train train;

    @Mock
    private PassengerWagon passengerWagon;

    @Mock
    private FreightWagon freightWagon;

    private EditWagonCommand command;
    private List<Wagon> wagons;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        wagons = new ArrayList<>();

        when(train.getWagons()).thenReturn(wagons);
        when(passengerWagon.getPassengers()).thenReturn(30);
        when(passengerWagon.getBaggageWeight()).thenReturn(1000.0);
        when(passengerWagon.getComfortLevel()).thenReturn(ComfortLevel.MEDIUM);
        when(passengerWagon.getWagonType()).thenReturn(WagonType.KUPE);

        when(freightWagon.getPassengers()).thenReturn(0);
        when(freightWagon.getBaggageWeight()).thenReturn(15000.0);
        when(freightWagon.getComfortLevel()).thenReturn(ComfortLevel.LOW);
    }

    @Test
    @DisplayName("Редагування пасажирського вагону через аргументи")
    void testEditPassengerWagonWithArgs() {
        wagons.add(passengerWagon);

        String input = "40\n1200\nHIGH\nLUX\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        command = new EditWagonCommand(train, scanner);
        command.execute("0");

        verify(passengerWagon).setPassengers(40);
        verify(passengerWagon).setBaggageWeight(1200.0);
        verify(passengerWagon).setComfortLevel(ComfortLevel.HIGH);
        verify(passengerWagon).setWagonType(WagonType.LUX);
    }

    @Test
    @DisplayName("Редагування вантажного вагону")
    void testEditFreightWagon() {
        FreightTrain freightTrain = mock(FreightTrain.class);
        wagons.add(freightWagon);
        when(freightTrain.getWagons()).thenReturn(wagons);

        String input = "20000\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        command = new EditWagonCommand(freightTrain, scanner);
        command.execute("0");

        verify(freightWagon).setBaggageWeight(20000.0);
    }

    @Test
    @DisplayName("Спроба редагування неіснуючого вагону")
    void testEditNonExistentWagon() {
        Scanner scanner = new Scanner(System.in);
        command = new EditWagonCommand(train, scanner);

        command.execute("5");

        // Не повинно бути винятків
        assertTrue(true);
    }

    @Test
    @DisplayName("Редагування з інтерактивним вибором індексу")
    void testEditWithInteractiveIndex() {
        wagons.add(passengerWagon);

        String input = "0\n40\n1200\nHIGH\nLUX\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        command = new EditWagonCommand(train, scanner);
        command.execute("");

        verify(passengerWagon).setPassengers(40);
        verify(passengerWagon).setBaggageWeight(1200.0);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = new Scanner(System.in);
        command = new EditWagonCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("edit"));
        assertTrue(description.contains("Редагувати"));
    }
}