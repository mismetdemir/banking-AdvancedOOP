package model;
import java.math.BigDecimal;

public abstract class Account {
	private final String accountNumber;
	private BigDecimal balance;
	private final InterestStrategy interestStrategy;
	
	protected Account(String accountNumber, InterestStrategy interestStrategy) {
		this.accountNumber = accountNumber;
		this.balance = BigDecimal.ZERO;
		this.interestStrategy = interestStrategy;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public BigDecimal getBalance() {
		return balance;
	}
	
	private BigDecimal calculateInterest() {
		return interestStrategy.calculateInterest(balance);
	}
}
