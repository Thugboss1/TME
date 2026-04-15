// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class TileUtil
{
    @Nullable
    public static <T> T getTile(final IBlockAccess world, final BlockPos pos, final Class<T> tileClass) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileClass.isInstance(tileEntity)) {
            return tileClass.cast(tileEntity);
        }
        return null;
    }
    
    public static <T> void actOnTile(final IBlockAccess world, final BlockPos pos, final Class<T> tileClass, final ITileAction<T> tileAction) {
        final T tile = getTile(world, pos, tileClass);
        if (tile != null) {
            tileAction.actOnTile(tile);
        }
    }
    
    @Nullable
    public static <T> T getCapability(final World world, final BlockPos pos, final Capability<T> capability, final EnumFacing facing) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity != null && tileEntity.hasCapability((Capability)capability, facing)) {
            return (T)tileEntity.getCapability((Capability)capability, facing);
        }
        return null;
    }
    
    public interface ITileAction<T>
    {
        void actOnTile(final T p0);
    }
}
