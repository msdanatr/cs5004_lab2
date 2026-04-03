/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating Houselock class, extends Block class
******/

public class HouseBlock extends Block {
    public HouseBlock() {
        super(ResourceType.HOUSE, 0.0);
    
    }
    public Resource breakBlock() {
        this.broken = true;
        double stoneWeight = Const.STONE_BLOCKS_REQUIRED_FOR_HOUSE * Const.STONE_BLOCK_WEIGHT;
        return new Resource(stoneWeight, ResourceType.STONE);
    }
}