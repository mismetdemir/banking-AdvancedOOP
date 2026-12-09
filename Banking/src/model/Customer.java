package model;
import exception.InvalidCustomerException;
import exception.InvalidAccountException;
import java.util.List;
import java.util.ArrayList;

public class Customer {
	private static int nextID = 1000000;
	
	private final int customerID;
	private final String firstName;
	private final String lastName;
	private final List<Account> accounts; 
	
	public Customer(String firstName, String lastName) {
		validateCustomerName(firstName, lastName);
		
		this.customerID = nextID++;
		this.firstName = firstName;
		this.lastName = lastName;
		this.accounts = new ArrayList<>();
	}

	
// Getters
	public int getCustomerID() {
		return customerID;
	}
	
	public String getName() {
		return firstName + " " + lastName;
	}
	
	public List<Account> getAccounts(){
		return List.copyOf(accounts);
	}
	
	
// Helper functions
	private void validateCustomerName(String firstName, String lastName) {
		if(firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
			throw new InvalidCustomerException("Customer name and surname cannot be empty.");
		}
	}
	
	private void validateAccount(Account account) {
		if(account == null) {
			throw new InvalidAccountException("Account cannot be null.");
		}
	}
	
	private void validateDuplicateAccount(Account account) {
		for(Account existingAccount : accounts) {
			if(existingAccount.getAccountNumber().equals(account.getAccountNumber())) {
				throw new InvalidAccountException("Account already exists.");
			}
		}
	}
	
	
// Main methods
	public void addAccount(Account account) {
		validateAccount(account);
		validateDuplicateAccount(account);
		
		accounts.add(account);
	}
}
