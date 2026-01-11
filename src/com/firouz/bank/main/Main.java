package com.firouz.bank.main;

import com.firouz.bank.manager.CustomerManager;
import com.firouz.bank.service.BankService;
import com.firouz.bank.model.Customer;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        CustomerManager manager = new CustomerManager();
        manager.loadFromFile();

        BankService service = new BankService(manager);

        while (true) {
            try {
                System.out.println("""
                        1. Add Customer
                        2. Deposit
                        3. Withdraw
                        4. Show Balance
                        5. Exit
                        """);

                int choice = Integer.parseInt(input.readLine());

                if (choice == 1) {
                    System.out.print("ID: ");
                    int id = Integer.parseInt(input.readLine());
                    System.out.print("Name: ");
                    String name = input.readLine();
                    System.out.print("Balance: ");
                    double balance = Double.parseDouble(input.readLine());

                    manager.addCustomer(Customer.create(id, name, balance));
                    System.out.println("Customer added!");
                }

                else if (choice == 2) {
                    System.out.print("ID: ");
                    int id = Integer.parseInt(input.readLine());
                    System.out.print("Amount: ");
                    double amount = Double.parseDouble(input.readLine());
                    service.deposit(id, amount);
                }

                else if (choice == 3) {
                    System.out.print("ID: ");
                    int id = Integer.parseInt(input.readLine());
                    System.out.print("Amount: ");
                    double amount = Double.parseDouble(input.readLine());
                    service.withdraw(id, amount);
                }

                else if (choice == 4) {
                    System.out.print("ID: ");
                    int id = Integer.parseInt(input.readLine());
                    service.showBalance(id);
                }

                else if (choice == 5) {
                    break;
                }

            } catch (Exception e) {
                System.out.println("Invalid input, try again!");
            }
        }
    }
}
