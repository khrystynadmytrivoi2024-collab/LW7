package test.java.transport.model;

import transport.model.ComfortLevel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ComfortLevelTest {

    @Test
    @DisplayName("Перевірка значень enum ComfortLevel")
    void testComfortLevelValues() {
        ComfortLevel[] levels = ComfortLevel.values();

        assertEquals(4, levels.length);
        assertEquals(ComfortLevel.LOW, levels[0]);
        assertEquals(ComfortLevel.MEDIUM, levels[1]);
        assertEquals(ComfortLevel.HIGH, levels[2]);
        assertEquals(ComfortLevel.LUXURY, levels[3]);
    }

    @Test
    @DisplayName("Перевірка valueOf для ComfortLevel")
    void testComfortLevelValueOf() {
        assertEquals(ComfortLevel.LOW, ComfortLevel.valueOf("LOW"));
        assertEquals(ComfortLevel.MEDIUM, ComfortLevel.valueOf("MEDIUM"));
        assertEquals(ComfortLevel.HIGH, ComfortLevel.valueOf("HIGH"));
        assertEquals(ComfortLevel.LUXURY, ComfortLevel.valueOf("LUXURY"));
    }

    @Test
    @DisplayName("Перевірка порядку ComfortLevel")
    void testComfortLevelOrder() {
        assertEquals(0, ComfortLevel.LOW.ordinal());
        assertEquals(1, ComfortLevel.MEDIUM.ordinal());
        assertEquals(2, ComfortLevel.HIGH.ordinal());
        assertEquals(3, ComfortLevel.LUXURY.ordinal());
    }

    @Test
    @DisplayName("Тестування з мокованим сервісом, який використовує ComfortLevel")
    void testComfortLevelInMockedService() {
        // Створюємо мок сервісу
        ComfortService mockedService = mock(ComfortService.class);

        // Налаштовуємо поведінку
        when(mockedService.getComfortPrice(ComfortLevel.LOW)).thenReturn(100.0);
        when(mockedService.getComfortPrice(ComfortLevel.MEDIUM)).thenReturn(200.0);
        when(mockedService.getComfortPrice(ComfortLevel.HIGH)).thenReturn(300.0);
        when(mockedService.getComfortPrice(ComfortLevel.LUXURY)).thenReturn(500.0);

        when(mockedService.isComfortAvailable(ComfortLevel.LUXURY)).thenReturn(true);

        // Тестуємо взаємодію
        assertEquals(100.0, mockedService.getComfortPrice(ComfortLevel.LOW), 0.01);
        assertEquals(500.0, mockedService.getComfortPrice(ComfortLevel.LUXURY), 0.01);
        assertTrue(mockedService.isComfortAvailable(ComfortLevel.LUXURY));

        // Перевіряємо виклики
        verify(mockedService, times(1)).getComfortPrice(ComfortLevel.LOW);
        verify(mockedService, times(1)).getComfortPrice(ComfortLevel.LUXURY);
        verify(mockedService, times(1)).isComfortAvailable(ComfortLevel.LUXURY);
    }

    // Допоміжний інтерфейс для демонстрації моків
    interface ComfortService {
        double getComfortPrice(ComfortLevel level);
        boolean isComfortAvailable(ComfortLevel level);
    }
}