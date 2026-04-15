// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.definitions;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Optional;
import javax.annotation.Nonnull;

public interface IItemDefinition extends IComparableDefinition
{
    @Nonnull
    String identifier();
    
    Optional<Item> maybeItem();
    
    Optional<ItemStack> maybeStack(final int p0);
    
    boolean isEnabled();
}
