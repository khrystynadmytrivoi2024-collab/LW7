package test.java.transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import transport.model.*;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TrainTest {
    private PassengerTrain passengerTrain;
    private PassengerWagon passengerWagon;

    @BeforeEach
    void setUp() {
        passengerTrain = new PassengerTrain("Test Passenger Train");
        passengerWagon = mock(PassengerWagon.class);
        FreightWagon freightWagon = mock(FreightWagon.class);

        when(passengerWagon.getPassengers()).thenReturn(30);
        when(passengerWagon.getBaggageWeight()).thenReturn(1000.0);
        when(passengerWagon.getComfortLevel()).thenReturn(ComfortLevel.MEDIUM);

        when(freightWagon.getPassengers()).thenReturn(0);
        when(freightWagon.getBaggageWeight()).thenReturn(15000.0);
        when(freightWagon.getComfortLevel()).thenReturn(ComfortLevel.LOW);
    }

    @Test
    @DisplayName("Додавання вагону до пасажирського потяга")
    void testAddWagonToPassengerTrain() {
        assertTrue(passengerTrain.addWagon(passengerWagon));
        assertEquals(1, passengerTrain.getWagons().size());
    }

    @Test
    @DisplayName("Загальна кількість пасажирів у пасажирському потязі")
    void testTotalPassengers() {
        passengerTrain.addWagon(passengerWagon);

        PassengerWagon anotherWagon = mock(PassengerWagon.class);
        when(anotherWagon.getPassengers()).thenReturn(20);
        passengerTrain.addWagon(anotherWagon);

        assertEquals(50, passengerTrain.totalPassengers());

        verify(passengerWagon, atLeastOnce()).getPassengers();
        verify(anotherWagon, atLeastOnce()).getPassengers();
    }

    @Test
    @DisplayName("Загальна вага багажу")
    void testTotalBaggage() {
        passengerTrain.addWagon(passengerWagon);

        // Для пасажирського потяга не можна додати вантажний вагон, тому додаємо ще один пасажирський
        PassengerWagon anotherPassengerWagon = mock(PassengerWagon.class);
        when(anotherPassengerWagon.getBaggageWeight()).thenReturn(500.0);
        passengerTrain.addWagon(anotherPassengerWagon);

        assertEquals(1500.0, passengerTrain.totalBaggage(), 0.01);

        verify(passengerWagon).getBaggageWeight();
        verify(anotherPassengerWagon).getBaggageWeight();
    }

    @Test
    @DisplayName("Найкомфортніший вагон у пасажирському потязі")
    void testGetMostComfortable() {
        PassengerWagon lowComfort = mock(PassengerWagon.class);
        PassengerWagon highComfort = mock(PassengerWagon.class);

        when(lowComfort.getComfortLevel()).thenReturn(ComfortLevel.LOW);
        when(highComfort.getComfortLevel()).thenReturn(ComfortLevel.HIGH);

        passengerTrain.addWagon(lowComfort);
        passengerTrain.addWagon(highComfort);

        assertEquals(highComfort, passengerTrain.getMostComfortable());

        verify(lowComfort, atLeastOnce()).getComfortLevel();
        verify(highComfort, atLeastOnce()).getComfortLevel();
    }

    @Test
    @DisplayName("Пошук за рівнем комфорту в пасажирському потязі")
    void testSearchByComfort() {
        PassengerWagon mediumWagon1 = mock(PassengerWagon.class);
        PassengerWagon mediumWagon2 = mock(PassengerWagon.class);
        PassengerWagon highWagon = mock(PassengerWagon.class);

        when(mediumWagon1.getComfortLevel()).thenReturn(ComfortLevel.MEDIUM);
        when(mediumWagon2.getComfortLevel()).thenReturn(ComfortLevel.MEDIUM);
        when(highWagon.getComfortLevel()).thenReturn(ComfortLevel.HIGH);

        passengerTrain.addWagon(mediumWagon1);
        passengerTrain.addWagon(mediumWagon2);
        passengerTrain.addWagon(highWagon);

        List<Wagon> result = passengerTrain.searchByComfort(ComfortLevel.MEDIUM);
        assertEquals(2, result.size());
        assertTrue(result.contains(mediumWagon1));
        assertTrue(result.contains(mediumWagon2));
    }

    @Test
    @DisplayName("Пошук за мінімальною вагою багажу в пасажирському потязі")
    void testSearchByMinBaggage() {
        PassengerWagon lightWagon = mock(PassengerWagon.class);
        PassengerWagon heavyWagon = mock(PassengerWagon.class);

        when(lightWagon.getBaggageWeight()).thenReturn(500.0);
        when(heavyWagon.getBaggageWeight()).thenReturn(2000.0);

        passengerTrain.addWagon(lightWagon);
        passengerTrain.addWagon(heavyWagon);

        List<Wagon> result = passengerTrain.searchByMinBaggage(1000.0);
        assertEquals(1, result.size());
        assertEquals(heavyWagon, result.getFirst());

        verify(lightWagon).getBaggageWeight();
        verify(heavyWagon).getBaggageWeight();
    }

    @Test
    @DisplayName("Тестування вантажного потяга")
    void testFreightTrainSpecifics() {
        FreightTrain freightTrain = new FreightTrain("Test Freight Train");
        FreightWagon wagon1 = mock(FreightWagon.class);
        FreightWagon wagon2 = mock(FreightWagon.class);

        when(wagon1.getBaggageWeight()).thenReturn(10000.0);
        when(wagon2.getBaggageWeight()).thenReturn(15000.0);

        freightTrain.addWagon(wagon1);
        freightTrain.addWagon(wagon2);

        assertEquals(25000.0, freightTrain.getTotalCargo(), 0.01);
        assertEquals(25000.0, freightTrain.totalBaggage(), 0.01);

        verify(wagon1, atLeastOnce()).getBaggageWeight();
        verify(wagon2, atLeastOnce()).getBaggageWeight();
    }
}