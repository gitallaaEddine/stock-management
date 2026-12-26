package dz.usthb.stock.exception;

/** Base class of every expected, user-facing error. */
public class DomainException extends RuntimeException {
    public DomainException(String message) { super(message); }
}
