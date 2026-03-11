package com.contactmanager.servlet;

import com.contactmanager.model.Contact;
import com.contactmanager.util.ValidationUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@WebServlet("/add-contact")
public class AddContactServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        Map<String, String> errors = ValidationUtil.validateContact(name, email, phone);

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("submittedName", name);
            request.setAttribute("submittedEmail", email);
            request.setAttribute("submittedPhone", phone);
            request.getRequestDispatcher("/jsp/contact-form.jsp").forward(request, response);
            return;
        }

        Contact contact = new Contact(name, email, phone);
        HttpSession session = request.getSession();
        @SuppressWarnings("unchecked")
        List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");
        
        if (contacts == null) {
            contacts = new ArrayList<>();
            session.setAttribute("contacts", contacts);
        }
        
        contacts.add(contact);
        session.setAttribute("successMessage", "Contact added successfully!");
        response.sendRedirect(request.getContextPath() + "/contacts");
    }
}