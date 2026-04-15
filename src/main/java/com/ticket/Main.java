package com.ticket;

public class Main {
    public static void main(String[] args) {
        Ticket ticket = new Ticket(1, 1000);
        CancellationService service = new CancellationService();

        double refund = service.cancelTicket(ticket);

        System.out.println("Refund Amount: " + refund);
    }
}