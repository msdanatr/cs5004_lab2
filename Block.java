/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Abstract class for the blocks
******/

public abstract class Block { //abstract class
    //constructor
    //public Resource(ResourceType type, double weight){ cant do this because its a constructor for a Block
    protected final ResourceType type; //protected so that it can be accessed by the subclasses
    protected final double weight;
    protected boolean broken;

    protected Block(ResourceType type, double weight){
        this.type = type;
        this.weight = weight;
        this.broken = false;
    }
    //methods
    public ResourceType getType(){
        return this.type;
    }
    public double getWeight(){
        return this.weight;
    }
    public boolean isBroken(){
        return this.broken;
    }
    public abstract Resource breakBlock();
}
