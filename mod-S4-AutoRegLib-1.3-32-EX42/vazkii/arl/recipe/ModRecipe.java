// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.recipe;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class ModRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public ModRecipe(final ResourceLocation res) {
        RecipeHandler.addRecipe(res, (IRecipe)this);
    }
}
