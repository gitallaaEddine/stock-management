package dz.usthb.stock.exception;

public class InsufficientStockException extends DomainException {
    public InsufficientStockException(String message) { super(message); }
}
