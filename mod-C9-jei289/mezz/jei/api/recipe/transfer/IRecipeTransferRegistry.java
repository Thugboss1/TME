// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.transfer;

import net.minecraft.inventory.Container;

public interface IRecipeTransferRegistry
{
     <C extends Container> void addRecipeTransferHandler(final Class<C> p0, final String p1, final int p2, final int p3, final int p4, final int p5);
    
     <C extends Container> void addRecipeTransferHandler(final IRecipeTransferInfo<C> p0);
    
    void addRecipeTransferHandler(final IRecipeTransferHandler<?> p0, final String p1);
    
    void addUniversalRecipeTransferHandler(final IRecipeTransferHandler<?> p0);
}
