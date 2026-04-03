/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/15/25
Notes: Custom exception for invalid objects passed to factories
******/

public class InvalidObjectException extends Exception {
    public InvalidObjectException(String message) {
        super(message);
    }
}