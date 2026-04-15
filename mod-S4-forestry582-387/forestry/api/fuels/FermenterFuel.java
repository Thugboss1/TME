// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import net.minecraft.item.ItemStack;

public class FermenterFuel
{
    private final ItemStack item;
    private final int fermentPerCycle;
    private final int burnDuration;
    
    public FermenterFuel(final ItemStack item, final int fermentPerCycle, final int burnDuration) {
        this.item = item;
        this.fermentPerCycle = fermentPerCycle;
        this.burnDuration = burnDuration;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public int getFermentPerCycle() {
        return this.fermentPerCycle;
    }
    
    public int getBurnDuration() {
        return this.burnDuration;
    }
}
