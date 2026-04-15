// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.config.FuzzyMode;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;

public interface ICellWorkbenchItem
{
    boolean isEditable(final ItemStack p0);
    
    IItemHandler getUpgradesInventory(final ItemStack p0);
    
    IItemHandler getConfigInventory(final ItemStack p0);
    
    FuzzyMode getFuzzyMode(final ItemStack p0);
    
    void setFuzzyMode(final ItemStack p0, final FuzzyMode p1);
}
