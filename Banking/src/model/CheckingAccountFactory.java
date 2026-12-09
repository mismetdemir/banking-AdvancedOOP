package model;

public class CheckingAccountFactory implements AccountFactory {
	@Override
	public Account createAccount(String accountNumber) {
		return new CheckingAccount(accountNumber);
	}
	
	@Override
	public String getPrefix() {
		return "CA";
	}
}
