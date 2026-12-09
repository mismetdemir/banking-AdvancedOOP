package model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import exception.InvalidAmountException;
import exception.InsufficientFundsException;
import exception.FrozenAccountException;
import exception.InvalidAccountException;;

public class AccountTest {
	
// Account creation tests =======================================================
	@Test
	void shouldRejectNullAccountNumber() {
	    assertThrows(InvalidAccountException.class, () -> {
	        new CheckingAccount(null);
	    });
	}

	@Test
	void shouldRejectEmptyAccountNumber() {
	    assertThrows(InvalidAccountException.class, () -> {
	        new CheckingAccount("");
	    });
	}

	@Test
	void shouldRejectBlankAccountNumber() {
	    assertThrows(InvalidAccountException.class, () -> {
	        new SavingsAccount(" ");
	    });
	}
	
// Deposit tests ================================================================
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
	
	
	
// Withdraw tests ================================================================
	@Test
	void shouldWithdrawFromCheckingAccount() {
	    Account account = new CheckingAccount("CA001");
	    BigDecimal amount = new BigDecimal("100");

	    account.deposit(new BigDecimal("500"));
	    account.withdraw(amount);

	    assertEquals(new BigDecimal("400"), account.getBalance());
	}

	@Test
	void shouldWithdrawFromSavingsAccount() {
	    Account account = new SavingsAccount("SA001");
	    BigDecimal amount = new BigDecimal("100");

	    account.deposit(new BigDecimal("500"));
	    account.withdraw(amount);

	    assertEquals(new BigDecimal("400"), account.getBalance());
	}

	@Test
	void shouldAccumulateMultipleValidWithdrawals() {
	    Account account = new CheckingAccount("CA001");
	    BigDecimal amount1 = new BigDecimal("200.20");
	    BigDecimal amount2 = new BigDecimal("100.10");

	    account.deposit(new BigDecimal("500.00"));
	    account.withdraw(amount1);
	    account.withdraw(amount2);

	    assertEquals(new BigDecimal("199.70"), account.getBalance());
	}

	@Test
	void shouldWithdrawEntireCheckingAccountBalance() {
	    Account account = new CheckingAccount("CA001");
	    BigDecimal amount = new BigDecimal("500");

	    account.deposit(amount);
	    account.withdraw(amount);

	    assertEquals(BigDecimal.ZERO, account.getBalance());
	}

	@Test
	void shouldWithdrawUntilSavingsAccountMinimumBalance() {
	    Account account = new SavingsAccount("SA001");
	    BigDecimal amount = new BigDecimal("400");

	    account.deposit(new BigDecimal("500"));
	    account.withdraw(amount);

	    assertEquals(new BigDecimal("100"), account.getBalance());
	}

	@Test
	void shouldPreventWithdrawingWhenAmountIsNull() {
	    Account account = new CheckingAccount("CA001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(null);
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenAmountIsZero() {
	    Account account = new CheckingAccount("CA001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(BigDecimal.ZERO);
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenAmountIsNegative() {
	    Account account = new SavingsAccount("SA001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(new BigDecimal("-100"));
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenBalanceIsInsufficient() {
	    Account account = new CheckingAccount("CA001");

	    account.deposit(new BigDecimal("100"));

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("101"));
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenBalanceIsZero() {
	    Account account = new CheckingAccount("CA001");

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("100"));
	    });
	}

	@Test
	void shouldPreventWithdrawingBelowSavingsAccountMinimumBalance() {
	    Account account = new SavingsAccount("SA001");

	    account.deposit(new BigDecimal("500"));

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("401"));
	    });
	}

	@Test
	void shouldNotChangeBalanceWhenWithdrawalIsInvalid() {
	    Account account = new CheckingAccount("CA001");

	    account.deposit(new BigDecimal("100"));

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(new BigDecimal("-100"));
	    });

	    assertEquals(new BigDecimal("100"), account.getBalance());
	}

	@Test
	void shouldNotChangeBalanceWhenFundsAreInsufficient() {
	    Account account = new CheckingAccount("CA001");

	    account.deposit(new BigDecimal("100"));

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("200"));
	    });

	    assertEquals(new BigDecimal("100"), account.getBalance());
	}

	@Test
	void shouldNotChangeBalanceWhenMinimumBalanceIsViolated() {
	    Account account = new SavingsAccount("SA001");

	    account.deposit(new BigDecimal("500"));

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("450"));
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}
	
	
	
// Account freezing tests ============================================================
	@Test
	void shouldCreateActiveAccountByDefault() {
	    Account account = new CheckingAccount("A001");

	    assertFalse(account.isFrozen());
	}

	@Test
	void shouldFreezeCheckingAccount() {
	    Account account = new CheckingAccount("A001");

	    account.freezeAccount();

	    assertTrue(account.isFrozen());
	}

	@Test
	void shouldFreezeSavingsAccount() {
	    Account account = new SavingsAccount("A002");

	    account.freezeAccount();

	    assertTrue(account.isFrozen());
	}

	@Test
	void shouldPreserveBalanceAfterFreezing() {
	    Account account = new CheckingAccount("A001");
	    account.deposit(new BigDecimal("500"));

	    account.freezeAccount();

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}
	
	@Test
	void shouldRejectFreezingAlreadyFrozenAccount() {
	    Account account = new CheckingAccount("A001");
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.freezeAccount();
	    });
	}

	@Test
	void shouldRejectDepositIntoFrozenAccount() {
	    Account account = new CheckingAccount("A001");
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.deposit(new BigDecimal("500"));
	    });
	}

	@Test
	void shouldRejectWithdrawalFromFrozenCheckingAccount() {
	    Account account = new CheckingAccount("A001");
	    account.deposit(new BigDecimal("500"));
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("200"));
	    });
	}

	@Test
	void shouldRejectWithdrawalFromFrozenSavingsAccount() {
	    Account account = new SavingsAccount("A002");
	    account.deposit(new BigDecimal("500"));
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("200"));
	    });
	}

	@Test
	void shouldNotChangeBalanceAfterFrozenAccountDeposit() {
	    Account account = new CheckingAccount("A001");
	    account.deposit(new BigDecimal("500"));
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.deposit(new BigDecimal("200"));
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}

	@Test
	void shouldNotChangeBalanceAfterFrozenAccountWithdrawal() {
	    Account account = new CheckingAccount("A001");
	    account.deposit(new BigDecimal("500"));
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("200"));
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}

	@Test
	void shouldCheckFrozenStatusBeforeSavingsMinimumBalance() {
	    Account account = new SavingsAccount("A002");
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("500"));
	    });
	}
}
