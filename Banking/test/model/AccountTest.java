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
import exception.InvalidAccountException;
import java.time.LocalDate;
import exception.InvalidTransactionException;

public class AccountTest {
	private static final LocalDate TEST_DATE = LocalDate.of(2026, 1, 1);
	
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
	
	@Test
	void shouldCreateAccountWithoutTransactions() {
	    Account account = new CheckingAccount("CA0000001");

	    assertTrue(account.getTransactionHistory().isEmpty());
	}

	
// Deposit tests ================================================================
	@Test
	void shouldDepositIntoCheckingAccount() {
		Account account = new CheckingAccount("CA0000001");
		BigDecimal amount = new BigDecimal("100");
		
		account.deposit(amount, TEST_DATE);
		
		assertEquals(new BigDecimal("100"), account.getBalance());
	}
	
	@Test
	void shouldDepositIntoSavingsAccount() {
		Account account = new SavingsAccount("SA0000001");
		BigDecimal amount = new BigDecimal("100");
		
		account.deposit(amount, TEST_DATE);
		
		assertEquals(new BigDecimal(100), account.getBalance());
	}
	
	@Test
	void shouldAccumulateMultipleValidDeposits() {
		Account account = new SavingsAccount("SA0000001");
		BigDecimal amount1 = new BigDecimal("200.20");
		BigDecimal amount2 = new BigDecimal("100.10");
		
		account.deposit(amount1, TEST_DATE);
		account.deposit(amount2, TEST_DATE);
		
		assertEquals(new BigDecimal("300.30"), account.getBalance());
	}
	
	
	@Test
	void shouldPreventDepositingWhenAmountIsNull() {
		Account account = new CheckingAccount("CA0000001");
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(null, TEST_DATE);
		});
	}
	
	@Test
	void shouldPreventDepositingWhenAmountIsZero() {
		Account account = new CheckingAccount("CA0000001");
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(BigDecimal.ZERO, TEST_DATE);
		});
	}
	
	@Test
	void shouldPreventDepositingWhenAmountIsNegative() {
		Account account = new SavingsAccount("SA0000001");
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(new BigDecimal("-100"), TEST_DATE);
		});
	}

	@Test
	void shouldNotChangeBalanceWhenDepositIsInvalid() {
		Account account = new SavingsAccount("SA0000001");
		account.deposit(new BigDecimal("100"), TEST_DATE);
		
		assertThrows(InvalidAmountException.class, () -> {
			account.deposit(new BigDecimal("-100"), TEST_DATE);
		});
		
		assertEquals(new BigDecimal("100"), account.getBalance());
	}
	
	@Test
	void shouldRecordDepositTransaction() {
	    Account account = new CheckingAccount("CA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);

	    assertEquals(1, account.getTransactionHistory().size());

	    Transaction transaction = account.getTransactionHistory().get(0);

	    assertEquals(TransactionType.DEPOSIT, transaction.getType());
	    assertEquals(new BigDecimal("500"), transaction.getAmount());
	    assertEquals(TEST_DATE, transaction.getDate());
	}
	
	@Test
	void shouldNotRecordInvalidDeposit() {
	    Account account = new CheckingAccount("CA0000001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.deposit(new BigDecimal("-100"), TEST_DATE);
	    });

	    assertTrue(account.getTransactionHistory().isEmpty());
	}
	
	@Test
	void shouldRejectDepositWithNullDate() {
	    Account account = new CheckingAccount("CA0000001");

	    assertThrows(InvalidTransactionException.class, () -> {
	        account.deposit(new BigDecimal("500"), null);
	    });

	    assertEquals(BigDecimal.ZERO, account.getBalance());
	    assertTrue(account.getTransactionHistory().isEmpty());
	}
	
	
// Withdraw tests ================================================================
	@Test
	void shouldWithdrawFromCheckingAccount() {
	    Account account = new CheckingAccount("CA0000001");
	    BigDecimal amount = new BigDecimal("100");

	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.withdraw(amount, TEST_DATE);

	    assertEquals(new BigDecimal("400"), account.getBalance());
	}

	@Test
	void shouldWithdrawFromSavingsAccount() {
	    Account account = new SavingsAccount("SA0000001");
	    BigDecimal amount = new BigDecimal("100");

	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.withdraw(amount, TEST_DATE);

	    assertEquals(new BigDecimal("400"), account.getBalance());
	}

	@Test
	void shouldAccumulateMultipleValidWithdrawals() {
	    Account account = new CheckingAccount("CA0000001");
	    BigDecimal amount1 = new BigDecimal("200.20");
	    BigDecimal amount2 = new BigDecimal("100.10");

	    account.deposit(new BigDecimal("500.00"), TEST_DATE);
	    account.withdraw(amount1, TEST_DATE);
	    account.withdraw(amount2, TEST_DATE);

	    assertEquals(new BigDecimal("199.70"), account.getBalance());
	}

	@Test
	void shouldWithdrawEntireCheckingAccountBalance() {
	    Account account = new CheckingAccount("CA0000001");
	    BigDecimal amount = new BigDecimal("500");

	    account.deposit(amount, TEST_DATE);
	    account.withdraw(amount, TEST_DATE);

	    assertEquals(BigDecimal.ZERO, account.getBalance());
	}

	@Test
	void shouldWithdrawUntilSavingsAccountMinimumBalance() {
	    Account account = new SavingsAccount("SA0000001");
	    BigDecimal amount = new BigDecimal("400");

	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.withdraw(amount, TEST_DATE);

	    assertEquals(new BigDecimal("100"), account.getBalance());
	}

	@Test
	void shouldPreventWithdrawingWhenAmountIsNull() {
	    Account account = new CheckingAccount("CA0000001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(null, TEST_DATE);
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenAmountIsZero() {
	    Account account = new CheckingAccount("CA0000001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(BigDecimal.ZERO, TEST_DATE);
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenAmountIsNegative() {
	    Account account = new SavingsAccount("SA0000001");

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(new BigDecimal("-100"), TEST_DATE);
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenBalanceIsInsufficient() {
	    Account account = new CheckingAccount("CA0000001");

	    account.deposit(new BigDecimal("100"), TEST_DATE);

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("101"), TEST_DATE);
	    });
	}

	@Test
	void shouldPreventWithdrawingWhenBalanceIsZero() {
	    Account account = new CheckingAccount("CA0000001");

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("100"), TEST_DATE);
	    });
	}

	@Test
	void shouldPreventWithdrawingBelowSavingsAccountMinimumBalance() {
	    Account account = new SavingsAccount("SA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("401"), TEST_DATE);
	    });
	}

	@Test
	void shouldNotChangeBalanceWhenWithdrawalIsInvalid() {
	    Account account = new CheckingAccount("CA0000001");

	    account.deposit(new BigDecimal("100"), TEST_DATE);

	    assertThrows(InvalidAmountException.class, () -> {
	        account.withdraw(new BigDecimal("-100"), TEST_DATE);
	    });

	    assertEquals(new BigDecimal("100"), account.getBalance());
	}

	@Test
	void shouldNotChangeBalanceWhenFundsAreInsufficient() {
	    Account account = new CheckingAccount("CA0000001");

	    account.deposit(new BigDecimal("100"), TEST_DATE);

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("200"), TEST_DATE);
	    });

	    assertEquals(new BigDecimal("100"), account.getBalance());
	}

	@Test
	void shouldNotChangeBalanceWhenMinimumBalanceIsViolated() {
	    Account account = new SavingsAccount("SA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("450"), TEST_DATE);
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}
	
	@Test
	void shouldRecordWithdrawalTransaction() {
	    Account account = new SavingsAccount("SA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.withdraw(new BigDecimal("200"), TEST_DATE);

	    assertEquals(2, account.getTransactionHistory().size());

	    Transaction transaction = account.getTransactionHistory().get(1);

	    assertEquals(TransactionType.WITHDRAWAL, transaction.getType());
	    assertEquals(new BigDecimal("200"), transaction.getAmount());
	    assertEquals(TEST_DATE, transaction.getDate());
	}
	
	@Test
	void shouldNotRecordFailedWithdrawal() {
	    Account account = new SavingsAccount("SA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);

	    assertThrows(InsufficientFundsException.class, () -> {
	        account.withdraw(new BigDecimal("450"), TEST_DATE);
	    });

	    assertEquals(1, account.getTransactionHistory().size());
	}
	
	@Test
	void shouldRejectWithdrawalWithNullDate() {
	    Account account = new CheckingAccount("CA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);

	    assertThrows(InvalidTransactionException.class, () -> {
	        account.withdraw(new BigDecimal("200"), null);
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	    assertEquals(1, account.getTransactionHistory().size());
	}
	
// Account freezing tests ============================================================
	@Test
	void shouldCreateActiveAccountByDefault() {
	    Account account = new CheckingAccount("CA0000001");

	    assertFalse(account.isFrozen());
	}

	@Test
	void shouldFreezeCheckingAccount() {
	    Account account = new CheckingAccount("CA0000001");

	    account.freezeAccount();

	    assertTrue(account.isFrozen());
	}

	@Test
	void shouldFreezeSavingsAccount() {
	    Account account = new SavingsAccount("SA0000002");

	    account.freezeAccount();

	    assertTrue(account.isFrozen());
	}

	@Test
	void shouldPreserveBalanceAfterFreezing() {
	    Account account = new CheckingAccount("CA0000001");
	    account.deposit(new BigDecimal("500"), TEST_DATE);

	    account.freezeAccount();

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}
	
	@Test
	void shouldRejectFreezingAlreadyFrozenAccount() {
	    Account account = new CheckingAccount("CA0000001");
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.freezeAccount();
	    });
	}

	@Test
	void shouldRejectDepositIntoFrozenAccount() {
	    Account account = new CheckingAccount("CA0000001");
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.deposit(new BigDecimal("500"), TEST_DATE);
	    });
	}

	@Test
	void shouldRejectWithdrawalFromFrozenCheckingAccount() {
	    Account account = new CheckingAccount("CA0000001");
	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("200"), TEST_DATE);
	    });
	}

	@Test
	void shouldRejectWithdrawalFromFrozenSavingsAccount() {
	    Account account = new SavingsAccount("SA0000002");
	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("200"), TEST_DATE);
	    });
	}

	@Test
	void shouldNotChangeBalanceAfterFrozenAccountDeposit() {
	    Account account = new CheckingAccount("CA0000001");
	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.deposit(new BigDecimal("200"), TEST_DATE);
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}

	@Test
	void shouldNotChangeBalanceAfterFrozenAccountWithdrawal() {
	    Account account = new CheckingAccount("CA0000001");
	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("200"), TEST_DATE);
	    });

	    assertEquals(new BigDecimal("500"), account.getBalance());
	}

	@Test
	void shouldCheckFrozenStatusBeforeSavingsMinimumBalance() {
	    Account account = new SavingsAccount("SA0000002");
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.withdraw(new BigDecimal("500"), TEST_DATE);
	    });
	}
	
	@Test
	void shouldNotRecordFrozenAccountOperation() {
	    Account account = new CheckingAccount("CA0000001");

	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.deposit(new BigDecimal("500"), TEST_DATE);
	    });

	    assertTrue(account.getTransactionHistory().isEmpty());
	}
	
// Transaction history tests ===================================================
	@Test
	void shouldPreserveTransactionOrder() {
	    Account account = new CheckingAccount("CA0000001");

	    account.deposit(new BigDecimal("500"), TEST_DATE);
	    account.withdraw(new BigDecimal("200"), TEST_DATE);
	    account.deposit(new BigDecimal("100"), TEST_DATE);

	    assertEquals(3, account.getTransactionHistory().size());
	    
	    assertEquals(TransactionType.DEPOSIT, account.getTransactionHistory().get(0).getType());
	    assertEquals(TransactionType.WITHDRAWAL, account.getTransactionHistory().get(1).getType());
	    assertEquals(TransactionType.DEPOSIT, account.getTransactionHistory().get(2).getType());
	    
	    assertEquals(new BigDecimal("500"), account.getTransactionHistory().get(0).getAmount());
	    assertEquals(new BigDecimal("200"), account.getTransactionHistory().get(1).getAmount());
	    assertEquals(new BigDecimal("100"), account.getTransactionHistory().get(2).getAmount());
	}
	
	
// Interest tests ===============================================================================
	@Test
	void shouldApplyMonthlyInterestToSavingsAccount() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertEquals(new BigDecimal("1010.00"), account.getBalance());
	}

	@Test
	void shouldNotIncreaseCheckingAccountBalance() {
	    Account account = new CheckingAccount("CA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertEquals(new BigDecimal("1000"), account.getBalance());
	}

	@Test
	void shouldNotApplyInterestToEmptySavingsAccount() {
	    Account account = new SavingsAccount("SA0000001");

	    account.applyMonthlyInterest(TEST_DATE);

	    assertEquals(BigDecimal.ZERO, account.getBalance());
	}

	@Test
	void shouldRoundMonthlyInterest() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("123.45"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertEquals(new BigDecimal("124.68"), account.getBalance());
	}

	@Test
	void shouldRecordInterestTransaction() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertEquals(2, account.getTransactionHistory().size());

	    Transaction transaction = account.getTransactionHistory().get(1);

	    assertEquals(TransactionType.INTEREST, transaction.getType());
	    assertEquals(new BigDecimal("10.00"), transaction.getAmount());
	    assertEquals(TEST_DATE, transaction.getDate());
	}

	@Test
	void shouldNotRecordZeroInterestTransaction() {
	    Account account = new CheckingAccount("CA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertEquals(1, account.getTransactionHistory().size());
	}

	@Test
	void shouldApplyInterestInConsecutiveMonths() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);
	    account.applyMonthlyInterest(TEST_DATE.plusMonths(1));

	    assertEquals(new BigDecimal("1020.10"), account.getBalance());
	}
	
	@Test
	void shouldRejectInterestOnFrozenAccount() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);
	    account.freezeAccount();

	    assertThrows(FrozenAccountException.class, () -> {
	        account.applyMonthlyInterest(TEST_DATE);
	    });

	    assertEquals(new BigDecimal("1000"), account.getBalance());
	    assertEquals(1, account.getTransactionHistory().size());
	}

	@Test
	void shouldRejectInterestWithNullDate() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    assertThrows(InvalidTransactionException.class, () -> {
	        account.applyMonthlyInterest(null);
	    });

	    assertEquals(new BigDecimal("1000"), account.getBalance());
	    assertEquals(1, account.getTransactionHistory().size());
	}

	@Test
	void shouldRejectInterestInSameMonth() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertThrows(InvalidTransactionException.class, () -> {
	        account.applyMonthlyInterest(TEST_DATE.plusDays(1));
	    });

	    assertEquals(new BigDecimal("1010.00"), account.getBalance());
	    assertEquals(2, account.getTransactionHistory().size());
	}

	@Test
	void shouldRejectInterestForPreviousMonth() {
	    Account account = new SavingsAccount("SA0000001");
	    account.deposit(new BigDecimal("1000"), TEST_DATE);

	    account.applyMonthlyInterest(TEST_DATE);

	    assertThrows(InvalidTransactionException.class, () -> {
	        account.applyMonthlyInterest(TEST_DATE.minusMonths(1));
	    });
	}
}
