/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating StoneBlockFactory class, implements Factory interface
******/

import java.util.ArrayList;

public class StoneBlockFactory implements Factory {
    private double stoneBin;
    private int blocksProduced; //new field for blocks produced!
    
    public StoneBlockFactory() {
        this.stoneBin = 0.0;
        this.blocksProduced = 0; //start counter at 0
    }
    
    public ArrayList<Resource> takeResource(ArrayList<Resource> resources) {
        for (Resource resource : resources) {
            if (resource.getType() == ResourceType.STONE && resource.getWeight() > 0) {
                stoneBin += resource.getWeight();
                resource.subtractWeight(resource.getWeight());
            }
        }
        return resources;
    }
    
    public Object takeResource(Object intake) {
        if (intake instanceof Resource) {
            Resource resource = (Resource) intake;
            if (resource.getType() == ResourceType.STONE && resource.getWeight() > 0) {
                stoneBin += resource.getWeight();
                resource.subtractWeight(resource.getWeight());
            }
        }
        return intake;
    }
    
    public Block produce() {
        if (stoneBin >= Const.STONE_BLOCK_WEIGHT) {
            stoneBin -= Const.STONE_BLOCK_WEIGHT;
            blocksProduced++; //increment blocks
            return new StoneBlock();
        }
        
        if (stoneBin < 0) { 
            System.err.println("Warning: Bin cannot be negative: " + stoneBin);
            stoneBin = 0; // reset to 0
        }
        if (stoneBin >= Const.STONE_BLOCK_WEIGHT) {
            stoneBin -= Const.STONE_BLOCK_WEIGHT;
            return new StoneBlock();
        }
        return null;
    }
    
    public void displayInventory() {
        System.out.printf("Stone Factory - Stone bin: %.2f, Blocks produced: %d%n", stoneBin, blocksProduced);
    }
         //new method to get statistics
    public int getBlocksProduced() {
        return blocksProduced;
        }
}