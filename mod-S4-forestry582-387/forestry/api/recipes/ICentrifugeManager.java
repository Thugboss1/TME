// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import java.util.Map;
import net.minecraft.item.ItemStack;

public interface ICentrifugeManager extends ICraftingProvider<ICentrifugeRecipe>
{
    void addRecipe(final int p0, final ItemStack p1, final Map<ItemStack, Float> p2);
}
