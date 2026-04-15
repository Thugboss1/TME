// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.common.Optional;
import team.chisel.ctm.api.IFacade;

@Optional.Interface(iface = "team.chisel.ctm.api.IFacade", modid = "ctm-api")
public interface IAEFacade extends IFacade
{
    IBlockState getFacadeState(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
    @Nonnull
    @Optional.Method(modid = "ctm-api")
    default IBlockState getFacade(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nullable final EnumFacing side, @Nonnull final BlockPos connection) {
        return this.getFacadeState(world, pos, side);
    }
    
    @Nonnull
    @Optional.Method(modid = "ctm-api")
    default IBlockState getFacade(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nullable final EnumFacing side) {
        return this.getFacadeState(world, pos, side);
    }
}
