// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

public interface IGrowableCrystal
{
    ItemStack triggerGrowth(final ItemStack p0);
    
    float getMultiplier(final Block p0, final Material p1);
}
