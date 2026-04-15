// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import net.minecraft.item.ItemStack;

@Deprecated
public interface IItemBlacklist
{
    @Deprecated
    void addItemToBlacklist(final ItemStack p0);
    
    @Deprecated
    void removeItemFromBlacklist(final ItemStack p0);
    
    @Deprecated
    boolean isItemBlacklisted(final ItemStack p0);
}
