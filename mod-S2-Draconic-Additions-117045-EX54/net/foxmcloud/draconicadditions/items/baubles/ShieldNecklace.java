// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;

public class ShieldNecklace extends ShieldBauble
{
    private int level;
    
    public ShieldNecklace(final int level) {
        this.level = level;
    }
    
    @Override
    protected int getCapacity(final ItemStack stack) {
        return BaubleStats.NECKLACE_BASE_CAPACITY * (int)Math.pow(2.0, this.level);
    }
    
    @Override
    protected int getMaxReceive(final ItemStack stack) {
        return BaubleStats.NECKLACE_MAX_RECIEVE * (int)Math.pow(2.0, this.level);
    }
    
    @Override
    public int getEnergyPerProtectionPoint() {
        return BaubleStats.NECKLACE_SHIELD_RECHARGE_COST;
    }
    
    @Override
    public float getProtectionPoints(final ItemStack arg0) {
        return (float)(BaubleStats.NECKLACE_BASE_SHIELD_CAPACITY * (int)Math.pow(2.0, this.level));
    }
    
    @Override
    public float getRecoveryRate(final ItemStack arg0) {
        return (float)(BaubleStats.NECKLACE_SHIELD_RECOVERY * Math.pow(2.0, this.level));
    }
    
    @Override
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.AMULET;
    }
}
