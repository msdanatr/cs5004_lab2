/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/15/25
Notes: Custom exception for negative bin values
******/

public class NegativeBinException extends Exception {
    public NegativeBinException(String message) {
        super(message);
    }
}