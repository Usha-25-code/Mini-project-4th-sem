package model;

public class Contact {
    public String name;
    public String phone;
    public String email;

    public Contact(String name, String phone, String email) {
        this.name = name.trim();
        this.phone = phone.trim();
        this.email = email.trim();
    }
}