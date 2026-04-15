// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import net.minecraft.item.ItemStack;
import java.util.List;

public interface ICraftingGridHelper
{
     <T> void setInputs(final IGuiIngredientGroup<T> p0, final List<List<T>> p1);
    
     <T> void setInputs(final IGuiIngredientGroup<T> p0, final List<List<T>> p1, final int p2, final int p3);
    
    @Deprecated
    void setInputStacks(final IGuiItemStackGroup p0, final List<List<ItemStack>> p1);
    
    @Deprecated
    void setInputStacks(final IGuiItemStackGroup p0, final List<List<ItemStack>> p1, final int p2, final int p3);
    
    @Deprecated
    void setOutput(final IGuiItemStackGroup p0, final List<ItemStack> p1);
}
