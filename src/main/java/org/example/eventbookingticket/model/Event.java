package org.example.eventbookingticket.model;

public class Event {
    private int eventId;
    private String title;
    private String description;
    private int availableTickets;

    public Event(int eventId, String title, String description, int availableTickets) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.availableTickets = availableTickets;
    }

    public int getEventId() {
        return eventId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }
}