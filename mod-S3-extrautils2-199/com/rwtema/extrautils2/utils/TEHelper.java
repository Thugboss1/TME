// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class TEHelper
{
    public static <K extends TileEntity> List<K> get(final World world, final BlockPos pos, final int range, final Predicate<TileEntity> predicate) {
        final int x_min = pos.func_177958_n() - range;
        final int x_max = pos.func_177958_n() + range;
        final int z_min = pos.func_177952_p() - range;
        final int z_max = pos.func_177952_p() + range;
        final int y_min = pos.func_177956_o() - range;
        final int y_max = pos.func_177956_o() + range;
        final ImmutableList.Builder<K> builder = (ImmutableList.Builder<K>)ImmutableList.builder();
        for (int x = x_min >> 4; x <= x_max >> 4; ++x) {
            for (int z = z_min >> 4; z <= z_max >> 4; ++z) {
                final Chunk chunk = world.func_72964_e(x, z);
                for (final Map.Entry<BlockPos, TileEntity> entry : chunk.func_177434_r().entrySet()) {
                    final BlockPos key = entry.getKey();
                    if (key.func_177958_n() >= x_min && key.func_177952_p() >= z_min && key.func_177956_o() >= y_min && key.func_177958_n() <= x_max && key.func_177956_o() <= y_max && key.func_177952_p() <= z_max) {
                        final TileEntity value = entry.getValue();
                        if (!predicate.test(value)) {
                            continue;
                        }
                        builder.add((Object)value);
                    }
                }
            }
        }
        return (List<K>)builder.build();
    }
}
