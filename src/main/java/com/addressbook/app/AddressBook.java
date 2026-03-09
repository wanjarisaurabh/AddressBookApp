package com.addressbook.app;

import java.util.ArrayList;

public class AddressBook {
    private ArrayList<Contact> contacts;

    public AddressBook() {
        this.contacts = new ArrayList<>();
    }

    public void addContact(Contact contact) {
        boolean isDuplicate = contacts.stream()
            .anyMatch(c -> c.equals(contact));
        
        if (isDuplicate) {
            System.out.println("Duplicate contact! A person with name '" + 
                contact.getFirstName() + " " + contact.getLastName() + "' already exists.");
        } else {
            contacts.add(contact);
            System.out.println("Contact added successfully!");
        }
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    public void displayContact() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
        } else {
            System.out.println("\nAll Contacts:");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println("\n--- Contact " + (i + 1) + " ---");
                System.out.println(contacts.get(i));
            }
        }
    }

    public boolean editContact(String firstName, String lastName, Contact updatedContact) {
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            if (contact.getFirstName().equalsIgnoreCase(firstName) && contact.getLastName().equalsIgnoreCase(lastName)) {
                contacts.set(i, updatedContact);
                System.out.println("Contact updated successfully!");
                return true;
            }
        }
        System.out.println("Contact not found!");
        return false;
    }

    public boolean deleteContact(String firstName, String lastName) {
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            if (contact.getFirstName().equalsIgnoreCase(firstName) && contact.getLastName().equalsIgnoreCase(lastName)) {
                contacts.remove(i);
                System.out.println("Contact deleted successfully!");
                return true;
            }
        }
        System.out.println("Contact not found!");
        return false;
    }
}