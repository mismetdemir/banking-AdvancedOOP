package model;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsInterestStrategy implements InterestStrategy {
	private static final BigDecimal INTEREST_RATE = new BigDecimal("0.01");
	
	@Override
	public BigDecimal calculateInterest(BigDecimal balance) {
		return balance.multiply(INTEREST_RATE).setScale(2, RoundingMode.HALF_UP);
	}
}
