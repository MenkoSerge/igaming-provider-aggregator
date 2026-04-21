package com.igaming.provider_aggregator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@org.mockito.junit.jupiter.MockitoSettings(strictness = org.mockito.quality.Strictness.LENIENT)
class AggregatorServiceTest {

    @Mock
    ProviderRouter providerRouter;
    // Фейковый роутер — не обращается к реальным провайдерам

    @Mock
    RequestLogRepository logRepository;
    // Фейковый репозиторий — не идёт в БД

    @Mock
    GameProvider mockProvider;
    // Фейковый провайдер — возвращает что мы скажем

    @InjectMocks
    AggregatorService aggregatorService;
    // Реальный сервис с моками внутри

    @BeforeEach
    void setUp() {
        // Перед каждым тестом — роутер возвращает наш mockProvider
        when(providerRouter.getProvider("pragmatic"))
                .thenReturn(mockProvider);
    }

    @Test
        // Тест 1: getLaunchUrl — успешный запрос
    void getLaunchUrl_validProvider_returnsUrl() {
        // Arrange — говорим моку что вернуть
        when(mockProvider.getLaunchUrl("sweet-bonanza", "user-1", "token123"))
                .thenReturn("https://mock.pragmatic.com/launch?game=sweet-bonanza");

        // Act
        String url = aggregatorService.getLaunchUrl(
                "pragmatic", "sweet-bonanza", "user-1", "token123"
        );

        // Assert
        assertEquals("https://mock.pragmatic.com/launch?game=sweet-bonanza", url);
        // Проверяем что лог был сохранён
        verify(logRepository, times(1)).save(any());
    }

    @Test
        // Тест 2: debit — успешное списание
    void debit_validProvider_returnsNewBalance() {
        // Arrange
        when(mockProvider.debit("user-1", "tx-001", 500L))
                .thenReturn(9500L);

        // Act
        long newBalance = aggregatorService.debit(
                "pragmatic", "user-1", "tx-001", 500L
        );

        // Assert
        assertEquals(9500L, newBalance);
        verify(logRepository, times(1)).save(any());
    }

    @Test
        // Тест 3: debit — неизвестный провайдер бросает исключение
    void debit_unknownProvider_throwsException() {
        // Arrange — роутер не знает этого провайдера
        when(providerRouter.getProvider("unknown"))
                .thenThrow(new IllegalArgumentException("Unknown provider: unknown"));

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            aggregatorService.debit("unknown", "user-1", "tx-001", 500L);
        });

        // Лог должен быть сохранён даже при ошибке
        verify(logRepository, times(1)).save(any());
    }

    @Test
        // Тест 4: credit — успешное зачисление
    void credit_validProvider_returnsNewBalance() {
        // Arrange
        when(mockProvider.credit("user-1", "tx-002", 1000L))
                .thenReturn(10500L);

        // Act
        long newBalance = aggregatorService.credit(
                "pragmatic", "user-1", "tx-002", 1000L
        );

        // Assert
        assertEquals(10500L, newBalance);
        verify(logRepository, times(1)).save(any());
    }

    @Test
        // Тест 5: getLaunchUrl — провайдер бросает исключение — лог сохраняется
    void getLaunchUrl_providerThrowsException_logsSavedWithError() {
        // Arrange
        when(mockProvider.getLaunchUrl(any(), any(), any()))
                .thenThrow(new RuntimeException("Provider unavailable"));

        // Act + Assert
        assertThrows(RuntimeException.class, () -> {
            aggregatorService.getLaunchUrl(
                    "pragmatic", "sweet-bonanza", "user-1", "token123"
            );
        });

        // Лог должен быть сохранён даже при ошибке провайдера
        verify(logRepository, times(1)).save(any());
    }
}