// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public interface IManaCollisionGhost
{
    boolean isGhost(final IBlockState p0, final World p1, final BlockPos p2);
}
