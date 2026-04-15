// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IBlockProvider
{
    boolean provideBlock(final EntityPlayer p0, final ItemStack p1, final ItemStack p2, final Block p3, final int p4, final boolean p5);
    
    int getBlockCount(final EntityPlayer p0, final ItemStack p1, final ItemStack p2, final Block p3, final int p4);
}
