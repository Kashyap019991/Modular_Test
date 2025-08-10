package account;

public class InsufficientFundsException extends RuntimeException {

    InsufficientFundsException() {
        super("Insufficient funds.");
    }
}
