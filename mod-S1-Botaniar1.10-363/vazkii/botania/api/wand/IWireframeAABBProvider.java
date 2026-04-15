// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wand;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IWireframeAABBProvider
{
    AxisAlignedBB getWireframeAABB(final World p0, final BlockPos p1);
}
