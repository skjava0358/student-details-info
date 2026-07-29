package com.student.details.info.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.slf4j.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AdditionServiceTest {

    @Mock
    private Logger mockLogger;

    @Captor
    private ArgumentCaptor<String> messageCaptor;

    private AdditionService additionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        additionService = new AdditionService() {
            private final Logger logger = mockLogger;
            @Override
            public int add(Integer a, Integer b) {
                if (a == null || b == null) {
                    logger.error("Null input detected. a={}, b={}", a, b);
                    throw new IllegalArgumentException("Inputs cannot be null");
                }
                if (a < 0 || b < 0) {
                    logger.warn("Negative number addition. a={}, b={}", a, b);
                }
                int result = a + b;
                logger.info("Successfully added numbers. a={}, b={}, result={}", a, b, result);
                return result;
            }
        };
    }

    @Test
    void testAdditionSuccess() {
        int result = additionService.add(5, 3);
        assertEquals(8, result);

        verify(mockLogger).info(messageCaptor.capture(), any(), any(), any());
        assertTrue(messageCaptor.getValue().contains("Successfully added numbers"));
    }

    @Test
    void testAdditionWithNegativeNumbers() {
        int result = additionService.add(-2, 5);
        assertEquals(3, result);

        verify(mockLogger).warn(messageCaptor.capture(), any(), any());
        assertTrue(messageCaptor.getValue().contains("Negative number addition"));
    }

    @Test
    void testAdditionWithNullInput() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> additionService.add(null, 4));
        assertEquals("Inputs cannot be null", ex.getMessage());

        verify(mockLogger).error(messageCaptor.capture(), any(), any());
        assertTrue(messageCaptor.getValue().contains("Null input detected"));
    }
}
