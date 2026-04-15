// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.mhb;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;

public interface IRayCubeGetter
{
    default IRayCubeGetter instance() {
        return Instance.getter;
    }
    
    Cuboid6[] getBoundCubes6(final BlockTraceable p0);
    
    ICubeManager getBoundCubeManager(final BlockTraceable p0);
    
    @Nullable
    default Cuboid6[] getCuboids(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final BlockTraceable block = WorldUtil.cast(state.func_177230_c(), BlockTraceable.class);
        if (block == null) {
            return null;
        }
        final ICubeManager mgr = this.getBoundCubeManager(block);
        if (mgr != null) {
            return mgr.getCuboids(world, pos, state);
        }
        return this.getBoundCubes6(block);
    }
    
    public static class Instance
    {
        public static IRayCubeGetter getter;
    }
}
