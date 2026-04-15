// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnegative;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;

public interface IBloodMagicValueManager
{
    void setSacrificialValue(@Nonnull final ResourceLocation p0, @Nonnegative final int p1);
    
    void setTranquility(@Nonnull final IBlockState p0, @Nonnull final String p1, final double p2);
}
