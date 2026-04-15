// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.event.EnchantmentLevelSetEvent;

public class MCEnchantmentLevelSetEvent implements EnchantmentLevelSetEvent
{
    private net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent event;
    
    public MCEnchantmentLevelSetEvent(final net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent event) {
        this.event = event;
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public int getEnchantRow() {
        return this.event.getEnchantRow();
    }
    
    @Override
    public int getPower() {
        return this.event.getPower();
    }
    
    @Override
    public IItemStack getItem() {
        return CraftTweakerMC.getIItemStack(this.event.getItem());
    }
    
    @Override
    public int getOriginalLevel() {
        return this.event.getOriginalLevel();
    }
    
    @Override
    public int getLevel() {
        return this.event.getLevel();
    }
    
    @Override
    public void setLevel(final int level) {
        this.event.setLevel(Math.max(0, Math.min(30, level)));
    }
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getPos());
    }
}
