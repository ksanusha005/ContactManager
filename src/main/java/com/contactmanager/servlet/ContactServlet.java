package com.contactmanager.servlet;

import com.contactmanager.model.Contact;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/contacts")
public class ContactServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            request.getRequestDispatcher("/jsp/contact-form.jsp").forward(request, response);
        } else {
            HttpSession session = request.getSession();
            @SuppressWarnings("unchecked")
            List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");
            if (contacts == null) {
                contacts = new ArrayList<>();
                contacts.add(new Contact("John Doe", "john@example.com", "1234567890"));
                contacts.add(new Contact("Jane Smith", "jane@example.com", "0987654321"));
                session.setAttribute("contacts", contacts);
            }
            request.setAttribute("contacts", contacts);
            request.getRequestDispatcher("/jsp/contact-list.jsp").forward(request, response);
        }
    }
}