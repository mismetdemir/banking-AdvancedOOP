package model;

public class CheckingAccount extends Account {

	public CheckingAccount(String accountNumber) {
		super(accountNumber, new CheckingInterestStrategy());
	}
}
