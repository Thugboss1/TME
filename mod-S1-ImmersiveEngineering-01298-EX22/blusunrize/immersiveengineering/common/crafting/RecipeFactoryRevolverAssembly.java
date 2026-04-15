// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RecipeFactoryRevolverAssembly extends RecipeFactoryShapedIngredient
{
    @Override
    protected RecipeShapedIngredient constructRecipe(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
        return new RecipeRevolverAssembly(group, result, primer);
    }
}
