package test.java.transport.model;

import transport.model.PassengerWagon;
import transport.model.FreightWagon;
import transport.model.WagonType;
import transport.model.ComfortLevel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class WagonTest {

    @Test
    @DisplayName("Створення пасажирського вагону")
    void testPassengerWagonCreation() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);

        assertEquals(WagonType.KUPE, wagon.getWagonType());
        assertEquals(30, wagon.getPassengers());
        assertEquals(1000.0, wagon.getBaggageWeight(), 0.01);
        assertEquals(ComfortLevel.MEDIUM, wagon.getComfortLevel());
    }

    @Test
    @DisplayName("Мокований пасажирський вагон")
    void testMockedPassengerWagon() {
        // Створюємо мок пасажирського вагону
        PassengerWagon mockedWagon = mock(PassengerWagon.class);

        // Налаштовуємо поведінку
        when(mockedWagon.getPassengers()).thenReturn(50);
        when(mockedWagon.getBaggageWeight()).thenReturn(2000.0);
        when(mockedWagon.getComfortLevel()).thenReturn(ComfortLevel.HIGH);
        when(mockedWagon.getWagonType()).thenReturn(WagonType.LUX);

        // Перевіряємо поведінку
        assertEquals(50, mockedWagon.getPassengers());
        assertEquals(2000.0, mockedWagon.getBaggageWeight(), 0.01);
        assertEquals(ComfortLevel.HIGH, mockedWagon.getComfortLevel());
        assertEquals(WagonType.LUX, mockedWagon.getWagonType());

        // Перевіряємо, що методи викликались
        verify(mockedWagon).getPassengers();
        verify(mockedWagon).getBaggageWeight();
        verify(mockedWagon).getComfortLevel();
        verify(mockedWagon).getWagonType();
    }

    @Test
    @DisplayName("Мокований вантажний вагон")
    void testMockedFreightWagon() {
        // Створюємо мок вантажного вагону
        FreightWagon mockedWagon = mock(FreightWagon.class);

        // Налаштовуємо поведінку
        when(mockedWagon.getPassengers()).thenReturn(0);
        when(mockedWagon.getBaggageWeight()).thenReturn(15000.0);
        when(mockedWagon.getCargoType()).thenReturn("Coal");
        when(mockedWagon.getComfortLevel()).thenReturn(ComfortLevel.LOW);

        // Перевіряємо поведінку
        assertEquals(0, mockedWagon.getPassengers());
        assertEquals(15000.0, mockedWagon.getBaggageWeight(), 0.01);
        assertEquals("Coal", mockedWagon.getCargoType());
        assertEquals(ComfortLevel.LOW, mockedWagon.getComfortLevel());

        // Перевіряємо виклики методів
        verify(mockedWagon, times(1)).getPassengers();
        verify(mockedWagon, times(1)).getBaggageWeight();
        verify(mockedWagon, times(1)).getCargoType();
        verify(mockedWagon, times(1)).getComfortLevel();
    }
}