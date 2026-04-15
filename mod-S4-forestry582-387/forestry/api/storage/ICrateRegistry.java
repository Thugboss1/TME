// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public interface ICrateRegistry
{
    void registerCrate(final Item p0);
    
    void registerCrate(final Block p0);
    
    void registerCrate(final ItemStack p0);
    
    void registerCrate(final String p0);
    
    default void blacklistCrate(final ItemStack stack) {
    }
}
