package test.java.transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import transport.model.ComfortLevel;
import transport.model.FreightTrain;
import transport.model.FreightWagon;
import transport.model.PassengerWagon;
import transport.model.WagonType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FreightTrainTest {
    private FreightTrain train;

    @BeforeEach
    void setUp() {
        train = new FreightTrain("Freight Test");
    }

    @Test
    @DisplayName("Додавання вантажного вагону")
    void testAddFreightWagon() {
        FreightWagon wagon = new FreightWagon(15000, "Coal");

        assertTrue(train.addWagon(wagon));
        assertEquals(1, train.getWagons().size());
        assertEquals(15000.0, train.getTotalCargo(), 0.01);
    }

    @Test
    @DisplayName("Заборона додавання пасажирського вагону")
    void testAddPassengerWagonToFreightTrain() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);

        assertFalse(train.addWagon(wagon));
        assertEquals(0, train.getWagons().size());
    }

    @Test
    @DisplayName("Розрахунок загального тоннажу")
    void testTotalCargoCalculation() {
        train.addWagon(new FreightWagon(10000, "Coal"));
        train.addWagon(new FreightWagon(15000, "Metal"));

        assertEquals(25000.0, train.getTotalCargo(), 0.01);
    }

    @Test
    @DisplayName("Видалення вантажного вагону")
    void testRemoveFreightWagon() {
        FreightWagon wagon = new FreightWagon(15000, "Coal");
        train.addWagon(wagon);

        train.removeWagon(0);
        assertEquals(0, train.getWagons().size());
        assertEquals(0.0, train.getTotalCargo(), 0.01);
    }

    @Test
    @DisplayName("Тестування з мокованими вагонами")
    void testWithMockedWagons() {
        // Мокаємо вантажний вагон
        FreightWagon mockedWagon = mock(FreightWagon.class);
        when(mockedWagon.getBaggageWeight()).thenReturn(20000.0);

        // Додаємо мокований вагон
        assertTrue(train.addWagon(mockedWagon));
        assertEquals(1, train.getWagons().size());

        // Перевіряємо, що методи викликались
        verify(mockedWagon, atLeastOnce()).getBaggageWeight();
    }

    @Test
    @DisplayName("Тестування з мокованим потягом")
    void testMockedTrainBehavior() {
        // Мокаємо потяг
        FreightTrain mockedTrain = mock(FreightTrain.class);
        when(mockedTrain.getTrainName()).thenReturn("Mocked Freight Train");
        when(mockedTrain.getTotalCargo()).thenReturn(50000.0);
        when(mockedTrain.getWagons()).thenReturn(java.util.List.of());

        assertEquals("Mocked Freight Train", mockedTrain.getTrainName());
        assertEquals(50000.0, mockedTrain.getTotalCargo(), 0.01);
        assertTrue(mockedTrain.getWagons().isEmpty());

        verify(mockedTrain, times(1)).getTrainName();
        verify(mockedTrain, times(1)).getTotalCargo();
        verify(mockedTrain, times(1)).getWagons();
    }
}