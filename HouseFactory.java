/******
Name: Dana Tran
Assignment: Lab 2
Date: 10/14/25
Notes: Creating HouseFactory class, implements Factory interface
******/

import java.util.ArrayList;

public class HouseFactory implements Factory{
    private int stoneBlocks;
    private int woodBlocks;
    private int housesProduced; //new field for houses produced!

    //constructor
    public HouseFactory(){
        this.stoneBlocks = 0;
        this.woodBlocks = 0;
        this.housesProduced = 0; // start counter at 0
    }

    //methods
    public ArrayList<Resource> takeResource(ArrayList<Resource> resources){
        return resources;
    }
    
    public Object takeResource(Object intake){
        if (intake == null) {
            System.err.println("Warning: Cannot accept null objects");
            return intake;
        }
        //check if it's a Block then add it
        if (intake instanceof Block){
            Block block = (Block) intake;
            if (block.getType() == ResourceType.STONE){
                this.stoneBlocks++;
            } else if (block.getType() == ResourceType.WOOD){
                this.woodBlocks++;
            }
        }
        return intake;
    }
    public Block produce(){
        if(stoneBlocks>= Const.STONE_BLOCKS_REQUIRED_FOR_HOUSE && woodBlocks>= Const.WOOD_BLOCKS_REQUIRED_FOR_HOUSE){
            this.stoneBlocks -= Const.STONE_BLOCKS_REQUIRED_FOR_HOUSE;
            this.woodBlocks -= Const.WOOD_BLOCKS_REQUIRED_FOR_HOUSE;
            housesProduced++; // increment no of houses
            return new HouseBlock();

        }
        return null;
    }
    public void displayInventory(){
        System.out.println("Stone Blocks: " + this.stoneBlocks);
        System.out.println("Wood Blocks: " + this.woodBlocks);
        System.out.println("Houses Produced: " + this.housesProduced);
    }
    // new method
    public int getHousesProduced() {
        return housesProduced;
    }
}
