// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;

public interface ICraftingContainer
{
    void onMatrixChanged();
    
    int tryCraft(final int p0);
    
    ItemStack onCraft(final ItemStack p0);
    
    IItemHandler getInventory(final String p0);
}
