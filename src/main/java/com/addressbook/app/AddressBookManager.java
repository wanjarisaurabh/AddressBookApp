package com.addressbook.app;

import java.util.HashMap;
import java.util.Map;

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
}
