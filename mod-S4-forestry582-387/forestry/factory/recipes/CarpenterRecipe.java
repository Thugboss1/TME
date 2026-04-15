// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import forestry.api.recipes.IDescriptiveRecipe;
import com.google.common.base.Preconditions;
import forestry.core.recipes.ShapedRecipeCustom;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.ICarpenterRecipe;

public class CarpenterRecipe implements ICarpenterRecipe
{
    private final int packagingTime;
    @Nullable
    private final FluidStack liquid;
    private final ItemStack box;
    private final ShapedRecipeCustom internal;
    
    public CarpenterRecipe(final int packagingTime, @Nullable final FluidStack liquid, final ItemStack box, final ShapedRecipeCustom internal) {
        Preconditions.checkNotNull((Object)box);
        Preconditions.checkNotNull((Object)internal);
        this.packagingTime = packagingTime;
        this.liquid = liquid;
        this.box = box;
        this.internal = internal;
    }
    
    @Override
    public int getPackagingTime() {
        return this.packagingTime;
    }
    
    @Override
    public ItemStack getBox() {
        return this.box;
    }
    
    @Nullable
    @Override
    public FluidStack getFluidResource() {
        return this.liquid;
    }
    
    @Override
    public IDescriptiveRecipe getCraftingGridRecipe() {
        return this.internal;
    }
}
