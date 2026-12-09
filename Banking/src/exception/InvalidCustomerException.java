package exception;

public class InvalidCustomerException extends BankingException {
	public InvalidCustomerException(String message) {
		super(message);
	}
}
