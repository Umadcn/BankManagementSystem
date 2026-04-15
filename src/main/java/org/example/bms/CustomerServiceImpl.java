package org.example.bms;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

public class CustomerServiceImpl implements CustomerService {

    private CustomerDAO dao;

    public void setDao(CustomerDAO dao) {
        this.dao = dao;
    }

    @Transactional
    public void transfer(String fromAcc, String toAcc, double amount) {

        boolean withdrawn = dao.withdraw(fromAcc, amount);

        if (!withdrawn) {
            System.out.println("Withdraw failed");
            throw new RuntimeException("Transaction failed");
        }

        boolean deposited = dao.deposit(toAcc, amount);

        if (!deposited) {
            System.out.println("Deposit failed");
            throw new RuntimeException("Transaction failed");
        }
        System.out.println("Transfer successful");
    }

    public void addCustomer(Customer c) { dao.addCustomer(c); }
    public void deposit(String accNo, double amount) { dao.deposit(accNo, amount); }
    public void withdraw(String accNo, double amount) { dao.withdraw(accNo, amount); }
    public List<Map<String, Object>> getAllCustomers() { return dao.getAllCustomers(); }
    public Map<String, Object> getCustomer(String accNo) { return dao.getCustomer(accNo); }
}
