// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraft.item.ItemStack;

public interface IMoistenerManager extends ICraftingProvider<IMoistenerRecipe>
{
    void addRecipe(final ItemStack p0, final ItemStack p1, final int p2);
}
