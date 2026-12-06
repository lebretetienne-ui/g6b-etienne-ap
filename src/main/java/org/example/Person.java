package org.example;

public class Person {

    private String id;
    private String name;
    private String address;
    private String contact;

    public Person(String id, String name, String address, String contact) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contact = contact;
    }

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

    // No setter for id: it should not change after creation
    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    // Diagram method: ObtenirInfos()
    public String getInfo() {
        return "ID: " + id
                + " | Name: " + name
                + " | Address: " + address
                + " | Contact: " + contact;
    }
}
