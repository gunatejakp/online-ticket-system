package com.ticket;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CancellationServiceTest {

    @Test
    public void testRefundCalculation() {
        Ticket ticket = new Ticket(1, 1000);
        CancellationService service = new CancellationService();

        double refund = service.cancelTicket(ticket);

        assertEquals(800, refund);
    }

    @Test
    public void testAlreadyCancelled() {
        Ticket ticket = new Ticket(1, 1000);
        CancellationService service = new CancellationService();

        service.cancelTicket(ticket);
        double refund = service.cancelTicket(ticket);

        assertEquals(0, refund);
    }
}