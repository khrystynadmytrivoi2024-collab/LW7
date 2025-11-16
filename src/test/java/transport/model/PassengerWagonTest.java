package test.java.transport.model;

import transport.model.PassengerWagon;
import transport.model.WagonType;
import transport.model.ComfortLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PassengerWagonTest {
    private PassengerWagon realWagon;

    @BeforeEach
    void setUp() {
        realWagon = new PassengerWagon(WagonType.KUPE, 30, 1000.0, ComfortLevel.MEDIUM);
    }

    @Test
    @DisplayName("Створення пасажирського вагону")
    void testPassengerWagonCreation() {
        assertNotNull(realWagon);
        assertEquals(WagonType.KUPE, realWagon.getWagonType());
        assertEquals(30, realWagon.getPassengers());
        assertEquals(1000.0, realWagon.getBaggageWeight(), 0.01);
        assertEquals(ComfortLevel.MEDIUM, realWagon.getComfortLevel());
    }

    @Test
    @DisplayName("Мокований пасажирський вагон")
    void testMockedPassengerWagon() {
        // Створюємо мок вагону
        PassengerWagon mockedWagon = mock(PassengerWagon.class);

        // Налаштовуємо поведінку
        when(mockedWagon.getWagonType()).thenReturn(WagonType.LUX);
        when(mockedWagon.getPassengers()).thenReturn(15);
        when(mockedWagon.getBaggageWeight()).thenReturn(800.0);
        when(mockedWagon.getComfortLevel()).thenReturn(ComfortLevel.HIGH);
        when(mockedWagon.toString()).thenReturn("Mocked Luxury Wagon");

        // Перевіряємо поведінку
        assertEquals(WagonType.LUX, mockedWagon.getWagonType());
        assertEquals(15, mockedWagon.getPassengers());
        assertEquals(800.0, mockedWagon.getBaggageWeight(), 0.01);
        assertEquals(ComfortLevel.HIGH, mockedWagon.getComfortLevel());
        assertEquals("Mocked Luxury Wagon", mockedWagon.toString());

        // Перевіряємо виклики методів
        verify(mockedWagon, times(1)).getWagonType();
        verify(mockedWagon, times(1)).getPassengers();
        verify(mockedWagon, times(1)).getBaggageWeight();
        verify(mockedWagon, times(1)).getComfortLevel();
        verify(mockedWagon, times(1)).toString();
    }

    @Test
    @DisplayName("Тестування сетерів з моками")
    void testSettersWithMocks() {
        // Створюємо мок вагону
        PassengerWagon mockedWagon = mock(PassengerWagon.class);

        // Викликаємо сетери
        mockedWagon.setWagonType(WagonType.LUX);
        mockedWagon.setPassengers(20);
        mockedWagon.setBaggageWeight(800.0);
        mockedWagon.setComfortLevel(ComfortLevel.HIGH);

        // Перевіряємо, що сетери були викликані
        verify(mockedWagon).setWagonType(WagonType.LUX);
        verify(mockedWagon).setPassengers(20);
        verify(mockedWagon).setBaggageWeight(800.0);
        verify(mockedWagon).setComfortLevel(ComfortLevel.HIGH);
    }

    @Test
    @DisplayName("Порівняння реального та мокованого вагону")
    void testRealVsMockedWagon() {
        // Мокаємо вагон
        PassengerWagon mockedWagon = mock(PassengerWagon.class);
        when(mockedWagon.getPassengers()).thenReturn(50);
        when(mockedWagon.getComfortLevel()).thenReturn(ComfortLevel.HIGH);

        // Порівнюємо поведінку
        assertEquals(30, realWagon.getPassengers()); // Реальний вагон
        assertEquals(50, mockedWagon.getPassengers()); // Мокований вагон

        assertEquals(ComfortLevel.MEDIUM, realWagon.getComfortLevel()); // Реальний
        assertEquals(ComfortLevel.HIGH, mockedWagon.getComfortLevel()); // Мокований

        // Перевіряємо, що методи мока викликались
        verify(mockedWagon, times(1)).getPassengers();
        verify(mockedWagon, times(1)).getComfortLevel();
    }

    @Test
    @DisplayName("Сетери пасажирського вагону")
    void testSetters() {
        // Використовуємо realWagon з @BeforeEach
        realWagon.setWagonType(WagonType.LUX);
        realWagon.setPassengers(20);
        realWagon.setBaggageWeight(800.0);
        realWagon.setComfortLevel(ComfortLevel.HIGH);

        assertEquals(WagonType.LUX, realWagon.getWagonType());
        assertEquals(20, realWagon.getPassengers());
        assertEquals(800.0, realWagon.getBaggageWeight(), 0.01);
        assertEquals(ComfortLevel.HIGH, realWagon.getComfortLevel());
    }

    @Test
    @DisplayName("String representation")
    void testToString() {
        String result = realWagon.toString();
        assertNotNull(result);
        assertTrue(result.contains("PassengerWagon"));
        assertTrue(result.contains("KUPE"));
        assertTrue(result.contains("30"));
        assertTrue(result.contains("1000"));
        assertTrue(result.contains("MEDIUM"));
    }

    @Test
    @DisplayName("Створення вагону з різними типами")
    void testDifferentWagonTypes() {
        PassengerWagon platskart = new PassengerWagon(WagonType.PLATSKART, 54, 1800.0, ComfortLevel.LOW);
        PassengerWagon lux = new PassengerWagon(WagonType.LUX, 18, 800.0, ComfortLevel.HIGH);
        PassengerWagon business = new PassengerWagon(WagonType.BUSINESS, 24, 900.0, ComfortLevel.LUXURY);

        assertEquals(WagonType.PLATSKART, platskart.getWagonType());
        assertEquals(WagonType.LUX, lux.getWagonType());
        assertEquals(WagonType.BUSINESS, business.getWagonType());
    }

    @Test
    @DisplayName("Тестування з spy об'єктом")
    void testWithSpyObject() {
        // Створюємо spy на реальному об'єкті
        PassengerWagon spyWagon = spy(realWagon);

        // Перевизначаємо метод toString
        when(spyWagon.toString()).thenReturn("Spied Wagon");

        // Викликаємо реальні методи
        assertEquals(WagonType.KUPE, spyWagon.getWagonType());
        assertEquals(30, spyWagon.getPassengers());

        // Викликаємо перевизначений метод
        assertEquals("Spied Wagon", spyWagon.toString());

        // Перевіряємо виклики
        verify(spyWagon, times(1)).getWagonType();
        verify(spyWagon, times(1)).getPassengers();
        verify(spyWagon, times(1)).toString();
    }

    @Test
    @DisplayName("Тестування граничних значень")
    void testBoundaryValues() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 0, 0.0, ComfortLevel.LOW);

        assertEquals(0, wagon.getPassengers());
        assertEquals(0.0, wagon.getBaggageWeight(), 0.01);
        assertEquals(ComfortLevel.LOW, wagon.getComfortLevel());
    }

    @Test
    @DisplayName("Тестування з ArgumentCaptor")
    void testWithArgumentCaptor() {
        PassengerWagon mockedWagon = mock(PassengerWagon.class);

        // Викликаємо методи
        mockedWagon.setPassengers(25);
        mockedWagon.setComfortLevel(ComfortLevel.HIGH);

        // Використовуємо ArgumentCaptor для перехоплення аргументів
        org.mockito.ArgumentCaptor<Integer> passengersCaptor = org.mockito.ArgumentCaptor.forClass(Integer.class);
        org.mockito.ArgumentCaptor<ComfortLevel> comfortCaptor = org.mockito.ArgumentCaptor.forClass(ComfortLevel.class);

        // Перевіряємо виклики з captor
        verify(mockedWagon).setPassengers(passengersCaptor.capture());
        verify(mockedWagon).setComfortLevel(comfortCaptor.capture());

        // Перевіряємо перехоплені значення
        assertEquals(25, passengersCaptor.getValue());
        assertEquals(ComfortLevel.HIGH, comfortCaptor.getValue());
    }
}