// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IWorld;

public class CraftingInfo implements ICraftingInfo
{
    private final ICraftingInventory inventory;
    private final IWorld world;
    
    public CraftingInfo(final ICraftingInventory inventory, final IWorld world) {
        this.inventory = inventory;
        if (world != null) {
            this.world = world;
        }
        else {
            this.world = ((inventory.getPlayer() == null) ? null : inventory.getPlayer().getWorld());
        }
    }
    
    @Override
    public ICraftingInventory getInventory() {
        return this.inventory;
    }
    
    @Override
    public IPlayer getPlayer() {
        return this.inventory.getPlayer();
    }
    
    @Override
    public int getDimension() {
        return this.world.getDimension();
    }
    
    @Override
    public IWorld getWorld() {
        return this.world;
    }
}
