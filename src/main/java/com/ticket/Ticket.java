package com.ticket;

public class Ticket {
    private int id;
    private double price;
    private boolean cancelled;

    public Ticket(int id, double price) {
        this.id = id;
        this.price = price;
        this.cancelled = false;
    }

    public int getId() { return id; }
    public double getPrice() { return price; }
    public boolean isCancelled() { return cancelled; }

    public void cancel() {
        this.cancelled = true;
    }
}