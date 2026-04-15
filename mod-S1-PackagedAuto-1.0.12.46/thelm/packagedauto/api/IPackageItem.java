// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import net.minecraft.item.ItemStack;

public interface IPackageItem
{
    IRecipeInfo getRecipeInfo(final ItemStack p0);
    
    int getIndex(final ItemStack p0);
}
