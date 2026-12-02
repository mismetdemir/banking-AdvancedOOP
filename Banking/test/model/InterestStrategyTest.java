package model;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InterestStrategyTest {

// Checking account tests
	@Test
	void checkingAccountShouldReturnZeroInterest() {
		InterestStrategy strategy = new CheckingInterestStrategy();
		BigDecimal balance = new BigDecimal("1000");
		
		BigDecimal interest = strategy.calculateInterest(balance);
		
		assertEquals(BigDecimal.ZERO, interest);
	}
	
	@Test
	void checkingAccountShouldReturnZeroInterestForZeroBalance() {
	    InterestStrategy strategy = new CheckingInterestStrategy();
	    BigDecimal balance = BigDecimal.ZERO;

	    BigDecimal interest = strategy.calculateInterest(balance);

	    assertEquals(BigDecimal.ZERO, interest);
	}
	
	@Test
	void checkingAccountShouldReturnZeroInterestForLargeBalance() {
	    InterestStrategy strategy = new CheckingInterestStrategy();
	    BigDecimal balance = new BigDecimal("1000000000");

	    BigDecimal interest = strategy.calculateInterest(balance);

	    assertEquals(BigDecimal.ZERO, interest);
	}
	
// Savings account tests
	@Test
	void savingsAccountShouldReturnOnePercentInterest() {
		InterestStrategy strategy = new SavingsInterestStrategy();
		BigDecimal balance = new BigDecimal("1000");
		
		BigDecimal interest = strategy.calculateInterest(balance);
		
		assertEquals(new BigDecimal("10.00"), interest);
	}

	@Test 
	void savingsAccountShouldReturnZeroInterestForZeroBalance() {
		InterestStrategy strategy = new SavingsInterestStrategy();
		BigDecimal balance = BigDecimal.ZERO;
		
		BigDecimal interest = strategy.calculateInterest(balance);
		
		assertEquals(new BigDecimal("0.00"), interest);
	}
	
	@Test
	void savingsAccountShouldRoundInterestToTwoDecimalDigits() {
		InterestStrategy strategy = new SavingsInterestStrategy();
		BigDecimal balance = new BigDecimal("100.50");
		
		BigDecimal interest = strategy.calculateInterest(balance);
		
		assertEquals(new BigDecimal("1.01"), interest);
	}
	
	@Test
	void savingsAccountShouldRoundVerySmallInterestToZero() {
	    InterestStrategy strategy = new SavingsInterestStrategy();
	    BigDecimal balance = new BigDecimal("0.25");

	    BigDecimal interest = strategy.calculateInterest(balance);

	    assertEquals(new BigDecimal("0.00"), interest);
	}
	
	@Test
	void savingsAccountShouldRoundUpWhenInterestIsHalfCent() {
	    InterestStrategy strategy = new SavingsInterestStrategy();
	    BigDecimal balance = new BigDecimal("0.50");
	    
	    BigDecimal interest = strategy.calculateInterest(balance);

	    assertEquals(new BigDecimal("0.01"), interest);
	}
	
	@Test
	void savingsAccountShouldRoundDownWhenInterestIsSmallerThanHalfCent() {
	    InterestStrategy strategy = new SavingsInterestStrategy();
	    BigDecimal balance = new BigDecimal("100.49");

	    BigDecimal interest = strategy.calculateInterest(balance);

	    assertEquals(new BigDecimal("1.00"), interest);	
	}
	
	@Test
	void savingsAccountShouldCalculateInterestForLargeBalance() {
	    InterestStrategy strategy = new SavingsInterestStrategy();
	    BigDecimal balance = new BigDecimal("1000000000");
	    
	    BigDecimal interest = strategy.calculateInterest(balance);

	    assertEquals(new BigDecimal("10000000.00"), interest);
	}
}
