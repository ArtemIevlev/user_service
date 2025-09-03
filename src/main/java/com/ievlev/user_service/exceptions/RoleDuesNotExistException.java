package com.ievlev.user_service.exceptions;

public class RoleDuesNotExistException extends RuntimeException {
    public RoleDuesNotExistException(String message) {
        super("Role Dues Not Exist: " + message);
    }
}
