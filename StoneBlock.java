/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating StoneBlock class, extends Block class
******/
public class StoneBlock extends Block {
    public StoneBlock() {
        super(ResourceType.STONE, Const.STONE_BLOCK_WEIGHT);
    }
    
    public Resource breakBlock() {
        this.broken = true;
        return new Resource(this.weight, ResourceType.STONE);
    }
}