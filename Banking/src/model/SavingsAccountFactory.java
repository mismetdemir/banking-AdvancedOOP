package model;

public class SavingsAccountFactory implements AccountFactory {
    @Override
    public Account createAccount(String accountNumber) {
        return new SavingsAccount(accountNumber);
    }

    @Override
    public String getPrefix() {
        return "SA";
    }
}
