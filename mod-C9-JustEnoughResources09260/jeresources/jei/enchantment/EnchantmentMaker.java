// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.enchantment;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Collection;

public class EnchantmentMaker
{
    public static List<EnchantmentWrapper> createRecipes(final Collection<ItemStack> itemStacks) {
        final List<EnchantmentWrapper> recipes = new ArrayList<EnchantmentWrapper>();
        for (final ItemStack itemStack : itemStacks) {
            final EnchantmentWrapper recipe = EnchantmentWrapper.create(itemStack);
            if (recipe != null) {
                recipes.add(recipe);
            }
        }
        return recipes;
    }
}
