// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IMekWrench
{
    boolean canUseWrench(final ItemStack p0, final EntityPlayer p1, final BlockPos p2);
    
    default boolean canUseWrench(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final RayTraceResult rayTrace) {
        return this.canUseWrench(stack, player, rayTrace.func_178782_a());
    }
    
    default void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
}
