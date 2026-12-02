package model;
import java.math.BigDecimal;

public class CheckingInterestStrategy implements InterestStrategy {
	
	@Override
	public BigDecimal calculateInterest(BigDecimal balance) {
		return BigDecimal.ZERO;
	}
	
}
