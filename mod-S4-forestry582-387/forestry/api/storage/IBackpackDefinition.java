// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import java.util.function.Predicate;
import net.minecraft.item.ItemStack;

public interface IBackpackDefinition
{
    String getName(final ItemStack p0);
    
    int getPrimaryColour();
    
    int getSecondaryColour();
    
    Predicate<ItemStack> getFilter();
}
