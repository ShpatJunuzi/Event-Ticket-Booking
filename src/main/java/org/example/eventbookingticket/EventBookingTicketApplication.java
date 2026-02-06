package org.example.eventbookingticket;

import org.example.eventbookingticket.ui.MenuUI;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventBookingTicketApplication {
    public static void main(String[] args) {
        SpringApplication.run(EventBookingTicketApplication.class, args);

        // Start our UI
        MenuUI gui = new MenuUI();
        gui.start();
    }
}