/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating WoodBlockFactory class, implements Factory interface
******/

import java.util.ArrayList;

public class WoodBlockFactory implements Factory {
    private double woodBin;
    private int blocksProduced;
    
    public WoodBlockFactory() {
        this.woodBin = 0.0;
        this.blocksProduced = 0;
    }
    
    public ArrayList<Resource> takeResource(ArrayList<Resource> resources) {
        for (Resource resource : resources) {
            if (resource.getType() == ResourceType.WOOD && resource.getWeight() > 0) {
                woodBin += resource.getWeight();
                resource.subtractWeight(resource.getWeight());
            }
        }
        return resources;
    }
    
    public Object takeResource(Object intake) {
        if (intake instanceof Resource) {
            Resource resource = (Resource) intake;
            if (resource.getType() == ResourceType.WOOD && resource.getWeight() > 0) {
                woodBin += resource.getWeight();
                resource.subtractWeight(resource.getWeight());
            }
        }
        return intake;
    }
    
    public Block produce() {
        if (woodBin >= Const.WOOD_BLOCK_WEIGHT) {
            woodBin -= Const.WOOD_BLOCK_WEIGHT;
            blocksProduced++;
            return new WoodBlock();
        }
        if (woodBin < 0) { 
            System.err.println("Warning: Bin cannot be negative: " + woodBin);
            woodBin = 0; // Reset to 0 to prevent further issues
        }
        if (woodBin >= Const.WOOD_BLOCK_WEIGHT) {
            woodBin -= Const.WOOD_BLOCK_WEIGHT;
            return new WoodBlock();
        }
        return null;
    }
    
    public void displayInventory() {
        System.out.printf("Wood Factory - Wood bin: %.2f, Blocks produced: %d%n", 
        woodBin, blocksProduced);
    }
    // new method to get statistics
    public int getBlocksProduced() {
        return blocksProduced;
    }
}