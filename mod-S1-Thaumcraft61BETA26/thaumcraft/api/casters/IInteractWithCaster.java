// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.casters;

import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface IInteractWithCaster
{
    boolean onCasterRightClick(final World p0, final ItemStack p1, final EntityPlayer p2, final BlockPos p3, final EnumFacing p4, final EnumHand p5);
}
