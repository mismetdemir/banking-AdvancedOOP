package model;
import java.math.BigDecimal;

public abstract class Account {
	private final String accountNumber;
	private BigDecimal balance;
	
	protected Account(String accountNumber) {
		this.accountNumber = accountNumber;
		this.balance = BigDecimal.ZERO;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public BigDecimal getBalance() {
		return balance;
	}
}
