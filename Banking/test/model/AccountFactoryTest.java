package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import exception.InvalidAccountException;

class AccountFactoryTest {

    @Test
    void shouldCreateCheckingAccount() {
        AccountFactory factory = new CheckingAccountFactory();

        Account account = factory.createAccount("CA0000001");

        assertTrue(account instanceof CheckingAccount);
        assertEquals("CA0000001", account.getAccountNumber());
    }

    @Test
    void shouldCreateSavingsAccount() {
        AccountFactory factory = new SavingsAccountFactory();

        Account account = factory.createAccount("SA0000001");

        assertTrue(account instanceof SavingsAccount);
        assertEquals("SA0000001", account.getAccountNumber());
    }

    @Test
    void shouldRejectInvalidCheckingAccountNumber() {
        AccountFactory factory = new CheckingAccountFactory();

        assertThrows(InvalidAccountException.class, () -> {
            factory.createAccount(null);
        });
    }

    @Test
    void shouldRejectInvalidSavingsAccountNumber() {
        AccountFactory factory = new SavingsAccountFactory();

        assertThrows(InvalidAccountException.class, () -> {
            factory.createAccount(null);
        });
    }
}