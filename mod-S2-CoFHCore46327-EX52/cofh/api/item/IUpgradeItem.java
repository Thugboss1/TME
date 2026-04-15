// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.item.ItemStack;

public interface IUpgradeItem
{
    UpgradeType getUpgradeType(final ItemStack p0);
    
    byte getUpgradeLevel(final ItemStack p0);
    
    public enum UpgradeType
    {
        INCREMENTAL, 
        FULL, 
        ENDER, 
        CREATIVE;
    }
}
