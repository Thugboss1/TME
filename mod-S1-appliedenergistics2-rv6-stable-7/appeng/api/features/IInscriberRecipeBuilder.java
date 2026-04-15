// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.Collection;

public interface IInscriberRecipeBuilder
{
    @Nonnull
    IInscriberRecipeBuilder withInputs(@Nonnull final Collection<ItemStack> p0);
    
    @Nonnull
    IInscriberRecipeBuilder withOutput(@Nonnull final ItemStack p0);
    
    @Nonnull
    IInscriberRecipeBuilder withTopOptional(@Nonnull final ItemStack p0);
    
    @Nonnull
    IInscriberRecipeBuilder withBottomOptional(@Nonnull final ItemStack p0);
    
    @Nonnull
    IInscriberRecipeBuilder withProcessType(@Nonnull final InscriberProcessType p0);
    
    @Nonnull
    IInscriberRecipe build();
}
