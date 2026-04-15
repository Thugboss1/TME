// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import net.minecraft.inventory.InventoryCrafting;

public interface ICraftingMedium
{
    boolean pushPattern(final ICraftingPatternDetails p0, final InventoryCrafting p1);
    
    boolean isBusy();
}
