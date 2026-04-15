// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;

public interface IBloodMagicAPI
{
    @Nonnull
    IBloodMagicBlacklist getBlacklist();
    
    @Nonnull
    IBloodMagicRecipeRegistrar getRecipeRegistrar();
    
    @Nonnull
    IBloodMagicValueManager getValueManager();
    
    void registerAltarComponent(@Nonnull final IBlockState p0, @Nonnull final String p1);
    
    void unregisterAltarComponent(@Nonnull final IBlockState p0, @Nonnull final String p1);
}
