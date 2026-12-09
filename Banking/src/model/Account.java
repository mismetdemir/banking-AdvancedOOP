package model;
import java.math.BigDecimal;
import exception.InvalidAmountException;
import exception.InsufficientFundsException;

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
	
	protected void validateAmount(BigDecimal amount) {
		if(amount == null || amount.signum() <= 0) {
			throw new InvalidAmountException("Amount must be greater than zero.");
		}
	}
	
	public void deposit(BigDecimal amount) {
		validateAmount(amount);
		balance = balance.add(amount);
	}
	
	public void withdraw(BigDecimal amount) {
		validateAmount(amount);
		
		if(balance.compareTo(amount) < 0) {
			throw new InsufficientFundsException("Insufficient funds.");
		}
		
		balance = balance.subtract(amount);
	}
}
