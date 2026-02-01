package org.healthcare.exceptions;

public class NoHealthyAvailableGatewayException extends RuntimeException {
    public NoHealthyAvailableGatewayException() {
        super("No Healthy Available Gateway Available!!");
    }
}
