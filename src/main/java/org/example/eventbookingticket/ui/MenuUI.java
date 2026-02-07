package org.example.eventbookingticket.ui;

import org.example.eventbookingticket.service.BookingService;
import org.example.eventbookingticket.dao.EventDAO;
import org.example.eventbookingticket.model.Event;
import org.example.eventbookingticket.model.User;
import org.example.eventbookingticket.service.LoginService;
import java.util.List;
import java.util.Scanner;

public class MenuUI {
    private Scanner scanner = new Scanner(System.in);
    private LoginService loginService = new LoginService();
    private EventDAO eventDAO = new EventDAO();
    private BookingService bookingService = new BookingService();

    public void start() {
        while (true) {
            System.out.println("\n=== EVENT SYSTEM ===");
            System.out.println("1. Login");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) handleLogin();
            else if (choice.equals("0")) break;
        }
    }

    private void handleLogin() {
        System.out.print("User: ");
        String user = scanner.nextLine();
        System.out.print("Pass: ");
        String pass = scanner.nextLine();
        if (loginService.login(user, pass)) showMainMenu();
        else System.out.println("Failed!");
    }

    private void showMainMenu() {
        User user = LoginService.getCurrentUser();
        while (true) {
            System.out.println("\n--- MAIN MENU (" + user.getUsername() + ") ---");
            System.out.println("1. View Events");
            if (user.getRoleId() == 1) {
                System.out.println("2. Admin: Add Event");
                System.out.println("3. Admin: View All Bookings");
            } else {
                System.out.println("2. Book a Ticket");
            }
            System.out.println("0. Logout");

            System.out.print("Action: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                showAllEvents();
            } else if (choice.equals("2")) {
                if (user.getRoleId() == 1) handleAddEvent();
                else handleBooking();
            } else if (choice.equals("3") && user.getRoleId() == 1) {
                eventDAO.showBookings();
            } else if (choice.equals("0")) {
                break;
            }
        }
    }

    private void showAllEvents() {
        List<Event> events = eventDAO.getAllEvents();
        for (Event e : events) {
            System.out.println(e.getEventId() + ": " + e.getTitle() + " (" + e.getAvailableTickets() + ")");
        }
    }

    private void handleAddEvent() {
        try {
            System.out.print("Title: ");
            String t = scanner.nextLine();
            System.out.print("Desc: ");
            String d = scanner.nextLine();
            System.out.print("Tickets: ");
            int q = Integer.parseInt(scanner.nextLine());
            eventDAO.addEvent(t, d, q);
            System.out.println("Added!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Tickets must be a number!");
        }
    }

    private void handleBooking() {
        try {
            System.out.print("Event ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            String result = bookingService.createBooking(LoginService.getCurrentUser().getUserId(), id);
            System.out.println(result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter a number!");
        }
    }
}