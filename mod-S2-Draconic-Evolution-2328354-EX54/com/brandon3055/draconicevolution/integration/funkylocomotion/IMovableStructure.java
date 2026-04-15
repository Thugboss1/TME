// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.funkylocomotion;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.BlockPos;

public interface IMovableStructure
{
    Iterable<BlockPos> getBlocksForFrameMove();
    
    default EnumActionResult canMove() {
        return EnumActionResult.SUCCESS;
    }
}
