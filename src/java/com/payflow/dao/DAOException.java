package com.payflow.dao;

/**
 * Custom Exception class for Data Access Object (DAO) operational errors.
 * Wraps SQL and database exceptions cleanly for service and controller layers.
 */
public class DAOException extends Exception {

    private static final long serialVersionUID = 1L;

    public DAOException(String message) {
        super(message);
    }

    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }

    public DAOException(Throwable cause) {
        super(cause);
    }
}
