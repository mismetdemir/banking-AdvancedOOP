package model;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import exception.InvalidCustomerException;
import exception.InvalidAccountException;

class BankTest {

    @Test
    void shouldRegisterCustomer() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        assertEquals("İsmet Demir", customer.getName());
    }

    @Test
    void shouldRegisterMultipleCustomers() {
        Bank bank = new Bank();

        Customer firstCustomer = bank.registerCustomer("İsmet", "Demir");
        Customer secondCustomer = bank.registerCustomer("Ali", "Veli");

        assertNotEquals(firstCustomer.getCustomerID(), secondCustomer.getCustomerID());
    }

    @Test
    void shouldRejectInvalidCustomerRegistration() {
        Bank bank = new Bank();

        assertThrows(InvalidCustomerException.class, () -> {
            bank.registerCustomer(null, "Demir");
        });
    }

    @Test
    void shouldRejectNonExistingCustomer() {
        Bank bank = new Bank();

        assertThrows(InvalidCustomerException.class, () -> {
            bank.getCustomer(1000000);
        });
    }

    @Test
    void shouldOpenCheckingAccount() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        Account checkingAccount = bank.openAccount(customer.getCustomerID(), AccountType.CHECKING);

        assertTrue(checkingAccount instanceof CheckingAccount);
        assertEquals("CA0000001", checkingAccount.getAccountNumber());
    }

    @Test
    void shouldOpenSavingsAccount() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        Account savingsAccount = bank.openAccount(customer.getCustomerID(), AccountType.SAVINGS);

        assertTrue(savingsAccount instanceof SavingsAccount);
        assertEquals("SA0000001", savingsAccount.getAccountNumber());
    }

    @Test
    void shouldAssociateAccountWithCustomer() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        Account checkingAccount = bank.openAccount(customer.getCustomerID(), AccountType.CHECKING);

        assertTrue(customer.getAccounts().contains(checkingAccount));
    }

    @Test
    void shouldGenerateSequentialCheckingAccountNumbers() {
        Bank bank = new Bank();

        Customer firstCustomer = bank.registerCustomer("İsmet", "Demir");
        Customer secondCustomer = bank.registerCustomer("Ali", "Veli");

        Account firstCheckingAccount = bank.openAccount(firstCustomer.getCustomerID(), AccountType.CHECKING);
        Account secondCheckingAccount = bank.openAccount(secondCustomer.getCustomerID(), AccountType.CHECKING);

        assertEquals("CA0000001", firstCheckingAccount.getAccountNumber());
        assertEquals("CA0000002", secondCheckingAccount.getAccountNumber());
    }

    @Test
    void shouldGenerateSequentialSavingsAccountNumbers() {
        Bank bank = new Bank();

        Customer firstCustomer = bank.registerCustomer("İsmet", "Demir");
        Customer secondCustomer = bank.registerCustomer("Ali", "Veli");

        Account firstSavingsAccount = bank.openAccount(firstCustomer.getCustomerID(), AccountType.SAVINGS);
        Account secondSavingsAccount = bank.openAccount(secondCustomer.getCustomerID(), AccountType.SAVINGS);

        assertEquals("SA0000001", firstSavingsAccount.getAccountNumber());
        assertEquals("SA0000002", secondSavingsAccount.getAccountNumber());
    }

    @Test
    void shouldGenerateIndependentAccountNumbers() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        Account checkingAccount = bank.openAccount(customer.getCustomerID(), AccountType.CHECKING);
        Account savingsAccount = bank.openAccount(customer.getCustomerID(), AccountType.SAVINGS);

        assertEquals("CA0000001", checkingAccount.getAccountNumber());
        assertEquals("SA0000001", savingsAccount.getAccountNumber());
    }

    @Test
    void shouldRejectAccountOpeningForNonExistingCustomer() {
        Bank bank = new Bank();

        assertThrows(InvalidCustomerException.class, () -> {
            bank.openAccount(1000000, AccountType.CHECKING);
        });
    }

    @Test
    void shouldRejectNullAccountType() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        assertThrows(InvalidAccountException.class, () -> {
            bank.openAccount(customer.getCustomerID(), null);
        });
    }

    @Test
    void shouldRejectNonExistingAccount() {
        Bank bank = new Bank();

        assertThrows(InvalidAccountException.class, () -> {
            bank.getAccount("CA0000999");
        });
    }

    @Test
    void shouldRejectNullAccountNumber() {
        Bank bank = new Bank();

        assertThrows(InvalidAccountException.class, () -> {
            bank.getAccount(null);
        });
    }

    @Test
    void shouldNotIncrementAccountNumberAfterFailedOpening() {
        Bank bank = new Bank();

        Customer customer = bank.registerCustomer("İsmet", "Demir");

        assertThrows(InvalidCustomerException.class, () -> {
            bank.openAccount(-1, AccountType.CHECKING);
        });

        Account checkingAccount = bank.openAccount(customer.getCustomerID(), AccountType.CHECKING);

        assertEquals("CA0000001", checkingAccount.getAccountNumber());
    }
}