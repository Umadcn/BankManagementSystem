package org.example.bms;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        CustomerService service = (CustomerService) context.getBean("customerService");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.Deposit 3.Withdraw 4.Transfer 5.ShowAll 6.Search 7.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Customer c = new Customer();
                    System.out.print("ID: "); c.setCustomerId(sc.nextInt());
                    System.out.print("Name: "); c.setCustomerName(sc.next());
                    System.out.print("Acc No: "); c.setAccountNumber(sc.next());
                    System.out.print("Balance: "); c.setBalance(sc.nextDouble());
                    service.addCustomer(c);
                    break;

                case 2:
                    System.out.print("Acc No and amount: ");
                    service.deposit(sc.next(), sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Acc No and amount: ");
                    service.withdraw(sc.next(), sc.nextDouble());
                    break;

                case 4:
                    try {
                        System.out.print("From Acc: ");
                        String from = sc.next();
                        System.out.print("To Acc: ");
                        String to = sc.next();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();
                        service.transfer(from, to, amt);
                    } catch (Exception e) {
                        System.out.println("Transaction failed: " + e.getMessage());
                    }
                    break;

                case 5:
                    service.getAllCustomers().forEach(System.out::println);
                    break;

                case 6:
                    System.out.print("Acc No: ");
                    System.out.println(service.getCustomer(sc.next()));
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}