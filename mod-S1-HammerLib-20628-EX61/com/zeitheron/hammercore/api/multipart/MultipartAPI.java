// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.internal.init.BlocksHC;
import net.minecraft.world.World;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.hammercore.internal.blocks.multipart.TileMultipart;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public final class MultipartAPI
{
    private MultipartAPI() {
    }
    
    public static TileMultipart getMultipart(final IBlockAccess world, final BlockPos pos) {
        if (world != null && pos != null) {
            return Cast.cast(world.func_175625_s(pos), TileMultipart.class);
        }
        return null;
    }
    
    public static TileMultipart getOrPlaceMultipart(final World world, final BlockPos pos) {
        if (world != null && pos != null && world.func_175667_e(pos)) {
            TileMultipart tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
            final boolean replaceable = world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos);
            if (tmp == null && replaceable) {
                world.func_180501_a(pos, BlocksHC.MULTIPART.func_176223_P(), 11);
            }
            else if (!replaceable) {
                return tmp;
            }
            tmp = Cast.cast(world.func_175625_s(pos), TileMultipart.class);
            if (tmp == null) {
                world.func_175690_a(pos, (TileEntity)(tmp = new TileMultipart()));
            }
            return tmp;
        }
        return null;
    }
}
