package test.java.transport.model;

import transport.model.WagonType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WagonTypeTest {

    @Test
    @DisplayName("Перевірка значень enum WagonType")
    void testWagonTypeValues() {
        WagonType[] types = WagonType.values();

        assertEquals(4, types.length);
        assertArrayEquals(new WagonType[]{WagonType.KUPE, WagonType.PLATSKART, WagonType.LUX, WagonType.BUSINESS}, types);
    }

    @Test
    @DisplayName("Перевірка valueOf для WagonType")
    void testWagonTypeValueOf() {
        assertEquals(WagonType.KUPE, WagonType.valueOf("KUPE"));
        assertEquals(WagonType.PLATSKART, WagonType.valueOf("PLATSKART"));
        assertEquals(WagonType.LUX, WagonType.valueOf("LUX"));
        assertEquals(WagonType.BUSINESS, WagonType.valueOf("BUSINESS"));
    }

    @Test
    @DisplayName("Тестування ordinal значень")
    void testWagonTypeOrdinals() {
        assertEquals(0, WagonType.KUPE.ordinal());
        assertEquals(1, WagonType.PLATSKART.ordinal());
        assertEquals(2, WagonType.LUX.ordinal());
        assertEquals(3, WagonType.BUSINESS.ordinal());
    }

    @Test
    @DisplayName("Тестування name() методів")
    void testWagonTypeNames() {
        assertEquals("KUPE", WagonType.KUPE.name());
        assertEquals("PLATSKART", WagonType.PLATSKART.name());
        assertEquals("LUX", WagonType.LUX.name());
        assertEquals("BUSINESS", WagonType.BUSINESS.name());
    }

    @Test
    @DisplayName("Тестування з мокованим сервісом, який використовує WagonType")
    void testWagonTypeInMockedService() {
        // Створюємо мок сервісу, який працює з типами вагонів
        WagonService mockedService = mock(WagonService.class);

        // Налаштовуємо поведінку мока
        when(mockedService.getAvailableWagonTypes()).thenReturn(Arrays.asList(
                WagonType.KUPE, WagonType.PLATSKART, WagonType.LUX
        ));

        when(mockedService.isWagonTypeAvailable(WagonType.BUSINESS)).thenReturn(false);
        when(mockedService.isWagonTypeAvailable(WagonType.KUPE)).thenReturn(true);
        when(mockedService.getWagonTypePrice(WagonType.LUX)).thenReturn(1500.0);

        // Тестуємо взаємодію
        List<WagonType> availableTypes = mockedService.getAvailableWagonTypes();
        assertEquals(3, availableTypes.size());

        assertFalse(mockedService.isWagonTypeAvailable(WagonType.BUSINESS));
        assertTrue(mockedService.isWagonTypeAvailable(WagonType.KUPE));

        assertEquals(1500.0, mockedService.getWagonTypePrice(WagonType.LUX), 0.01);

        // Перевіряємо виклики методів
        verify(mockedService, times(1)).getAvailableWagonTypes();
        verify(mockedService, times(1)).isWagonTypeAvailable(WagonType.BUSINESS);
        verify(mockedService, times(1)).isWagonTypeAvailable(WagonType.KUPE);
        verify(mockedService, times(1)).getWagonTypePrice(WagonType.LUX);
    }

    @Test
    @DisplayName("Тестування пошуку вагону за типом з мокованим репозиторієм")
    void testFindWagonByTypeWithMockedRepository() {
        // Створюємо мок репозиторію
        WagonRepository mockedRepository = mock(WagonRepository.class);

        // Налаштовуємо поведінку для пошуку
        when(mockedRepository.findByType(WagonType.KUPE)).thenReturn(
                Arrays.asList("KUPE-001", "KUPE-002")
        );

        when(mockedRepository.findByType(WagonType.LUX)).thenReturn(
                List.of("LUX-001")
        );

        // Тестуємо пошук
        List<String> kupeWagons = mockedRepository.findByType(WagonType.KUPE);
        List<String> luxWagons = mockedRepository.findByType(WagonType.LUX);

        assertEquals(2, kupeWagons.size());
        assertEquals(1, luxWagons.size());

        // Перевіряємо, що методи викликались з правильними параметрами
        verify(mockedRepository).findByType(WagonType.KUPE);
        verify(mockedRepository).findByType(WagonType.LUX);
    }

    @Test
    @DisplayName("Тестування обробки некоректного типу вагону")
    void testInvalidWagonTypeHandling() {
        WagonService mockedService = mock(WagonService.class);

        // Налаштовуємо виняток для null типу
        when(mockedService.getWagonTypePrice(isNull()))
                .thenThrow(new IllegalArgumentException("Wagon type cannot be null"));

        // Тестуємо виняток
        assertThrows(IllegalArgumentException.class, () -> mockedService.getWagonTypePrice(null));

        // Перевіряємо виклик
        verify(mockedService, times(1)).getWagonTypePrice(isNull());
    }

    @Test
    @DisplayName("Тестування всіх значень enum через мокований сервіс")
    void testAllWagonTypesThroughMockedService() {
        WagonService mockedService = mock(WagonService.class);

        // Налаштовуємо різні ціни для різних типів
        when(mockedService.getWagonTypePrice(WagonType.KUPE)).thenReturn(800.0);
        when(mockedService.getWagonTypePrice(WagonType.PLATSKART)).thenReturn(500.0);
        when(mockedService.getWagonTypePrice(WagonType.LUX)).thenReturn(1200.0);
        when(mockedService.getWagonTypePrice(WagonType.BUSINESS)).thenReturn(1500.0);

        // Перевіряємо всі типи
        assertEquals(800.0, mockedService.getWagonTypePrice(WagonType.KUPE), 0.01);
        assertEquals(500.0, mockedService.getWagonTypePrice(WagonType.PLATSKART), 0.01);
        assertEquals(1200.0, mockedService.getWagonTypePrice(WagonType.LUX), 0.01);
        assertEquals(1500.0, mockedService.getWagonTypePrice(WagonType.BUSINESS), 0.01);

        // Перевіряємо, що всі методи викликались
        verify(mockedService, times(1)).getWagonTypePrice(WagonType.KUPE);
        verify(mockedService, times(1)).getWagonTypePrice(WagonType.PLATSKART);
        verify(mockedService, times(1)).getWagonTypePrice(WagonType.LUX);
        verify(mockedService, times(1)).getWagonTypePrice(WagonType.BUSINESS);
    }

    // Допоміжні інтерфейси для демонстрації моків
    interface WagonService {
        List<WagonType> getAvailableWagonTypes();
        boolean isWagonTypeAvailable(WagonType type);
        double getWagonTypePrice(WagonType type);
    }

    interface WagonRepository {
        List<String> findByType(WagonType type);
    }
}