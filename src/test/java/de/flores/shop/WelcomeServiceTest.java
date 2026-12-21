package de.flores.shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WelcomeServiceTest {

    @Test
    void shouldReturnWelcomeMessage() {
        WelcomeService service = new WelcomeService();
        assertEquals("Willkommen im Blumensamen-Shop der Flores GmbH!", service.getWelcomeMessage());
    }
}
