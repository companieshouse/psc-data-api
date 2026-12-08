package uk.gov.companieshouse.pscdataapi.exceptions;

public class InternalDataException extends RuntimeException {

    public InternalDataException(String message) {
        super(message);
    }

    public InternalDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
