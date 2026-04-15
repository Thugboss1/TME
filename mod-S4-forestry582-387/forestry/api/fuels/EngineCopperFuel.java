// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import net.minecraft.item.ItemStack;

public class EngineCopperFuel
{
    private final ItemStack fuel;
    private final int powerPerCycle;
    private final int burnDuration;
    
    public EngineCopperFuel(final ItemStack fuel, final int powerPerCycle, final int burnDuration) {
        this.fuel = fuel;
        this.powerPerCycle = powerPerCycle;
        this.burnDuration = burnDuration;
    }
    
    public ItemStack getFuel() {
        return this.fuel;
    }
    
    public int getPowerPerCycle() {
        return this.powerPerCycle;
    }
    
    public int getBurnDuration() {
        return this.burnDuration;
    }
}
