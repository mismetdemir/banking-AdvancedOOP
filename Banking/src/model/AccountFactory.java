package model;

public interface AccountFactory {
	Account createAccount(String accountNumber);
	String getPrefix();
}
