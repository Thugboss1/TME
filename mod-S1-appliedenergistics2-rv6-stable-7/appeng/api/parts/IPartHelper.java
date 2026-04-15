// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import net.minecraft.util.EnumActionResult;
import net.minecraft.world.World;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;

public interface IPartHelper
{
    boolean registerNewLayer(final String p0, final String p1);
    
    EnumActionResult placeBus(final ItemStack p0, final BlockPos p1, final EnumFacing p2, final EntityPlayer p3, final EnumHand p4, final World p5);
    
    CableRenderMode getCableRenderMode();
}
