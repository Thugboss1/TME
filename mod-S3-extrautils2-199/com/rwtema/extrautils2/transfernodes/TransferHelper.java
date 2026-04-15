// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import java.util.Iterator;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class TransferHelper
{
    public static boolean isInputtingPipe(final IBlockAccess world, final BlockPos pos, final EnumFacing dir) {
        final IPipe pipe = getPipe(world, pos);
        return pipe != null && pipe.canInput(world, pos, dir);
    }
    
    @Nullable
    public static IPipe getPipe(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IPipe) {
            return (IPipe)tileEntity;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (block instanceof IPipe) {
            return (IPipe)block;
        }
        return null;
    }
    
    public static boolean isOutputtingPipe(final IBlockAccess world, final BlockPos pos, final EnumFacing dir) {
        final IPipe pipe = getPipe(world, pos);
        return pipe != null && pipe.canOutput(world, pos, dir, null);
    }
    
    public static boolean hasValidCapability(final IBlockAccess world, final BlockPos pos, final EnumFacing dir) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        return tileEntity != null && hasValidCapability((ICapabilityProvider)tileEntity, dir);
    }
    
    public static boolean hasValidCapability(final ICapabilityProvider tileEntity, final EnumFacing dir) {
        for (final CapGetter<?> capability : CapGetter.caps) {
            if (capability.hasInterface(tileEntity, dir)) {
                return true;
            }
        }
        return false;
    }
}
