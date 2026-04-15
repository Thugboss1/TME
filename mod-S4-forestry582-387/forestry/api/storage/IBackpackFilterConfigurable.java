// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public interface IBackpackFilterConfigurable extends Predicate<ItemStack>
{
    void acceptItem(final ItemStack p0);
    
    void rejectItem(final ItemStack p0);
    
    void acceptOreDictName(final String p0);
    
    void rejectOreDictName(final String p0);
    
    void clear();
}
