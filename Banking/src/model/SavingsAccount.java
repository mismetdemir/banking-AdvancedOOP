package model;
import java.math.BigDecimal;
import exception.InsufficientFundsException;
import java.time.LocalDate;

public class SavingsAccount extends Account {
	private static final BigDecimal MINIMUM_BALANCE = new BigDecimal("100");
	
	public SavingsAccount(String accountNumber) {
		super(accountNumber, new SavingsInterestStrategy());
	}
	
	@Override
	public void withdraw(BigDecimal amount, LocalDate date) {
		validateAccountStatus();
		validateAmount(amount);
		
		BigDecimal remainingBalance = getBalance().subtract(amount);
		
		if(remainingBalance.compareTo(MINIMUM_BALANCE) < 0) {
			throw new InsufficientFundsException("Savings accounts must maintain a minimum balance of 100");
		}
		
		super.withdraw(amount, date);
	}
}
