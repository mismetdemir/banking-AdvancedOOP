package model;
import java.math.BigDecimal;
import exception.InvalidAmountException;
import exception.InsufficientFundsException;
import exception.FrozenAccountException;
import exception.InvalidAccountException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.time.YearMonth;
import exception.InvalidTransactionException;


public abstract class Account {
	private final String accountNumber;
	private BigDecimal balance;
	private final InterestStrategy interestStrategy;
	private boolean frozen;
	private final List<Transaction> transactions;
	private YearMonth lastInterestMonth;
	
	protected Account(String accountNumber, InterestStrategy interestStrategy) {
		validateAccountNumber(accountNumber);
		
		this.accountNumber = accountNumber;
		this.balance = BigDecimal.ZERO;
		this.interestStrategy = interestStrategy;
		this.frozen = false;
		this.transactions = new ArrayList<>();
		this.lastInterestMonth = null;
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
	
	public List<Transaction> getTransactionHistory(){
		return List.copyOf(transactions);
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
	
	private void validateInterestDate(LocalDate date) {
	    if(date == null) {
	        throw new InvalidTransactionException("Interest date cannot be null.");
	    }

	    YearMonth interestMonth = YearMonth.from(date);

	    if(lastInterestMonth != null && !interestMonth.isAfter(lastInterestMonth)) {
	        throw new InvalidTransactionException("Interest cannot be applied to this month.");
	    }
	}
	
	protected void validateWithdrawal(BigDecimal amount) {
		validateAccountStatus();
		validateAmount(amount);
		
		if(balance.compareTo(amount) < 0) {
			throw new InsufficientFundsException("Insufficient funds.");
		}
	}
	
	protected void validateTransferTarget(Account target) {
		if(target == null || target == this) {
	        throw new InvalidTransactionException("Transfer requires a different target account.");
	    }
	}

// Main methods
	public void deposit(BigDecimal amount, LocalDate date) {
		validateAccountStatus();
		validateAmount(amount);
		
		Transaction transaction = new Transaction(TransactionType.DEPOSIT, amount, date);
		
		balance = balance.add(amount);
		transactions.add(transaction);
	}
	
	public void withdraw(BigDecimal amount, LocalDate date) {
		validateWithdrawal(amount);
	
		Transaction transaction = new Transaction(TransactionType.WITHDRAWAL, amount, date);
		
		balance = balance.subtract(amount);
		transactions.add(transaction);
	}
	
	public void freezeAccount() {
		validateAccountStatus();
		
		frozen = true;
	}
	
	public void applyMonthlyInterest(LocalDate date) {
	    validateAccountStatus();
	    validateInterestDate(date);

	    BigDecimal interest = calculateInterest();

	    if(interest.signum() == 0) {
	        return;
	    }

	    Transaction transaction = new Transaction(TransactionType.INTEREST, interest, date);

	    balance = balance.add(interest);
	    transactions.add(transaction);

	    lastInterestMonth = YearMonth.from(date);
	}
	
	public void transferTo(Account target, BigDecimal amount, LocalDate date) {
		validateTransferTarget(target);
	    validateWithdrawal(amount);
	    target.validateAccountStatus();

	    Transaction outgoing = new Transaction(TransactionType.TRANSFER_OUT, amount, date);
	    Transaction incoming = new Transaction(TransactionType.TRANSFER_IN, amount, date);

	    BigDecimal sourceBalance = balance.subtract(amount);
	    BigDecimal targetBalance = target.balance.add(amount);

	    balance = sourceBalance;
	    target.balance = targetBalance;

	    transactions.add(outgoing);
	    target.transactions.add(incoming);
	}
}
