package test.java.transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import transport.model.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PassengerTrainTest {
    private PassengerTrain train;

    @BeforeEach
    void setUp() {
        train = new PassengerTrain("Passenger Test");
    }

    @Test
    @DisplayName("Додавання пасажирського вагону")
    void testAddPassengerWagon() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);

        assertTrue(train.addWagon(wagon));
        assertEquals(1, train.getWagons().size());
    }

    @Test
    @DisplayName("Заборона додавання вантажного вагону")
    void testAddFreightWagonToPassengerTrain() {
        FreightWagon wagon = new FreightWagon(15000, "Coal");

        assertFalse(train.addWagon(wagon));
        assertEquals(0, train.getWagons().size());
    }

    @Test
    @DisplayName("Сортування за комфортом")
    void testSortByComfort() {
        PassengerWagon lowComfort = new PassengerWagon(WagonType.PLATSKART, 54, 1800, ComfortLevel.LOW);
        PassengerWagon highComfort = new PassengerWagon(WagonType.LUX, 18, 800, ComfortLevel.HIGH);

        train.addWagon(lowComfort);
        train.addWagon(highComfort);

        train.sortByComfort();

        // Після сортування першим має бути вагон з вищим комфортом
        assertEquals(highComfort, train.getWagons().get(0));
        assertEquals(lowComfort, train.getWagons().get(1));
    }

    @Test
    @DisplayName("Тестування з мокованими вагонами")
    void testWithMockedWagons() {
        PassengerWagon mockedWagon = mock(PassengerWagon.class);
        when(mockedWagon.getPassengers()).thenReturn(40);
        when(mockedWagon.getComfortLevel()).thenReturn(ComfortLevel.HIGH);

        assertTrue(train.addWagon(mockedWagon));
        assertEquals(1, train.getWagons().size());

        verify(mockedWagon, never()).getPassengers(); // Ще не викликано
        assertEquals(40, train.totalPassengers()); // Тепер викликається
        verify(mockedWagon, times(1)).getPassengers();
    }
}