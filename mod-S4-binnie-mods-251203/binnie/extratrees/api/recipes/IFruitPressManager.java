// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import binnie.core.api.ICraftingManager;

public interface IFruitPressManager extends ICraftingManager<IFruitPressRecipe>
{
    void addRecipe(final ItemStack p0, final FluidStack p1);
}
