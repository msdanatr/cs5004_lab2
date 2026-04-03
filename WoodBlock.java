/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating WoodBlock class, extends Block class
******/
public class WoodBlock extends Block {
    public WoodBlock() {
        super(ResourceType.WOOD, Const.WOOD_BLOCK_WEIGHT);
    }
    
    public Resource breakBlock() {
        this.broken = true;
        return new Resource(this.weight / 2.0, ResourceType.WOOD);
    }
}