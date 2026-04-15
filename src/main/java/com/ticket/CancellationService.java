package com.ticket;

public class CancellationService {

    public double cancelTicket(Ticket ticket) {
        if (ticket.isCancelled()) {
            return 0;
        }

        ticket.cancel();

        // Refund logic (example: 80% refund)
        return ticket.getPrice() * 0.8;
    }
}