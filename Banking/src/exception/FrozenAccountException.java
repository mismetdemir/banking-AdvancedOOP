package exception;

public class FrozenAccountException extends BankingException {
	public FrozenAccountException(String message) {
		super(message);
	}
}
