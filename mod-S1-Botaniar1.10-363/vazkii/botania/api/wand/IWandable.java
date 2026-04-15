// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wand;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IWandable
{
    boolean onUsedByWand(final EntityPlayer p0, final ItemStack p1, final World p2, final BlockPos p3, final EnumFacing p4);
}
