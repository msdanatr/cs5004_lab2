/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Resource class contains the weight and type of the resource
******/

public class Resource {
    private double weight;
    private final ResourceType type;

    //constructor
    public Resource(double weight, ResourceType type){
        if(weight<0){
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        
        this.weight = weight;
        this.type = type;
    }

    //methods
    public double getWeight(){
        return this.weight;

    }

    public ResourceType getType(){
        return this.type;
    }

    public double addWeight(double weight){
        if(this.weight + weight < 0){
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        return this.weight + weight;
    }

    public double subtractWeight(double weight){
        if(this.weight + weight < 0){
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        return this.weight - weight;
    }
    public String toString(){
        return "Resource: " + this.weight + this.type ;
    
    }
}
