// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

import net.minecraft.item.ItemStack;

public interface IUpgradeable
{
    boolean canUpgrade(final ItemStack p0);
    
    boolean installUpgrade(final ItemStack p0);
    
    int getLevel();
}
