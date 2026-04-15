// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.item.ItemStack;

public interface IStackHelper
{
    List<ItemStack> getSubtypes(final ItemStack p0);
    
    List<ItemStack> getAllSubtypes(final Iterable p0);
    
    List<ItemStack> toItemStackList(@Nullable final Object p0);
    
    List<List<ItemStack>> expandRecipeItemStackInputs(@Nullable final List p0);
    
    @Nullable
    ItemStack containsAnyStack(final Iterable<ItemStack> p0, final Iterable<ItemStack> p1);
    
    boolean isEquivalent(@Nullable final ItemStack p0, @Nullable final ItemStack p1);
}
