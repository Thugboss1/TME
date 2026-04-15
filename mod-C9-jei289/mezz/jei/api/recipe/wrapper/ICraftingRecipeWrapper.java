// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.wrapper;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.recipe.IRecipeWrapper;

public interface ICraftingRecipeWrapper extends IRecipeWrapper
{
    @Nullable
    default ResourceLocation getRegistryName() {
        return null;
    }
}
