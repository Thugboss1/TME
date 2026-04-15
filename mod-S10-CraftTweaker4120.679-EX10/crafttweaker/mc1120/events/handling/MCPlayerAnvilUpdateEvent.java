// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.event.AnvilUpdateEvent;
import crafttweaker.api.event.PlayerAnvilUpdateEvent;

public class MCPlayerAnvilUpdateEvent implements PlayerAnvilUpdateEvent
{
    private final AnvilUpdateEvent event;
    
    public MCPlayerAnvilUpdateEvent(final AnvilUpdateEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getLeftItem() {
        return CraftTweakerMC.getIItemStack(this.event.getLeft());
    }
    
    @Override
    public IItemStack getRightItem() {
        return CraftTweakerMC.getIItemStack(this.event.getRight());
    }
    
    @Override
    public IItemStack getOutputItem() {
        return CraftTweakerMC.getIItemStack(this.event.getOutput());
    }
    
    @Override
    public void setOutputItem(final IItemStack output) {
        this.event.setOutput(CraftTweakerMC.getItemStack(output));
    }
    
    @Override
    public String getItemName() {
        return this.event.getName();
    }
    
    @Override
    public int getXPCost() {
        return this.event.getCost();
    }
    
    @Override
    public void setXPCost(final int xp) {
        this.event.setCost(xp);
    }
    
    @Override
    public int getMaterialCost() {
        return this.event.getMaterialCost();
    }
    
    @Override
    public void setMaterialCost(final int materialCost) {
        this.event.setMaterialCost(materialCost);
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
