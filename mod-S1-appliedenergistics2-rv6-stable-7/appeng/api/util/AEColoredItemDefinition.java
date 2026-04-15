// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.block.Block;

public interface AEColoredItemDefinition
{
    Block block(final AEColor p0);
    
    Item item(final AEColor p0);
    
    Class<? extends TileEntity> entity(final AEColor p0);
    
    ItemStack stack(final AEColor p0, final int p1);
    
    ItemStack[] allStacks(final int p0);
    
    boolean sameAs(final AEColor p0, final ItemStack p1);
}
