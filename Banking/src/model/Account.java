package model;
import java.math.BigDecimal;
import exception.InvalidAmountException;
import exception.InsufficientFundsException;
import exception.FrozenAccountException;
import exception.InvalidAccountException;

public abstract class Account {
	private final String accountNumber;
	private BigDecimal balance;
	private final InterestStrategy interestStrategy;
	private boolean frozen;
	
	protected Account(String accountNumber, InterestStrategy interestStrategy) {
		validateAccountNumber(accountNumber);
		
		this.accountNumber = accountNumber;
		this.balance = BigDecimal.ZERO;
		this.interestStrategy = interestStrategy;
		this.frozen = false;
	}

	
// Getters
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public BigDecimal getBalance() {
		return balance;
	}
	
	public boolean isFrozen() {
		return frozen;
	}
	
	

// Helper functions	
	private void validateAccountNumber(String accountNumber) {
		if(accountNumber == null || accountNumber.isBlank()) {
			throw new InvalidAccountException("Account number cannot be empty.");
		}
	}
	
	private BigDecimal calculateInterest() {
		return interestStrategy.calculateInterest(balance);
	}
	
	protected void validateAmount(BigDecimal amount) {
		if(amount == null || amount.signum() <= 0) {
			throw new InvalidAmountException("Amount must be greater than zero.");
		}
	}
	
	protected void validateAccountStatus() {
		if(frozen) {
			throw new FrozenAccountException("Account is frozen. The operation cannot be processed.");
		}
	}
	

// Main methods
	public void deposit(BigDecimal amount) {
		validateAccountStatus();
		validateAmount(amount);
		
		balance = balance.add(amount);
	}
	
	public void withdraw(BigDecimal amount) {
		validateAccountStatus();
		validateAmount(amount);
		
		if(balance.compareTo(amount) < 0) {
			throw new InsufficientFundsException("Insufficient funds.");
		}
		
		balance = balance.subtract(amount);
	}
	
	public void freezeAccount() {
		validateAccountStatus();
		
		frozen = true;
	}
}
