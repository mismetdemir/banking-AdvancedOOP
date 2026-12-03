package model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import exception.InvalidAmountException;

public class AccountTest {
	
// Deposit tests
	@Test
	void shouldDepositIntoCheckingAccount() {
		Account account = new CheckingAccount("CA001");
		BigDecimal amount = new BigDecimal("100");
		
		account.deposit(amount);
		
		assertEquals(new BigDecimal("100"), account.getBalance());
	}
	
	@Test
	void shouldDepositIntoSavingsAccount() {
		Account account = new SavingsAccount("SA001");
		BigDecimal amount = new BigDecimal("100");
		
		account.deposit(amount);
		
		assertEquals(new BigDecimal(100), account.getBalance());
	}
	
	@Test
	void shouldAccumulateMultipleValidDeposits() {
		Account account = new SavingsAccount("SA001");
		BigDecimal amount1 = new BigDecimal("200.20");
		BigDecimal amount2 = new BigDecimal("100.10");
		
		account.deposit(amount1);
		account.deposit(amount2);
		
		assertEquals(new BigDecimal("300.30"), account.getBalance());
	}
	
	
	@Test
	void shouldPreventDepositingWhenAmountIsNull() {
		Account account = new CheckingAccount("CA001");
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(null);
		});
	}
	
	@Test
	void shouldPreventDepositingWhenAmountIsZero() {
		Account account = new CheckingAccount("CA001");
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(BigDecimal.ZERO);
		});
	}
	
	@Test
	void shouldPreventDepositingWhenAmountIsNegative() {
		Account account = new SavingsAccount("SA001");
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(new BigDecimal("-100"));
		});
	}

	@Test
	void shouldNotChangeBalanceWhenDepositIsInvalid() {
		Account account = new SavingsAccount("SA001");
		account.deposit(new BigDecimal("100"));
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(new BigDecimal("-100"));
		});
		
		assertEquals(new BigDecimal("100"), account.getBalance());
	}
}
