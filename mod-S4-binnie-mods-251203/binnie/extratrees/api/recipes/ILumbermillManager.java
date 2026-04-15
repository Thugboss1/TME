// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import net.minecraft.item.ItemStack;
import binnie.core.api.ICraftingManager;

public interface ILumbermillManager extends ICraftingManager<ILumbermillRecipe>
{
    void addRecipe(final ItemStack p0, final ItemStack p1);
}
