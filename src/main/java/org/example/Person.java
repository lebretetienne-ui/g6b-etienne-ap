package org.example;

public class Person {
    // Private attributes
    private String id;
    private String name;
    private String address;
    private String contact;

    // Constructor
    public Person(String id, String name, String address, String contact) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contact = contact;
    }

    // Getters
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public String getContact() {
        return contact;
    }

    //Setters (no setter for ID
    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getInfo(){
        return "Name: " + name + ", ID: " + id + ", Address: " + address + ", Contact: " + contact;
    }

}
