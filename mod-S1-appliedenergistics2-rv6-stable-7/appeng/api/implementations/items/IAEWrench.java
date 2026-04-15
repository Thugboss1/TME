// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IAEWrench
{
    boolean canWrench(final ItemStack p0, final EntityPlayer p1, final BlockPos p2);
}
