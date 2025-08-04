package model.exceptions;

public class DomainException extends RuntimeException {
    private static final long serialVersionUID = 8413974207545014012L;
    public DomainException(String message) {
        super(message);
    }
}
