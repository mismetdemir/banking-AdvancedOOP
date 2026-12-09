package model;

public enum AccountType {
	CHECKING(new CheckingAccountFactory()),
	SAVINGS(new SavingsAccountFactory());
	
	private final AccountFactory factory;
	
	AccountType(AccountFactory factory) {
		this.factory = factory;
	}
	
	public AccountFactory getAccountFactory() {
		return factory;
	}
}
