// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api;

import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;

public interface IBloodMagicBlacklist
{
    void addTeleposer(@Nonnull final IBlockState p0);
    
    void addTeleposer(@Nonnull final ResourceLocation p0);
    
    void addTransposition(@Nonnull final IBlockState p0);
    
    void addGreenGrove(@Nonnull final IBlockState p0);
    
    void addWellOfSuffering(@Nonnull final ResourceLocation p0);
}
