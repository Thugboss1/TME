// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IWardParticles
{
    default boolean shouldAddWardParticles(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    default boolean shouldCancelEventAndContinueParticles(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
}
