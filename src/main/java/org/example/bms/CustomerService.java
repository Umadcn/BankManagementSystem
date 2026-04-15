package org.example.bms;

import java.util.List;
import java.util.Map;

public interface CustomerService {
    void addCustomer(Customer c);
    void deposit(String accNo, double amount);
    void withdraw(String accNo, double amount);
    void transfer(String fromAcc, String toAcc, double amount);
    List<Map<String, Object>> getAllCustomers();
    Map<String, Object> getCustomer(String accNo);
}
