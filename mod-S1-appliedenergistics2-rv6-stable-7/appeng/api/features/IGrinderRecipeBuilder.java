// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import javax.annotation.Nonnegative;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IGrinderRecipeBuilder
{
    @Nonnull
    IGrinderRecipeBuilder withInput(@Nonnull final ItemStack p0);
    
    @Nonnull
    IGrinderRecipeBuilder withOutput(@Nonnull final ItemStack p0);
    
    @Nonnull
    IGrinderRecipeBuilder withFirstOptional(@Nonnull final ItemStack p0, final float p1);
    
    @Nonnull
    IGrinderRecipeBuilder withSecondOptional(@Nonnull final ItemStack p0, final float p1);
    
    @Nonnull
    IGrinderRecipeBuilder withTurns(@Nonnegative final int p0);
    
    @Nonnull
    IGrinderRecipe build();
}
