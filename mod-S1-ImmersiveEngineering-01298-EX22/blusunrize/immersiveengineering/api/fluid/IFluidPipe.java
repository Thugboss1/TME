// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.fluid;

import net.minecraft.util.EnumFacing;

public interface IFluidPipe
{
    boolean canOutputPressurized(final boolean p0);
    
    boolean hasOutputConnection(final EnumFacing p0);
}
