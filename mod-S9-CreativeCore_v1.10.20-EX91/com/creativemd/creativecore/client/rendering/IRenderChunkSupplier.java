// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IRenderChunkSupplier
{
    Object getRenderChunk(final World p0, final BlockPos p1);
}
