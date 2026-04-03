/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/15/25
Notes: Custom exception for invalid weight values
******/

public class InvalidWeightException extends Exception {
    public InvalidWeightException(String message) {
        super(message);
    }
}