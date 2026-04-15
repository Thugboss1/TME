// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import java.util.Optional;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface IInscriberRecipe
{
    @Nonnull
    List<ItemStack> getInputs();
    
    @Nonnull
    ItemStack getOutput();
    
    @Nonnull
    Optional<ItemStack> getTopOptional();
    
    @Nonnull
    Optional<ItemStack> getBottomOptional();
    
    @Nonnull
    InscriberProcessType getProcessType();
}
