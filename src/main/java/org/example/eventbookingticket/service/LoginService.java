package org.example.eventbookingticket.service;

import org.example.eventbookingticket.dao.UserDAO;
import org.example.eventbookingticket.model.User;

public class LoginService {
    private UserDAO userDAO = new UserDAO();
    private static User currentUser; // This stores the logged-in user

    public boolean login(String username, String password) {
        User user = userDAO.login(username, password);

        if (user != null) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }
}