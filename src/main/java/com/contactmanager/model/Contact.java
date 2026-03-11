package com.contactmanager.model;

import java.io.Serializable;

public class Contact implements Serializable {
    private static int idCounter = 0;
    private int id;
    private String name;
    private String email;
    private String phone;

    public Contact() {}

    public Contact(String name, String email, String phone) {
        this.id = ++idCounter;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}