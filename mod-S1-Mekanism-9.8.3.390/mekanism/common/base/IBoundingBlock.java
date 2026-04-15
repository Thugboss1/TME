// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.Vec3i;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;

public interface IBoundingBlock
{
    void onPlace();
    
    void onBreak();
    
    @Nonnull
    default BlockFaceShape getOffsetBlockFaceShape(@Nonnull final EnumFacing face, @Nonnull final Vec3i offset) {
        return BlockFaceShape.UNDEFINED;
    }
}
