package bank;

public class TransferFailedException extends RuntimeException {
    public TransferFailedException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
