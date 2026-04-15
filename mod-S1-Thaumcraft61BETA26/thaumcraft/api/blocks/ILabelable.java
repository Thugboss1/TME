// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;

public interface ILabelable
{
    boolean applyLabel(final EntityPlayer p0, final BlockPos p1, final EnumFacing p2, final ItemStack p3);
}
