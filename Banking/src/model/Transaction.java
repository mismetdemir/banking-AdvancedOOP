package model;
import exception.InvalidAmountException;
import exception.InvalidTransactionException;
import java.math.BigDecimal;
import java.time.LocalDate;

public final class Transaction {
    private final TransactionType type;
    private final BigDecimal amount;
    private final LocalDate date;

    public Transaction(TransactionType type, BigDecimal amount, LocalDate date) {

        validateType(type);
        validateAmount(amount);
        validateDate(date);

        this.type = type;
        this.amount = amount;
        this.date = date;
    }


// Getters
    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }


// Helper functions
    private void validateType(TransactionType type) {
        if(type == null) {
            throw new InvalidTransactionException("Transaction type cannot be null.");
        }
    }

    private void validateAmount(BigDecimal amount) {
        if(amount == null || amount.signum() <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero.");
        }
    }

    private void validateDate(LocalDate date) {
        if(date == null) {
            throw new InvalidTransactionException("Transaction date cannot be null.");
        }
    }
}