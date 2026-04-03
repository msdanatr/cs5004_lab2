/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating Factory interface, defines contracts for all factories
******/

import java.util.ArrayList;

public interface Factory {
    ArrayList<Resource> takeResource(ArrayList<Resource> resources);
    Object takeResource(Object intake);
    Block produce();
    void displayInventory();
}