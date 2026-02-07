package org.example.eventbookingticket.service;

import org.example.eventbookingticket.dao.EventDAO;
import org.example.eventbookingticket.dao.TicketDAO;
import org.example.eventbookingticket.model.Event;

public class BookingService {
    private EventDAO eventDAO = new EventDAO();
    private TicketDAO ticketDAO = new TicketDAO();

    public String createBooking(int userId, int eventId) {
        Event event = eventDAO.getEventById(eventId);

        if (event == null) {
            return "Error: Event not found!";
        }

        if (event.getAvailableTickets() <= 0) {
            return "Error: No tickets available!";
        }

        eventDAO.bookTicket(userId, eventId);
        return "Success: Ticket booked!";
    }
}