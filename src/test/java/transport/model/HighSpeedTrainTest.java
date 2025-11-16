package test.java.transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import transport.model.ComfortLevel;
import transport.model.HighSpeedTrain;
import transport.model.PassengerWagon;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HighSpeedTrainTest {
    private HighSpeedTrain train;
    private PassengerWagon highComfortWagon;
    private PassengerWagon lowComfortWagon;

    @BeforeEach
    void setUp() {
        train = new HighSpeedTrain("HS Test");
        highComfortWagon = mock(PassengerWagon.class);
        lowComfortWagon = mock(PassengerWagon.class);

        when(highComfortWagon.getComfortLevel()).thenReturn(transport.model.ComfortLevel.HIGH);
        when(lowComfortWagon.getComfortLevel()).thenReturn(transport.model.ComfortLevel.LOW);
    }

    @Test
    @DisplayName("Додавання висококомфортного вагону")
    void testAddHighComfortWagon() {
        assertTrue(train.addWagon(highComfortWagon));
        assertEquals(1, train.getWagons().size());

        verify(highComfortWagon).getComfortLevel();
    }

    @Test
    @DisplayName("Заборона додавання низькокомфортного вагону")
    void testAddLowComfortWagon() {
        assertFalse(train.addWagon(lowComfortWagon));
        assertEquals(0, train.getWagons().size());

        verify(lowComfortWagon).getComfortLevel();
    }

    @Test
    @DisplayName("Обмеження максимальної кількості вагонів")
    void testMaxWagonsLimit() {
        // Додаємо 5 висококомфортних вагонів
        for (int i = 0; i < 5; i++) {
            PassengerWagon wagon = mock(PassengerWagon.class);
            when(wagon.getComfortLevel()).thenReturn(transport.model.ComfortLevel.HIGH);
            train.addWagon(wagon);
        }

        // Спроба додати шостий вагон
        PassengerWagon extraWagon = mock(PassengerWagon.class);
        when(extraWagon.getComfortLevel()).thenReturn(ComfortLevel.HIGH);

        assertFalse(train.addWagon(extraWagon));
        assertEquals(5, train.getWagons().size());
    }
}