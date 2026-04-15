// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface IPostBlock
{
    boolean canConnectTransformer(final IBlockAccess p0, final BlockPos p1);
}
