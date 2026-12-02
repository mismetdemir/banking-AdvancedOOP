package model;

public class SavingsAccount extends Account {
	
	public SavingsAccount(String accountNumber) {
		super(accountNumber, new SavingsInterestStrategy());
	}
}
