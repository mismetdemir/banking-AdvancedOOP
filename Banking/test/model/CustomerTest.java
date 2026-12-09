package model;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import exception.InvalidCustomerException;
import exception.InvalidAccountException;

class CustomerTest {

    @Test
    void shouldGenerateSevenDigitCustomerID() {
        Customer customer = new Customer("İsmet", "Demir");

        assertTrue(customer.getCustomerID() >= 1000000);
        assertTrue(customer.getCustomerID() <= 9999999);
    }

    @Test
    void shouldGenerateSequentialCustomerIDs() {
        Customer firstCustomer = new Customer("İsmet", "Demir");
        Customer secondCustomer = new Customer("Ali", "Veli");

        assertEquals(firstCustomer.getCustomerID() + 1, secondCustomer.getCustomerID());
    }

    @Test
    void shouldRejectEmptyFirstName() {
        assertThrows(InvalidCustomerException.class, () -> {
            new Customer("", "Demir");
        });
    }

    @Test
    void shouldRejectEmptyLastName() {
        assertThrows(InvalidCustomerException.class, () -> {
            new Customer("İsmet", "");
        });
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(InvalidCustomerException.class, () -> {
            new Customer(null, "Demir");
        });
    }

    @Test
    void shouldNotIncrementIDAfterInvalidCustomerCreation() {
        Customer firstCustomer = new Customer("İsmet", "Demir");

        assertThrows(InvalidCustomerException.class, () -> {
            new Customer("", "Demir");
        });

        Customer secondCustomer = new Customer("Ali", "Veli");

        assertEquals(firstCustomer.getCustomerID() + 1, secondCustomer.getCustomerID());
    }

    @Test
    void shouldCreateCustomerWithoutAccounts() {
        Customer customer = new Customer("İsmet", "Demir");

        assertTrue(customer.getAccounts().isEmpty());
    }

    @Test
    void shouldAddAccountToCustomer() {
        Customer customer = new Customer("İsmet", "Demir");
        Account account = new CheckingAccount("CA0000001");

        customer.addAccount(account);

        assertTrue(customer.getAccounts().contains(account));
    }

    @Test
    void shouldSupportMultipleAccountTypes() {
        Customer customer = new Customer("Ali", "Veli");

        Account checkingAccount = new CheckingAccount("CA0000001");
        Account savingsAccount = new SavingsAccount("SA0000001");

        customer.addAccount(checkingAccount);
        customer.addAccount(savingsAccount);

        assertEquals(2, customer.getAccounts().size());
    }

    @Test
    void shouldRejectNullAccount() {
        Customer customer = new Customer("İsmet", "Demir");

        assertThrows(InvalidAccountException.class, () -> {
            customer.addAccount(null);
        });
    }

    @Test
    void shouldRejectDuplicateAccountNumber() {
        Customer customer = new Customer("İsmet", "Demir");

        Account firstAccount = new CheckingAccount("CA0000001");
        Account secondAccount = new CheckingAccount("CA0000001");

        customer.addAccount(firstAccount);

        assertThrows(InvalidAccountException.class, () -> {
            customer.addAccount(secondAccount);
        });
    }
}