package com.addressbook.app;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AddressBookManager {
    private Map<String, AddressBook> addressBooks;

    public AddressBookManager() {
        this.addressBooks = new HashMap<>();
    }

    public void addAddressBook(String name) {
        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book with name '" + name + "' already exists!");
        } else {
            addressBooks.put(name, new AddressBook());
            System.out.println("Address Book '" + name + "' created successfully!");
        }
    }

    public AddressBook getAddressBook(String name) {
        return addressBooks.get(name);
    }

    public Map<String, AddressBook> getAllAddressBooks() {
        return addressBooks;
    }

    public void displayAllAddressBooks() {
        if (addressBooks.isEmpty()) {
            System.out.println("No address books found!");
        } else {
            System.out.println("\nAvailable Address Books:");
            for (String name : addressBooks.keySet()) {
                System.out.println("- " + name);
            }
        }
    }

    public boolean hasAddressBook(String name) {
        return addressBooks.containsKey(name);
    }

    public List<Contact> searchByCity(String city) {
        return addressBooks.values().stream()
            .flatMap(book -> book.getContacts().stream())
            .filter(contact -> contact.getCity().equalsIgnoreCase(city))
            .collect(Collectors.toList());
    }

    public List<Contact> searchByState(String state) {
        return addressBooks.values().stream()
            .flatMap(book -> book.getContacts().stream())
            .filter(contact -> contact.getState().equalsIgnoreCase(state))
            .collect(Collectors.toList());
    }
}