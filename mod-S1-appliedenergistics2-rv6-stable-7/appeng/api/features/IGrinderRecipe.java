// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import java.util.Optional;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IGrinderRecipe
{
    @Nonnull
    ItemStack getInput();
    
    @Nonnull
    ItemStack getOutput();
    
    @Nonnull
    Optional<ItemStack> getOptionalOutput();
    
    Optional<ItemStack> getSecondOptionalOutput();
    
    @Nonnull
    float getOptionalChance();
    
    float getSecondOptionalChance();
    
    int getRequiredTurns();
}
