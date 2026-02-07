package org.example.eventbookingticket.dao;

import org.example.eventbookingticket.model.Event;
import org.example.eventbookingticket.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public List<Event> getAllEvents() {
        List<Event> list = new ArrayList<>();
        String sql = "{call sp_GetAllEvents()}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new Event(
                        rs.getInt("eventId"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getInt("availableTickets")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addEvent(String title, String desc, int tickets) {
        String sql = "{call sp_AddEvent(?, ?, ?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, desc);
            stmt.setInt(3, tickets);
            stmt.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean bookTicket(int userId, int eventId) {
        String sql = "{call sp_BookTicket(?, ?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, eventId);
            stmt.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public void showBookings() {
        String sql = "SELECT * FROM vw_AllTickets";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- SYSTEM BOOKINGS ---");
            while (rs.next()) {
                System.out.println(rs.getString("username") + " bought " + rs.getString("title"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public Event getEventById(int id) {
        for (Event e : getAllEvents()) {
            if (e.getEventId() == id) {
                return e;
            }
        }
        return null;
    }
}