package org.example.eventbookingticket.model;

public class Ticket {
    private int ticketId;
    private int userId;
    private int eventId;
    private String purchaseDate;

    public Ticket(int ticketId, int userId, int eventId, String purchaseDate) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.eventId = eventId;
        this.purchaseDate = purchaseDate;
    }

    public int getTicketId() { return ticketId; }
    public int getUserId() { return userId; }
    public int getEventId() { return eventId; }
}