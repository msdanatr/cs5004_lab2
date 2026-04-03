/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/12/25
Notes: ResourceType enum, defines the types of resources
******/

public enum ResourceType{ //list of fixed options, like multiple choice answers
    STONE,
    WOOD,
    HOUSE;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }

}
