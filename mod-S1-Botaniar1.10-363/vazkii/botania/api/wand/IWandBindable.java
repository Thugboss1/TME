// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wand;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IWandBindable extends ITileBound
{
    boolean canSelect(final EntityPlayer p0, final ItemStack p1, final BlockPos p2, final EnumFacing p3);
    
    boolean bindTo(final EntityPlayer p0, final ItemStack p1, final BlockPos p2, final EnumFacing p3);
}
