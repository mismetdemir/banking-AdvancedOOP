package model;
import exception.InvalidAccountException;
import exception.InvalidCustomerException;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.time.LocalDate;


public class Bank {
    private final Map<Integer, Customer> customers;
    private final Map<String, Account> accounts;
    private final Map<AccountType, Integer> accountCounters;
    
    public Bank() {
    	this.customers = new HashMap<>();
    	this.accounts = new HashMap<>();
    	this.accountCounters = new HashMap<>();
    }
    
    
// Getters
    public Customer getCustomer(int customerID) {
        validateCustomerExists(customerID);

        return customers.get(customerID);
    }

    public Account getAccount(String accountNumber) {
        validateAccountExists(accountNumber);

        return accounts.get(accountNumber);
    }

// Helper functions
    private void validateCustomerExists(int customerID) {
        if(!customers.containsKey(customerID)) {
            throw new InvalidCustomerException("Customer does not exist.");
        }
    }

    private void validateAccountExists(String accountNumber) {
        if(!accounts.containsKey(accountNumber)) {
            throw new InvalidAccountException("Account does not exist.");
        }
    }

    private void validateAccountType(AccountType accountType) {
        if(accountType == null) {
            throw new InvalidAccountException("Account type cannot be null.");
        }
    }

    private String generateAccountNumber(AccountType accountType) {
        int nextNumber = accountCounters.getOrDefault(accountType, 1);

        String number = Integer.toString(nextNumber);

        while(number.length() < 7) {
            number = "0" + number;
        }

        return accountType.getFactory().getPrefix() + number;
    }

    private void incrementAccountCounter(AccountType accountType) {
        int nextNumber = accountCounters.getOrDefault(accountType, 1);

        accountCounters.put(accountType, nextNumber + 1);
    }

    private Account createAccount(AccountType accountType) {
        String accountNumber = generateAccountNumber(accountType);

        return accountType.getFactory().createAccount(accountNumber);
    }

// Main methods
    public Customer registerCustomer(String firstName, String lastName) {
        Customer customer = new Customer(firstName, lastName);

        customers.put(customer.getCustomerID(), customer);

        return customer;
    }

    public Account openAccount(int customerID, AccountType accountType) {
        Customer customer = getCustomer(customerID);

        validateAccountType(accountType);

        Account account = createAccount(accountType);

        customer.addAccount(account);
        accounts.put(account.getAccountNumber(), account);

        incrementAccountCounter(accountType);

        return account;
    }
    
    public void transfer(String sourceAccountNumber, String targetAccountNumber, BigDecimal amount, LocalDate date) {
    	Account source = getAccount(sourceAccountNumber);
    	Account target = getAccount(targetAccountNumber);

    	source.transferTo(target, amount, date);
    }
}
