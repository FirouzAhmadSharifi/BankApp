package com.firouz.bank.service;

import com.firouz.bank.manager.CustomerManager;
import com.firouz.bank.model.Customer;

public class BankService {

    private CustomerManager manager;

    public BankService(CustomerManager manager) {
        this.manager = manager;
    }

    public void deposit(int id, double amount) {
        Customer c = manager.findById(id);
        if (c == null) {
            System.out.println("Customer not found");
            return;
        }
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        c.setBalance(c.getBalance() + amount);
        manager.saveToFile();
        System.out.println("Deposit successful!");
    }

    public void withdraw(int id, double amount) {
        Customer c = manager.findById(id);
        if (c == null) {
            System.out.println("Customer not found");
            return;
        }
        if (amount > c.getBalance()) {
            System.out.println("Not enough balance");
            return;
        }
        c.setBalance(c.getBalance() - amount);
        manager.saveToFile();
        System.out.println("Withdraw successful!");
    }

    public void showBalance(int id) {
        Customer c = manager.findById(id);
        if (c == null) {
            System.out.println("Customer not found");
            return;
        }
        System.out.println("Customer: " + c.getOwner() + " | Balance: $" + c.getBalance());
    }
}
