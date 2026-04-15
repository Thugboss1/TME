// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import appeng.api.storage.data.IAEItemStack;

public interface ICraftingProviderHelper
{
    void addCraftingOption(final ICraftingMedium p0, final ICraftingPatternDetails p1);
    
    void setEmitable(final IAEItemStack p0);
}
