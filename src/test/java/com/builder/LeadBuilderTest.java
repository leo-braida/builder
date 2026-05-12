package com.builder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

@ExtendWith(MockitoExtension.class)
class LeadBuilderTest {

    @Test
    void shouldBuildLeadWithAllFieldsIncludingSpecificDate() {
        LocalDateTime specificDate = LocalDateTime.of(2026, 5, 11, 10, 30, 0);

        Lead lead = new LeadBuilder()
            .withClient("Acme Corp")
            .withOrigin("Web")
            .withOriginDate(specificDate)
            .withScore(95)
            .build();

        assertEquals("Acme Corp", lead.getClient());
        assertEquals("Web", lead.getOrigin());
        assertEquals(specificDate, lead.getOriginDate());
        assertEquals(95, lead.getScore());
    }

    @Test
    void shouldBuildLeadWithDefaultOriginDateWhenNotProvided() {
        LocalDateTime fixedNow = LocalDateTime.of(2026, 5, 11, 10, 0, 0);

        try (MockedStatic<LocalDateTime> mocked = mockStatic(LocalDateTime.class)) {
            mocked.when(LocalDateTime::now).thenReturn(fixedNow);

            Lead lead = new LeadBuilder()
                .withClient("Acme Corp")
                .withOrigin("Web")
                .build();

            assertEquals("Acme Corp", lead.getClient());
            assertEquals("Web", lead.getOrigin());
            assertEquals(fixedNow, lead.getOriginDate());
        }
    }

    @Test
    void shouldThrowExceptionWhenBuildingWithoutClient() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new LeadBuilder()
                .withOrigin("Web")
                .build()
        );
        assertTrue(exception.getMessage().toLowerCase().contains("client"));
    }

    @Test
    void shouldThrowExceptionWhenBuildingWithoutOrigin() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            new LeadBuilder()
                .withClient("Acme Corp")
                .build()
        );
        assertTrue(exception.getMessage().toLowerCase().contains("origin"));
    }

    @Test
    void shouldThrowExceptionWhenBuildingWithoutClientAndOrigin() {
        assertThrows(IllegalArgumentException.class, () ->
            new LeadBuilder().build()
        );
    }
}
