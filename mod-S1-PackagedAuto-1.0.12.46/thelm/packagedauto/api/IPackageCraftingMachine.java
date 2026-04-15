// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface IPackageCraftingMachine
{
    boolean acceptPackage(final IRecipeInfo p0, final List<ItemStack> p1, final EnumFacing p2);
    
    boolean isBusy();
}
