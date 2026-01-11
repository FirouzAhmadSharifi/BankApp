package com.firouz.bank.manager;

import com.firouz.bank.model.Customer;

import java.io.*;
import java.util.LinkedHashSet;
import java.util.Set;

public class CustomerManager {

    private final String PATH = "customers.txt";
    Set<Customer> list = new LinkedHashSet<>();

    public void loadFromFile() {
        File file = new File(PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double balance = Double.parseDouble(parts[2]);

                list.add(Customer.create(id, name, balance));
            }
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATH))) {
            for (Customer c : list) {
                writer.write(c.getId() + "," + c.getOwner() + "," + c.getBalance());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    public void addCustomer(Customer customer) {
        list.add(customer);
        saveToFile();
    }

    public Customer findById(int id) {
        for (Customer c : list) {
            if (c.getId() == id)
                return c;
        }
        return null;
    }
}
