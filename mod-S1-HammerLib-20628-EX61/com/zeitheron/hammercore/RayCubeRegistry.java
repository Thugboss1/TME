// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore;

import net.minecraft.world.IBlockAccess;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.api.mhb.BlockTraceable;
import java.util.HashMap;
import com.zeitheron.hammercore.api.mhb.ICubeManager;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import net.minecraft.block.Block;
import java.util.Map;
import com.zeitheron.hammercore.api.mhb.IRayCubeGetter;
import com.zeitheron.hammercore.api.mhb.IRayCubeRegistry;

public final class RayCubeRegistry implements IRayCubeRegistry, IRayCubeGetter
{
    public static final RayCubeRegistry instance;
    final Map<Block, Cuboid6[]> cubes;
    final Map<Block, ICubeManager> mgrs;
    
    private RayCubeRegistry() {
        this.cubes = new HashMap<Block, Cuboid6[]>();
        this.mgrs = new HashMap<Block, ICubeManager>();
        Instance.getter = this;
    }
    
    @Override
    public void bindBlockCube6(final BlockTraceable target, final Cuboid6... boxes) {
        this.cubes.put(target, boxes);
    }
    
    @Override
    public Cuboid6[] getBoundCubes6(final BlockTraceable target) {
        return (Cuboid6[])((this.mgrs.get(target) == null) ? ((this.cubes.get(target) != null) ? this.cubes.get(target) : new Cuboid6[0]) : null);
    }
    
    @Override
    public void bindBlockCubeManager(final BlockTraceable target, final ICubeManager manager) {
        this.mgrs.put(target, manager);
    }
    
    @Override
    public ICubeManager getBoundCubeManager(final BlockTraceable target) {
        return this.mgrs.get(target);
    }
    
    public static Cuboid6[] getCuboidsAt(final World world, final BlockPos pos) {
        final BlockTraceable bt = WorldUtil.cast(world.func_180495_p(pos).func_177230_c(), BlockTraceable.class);
        if (bt != null) {
            final ICubeManager mgr = RayCubeRegistry.instance.getBoundCubeManager(bt);
            if (mgr != null) {
                return mgr.getCuboids(world, pos, world.func_180495_p(pos));
            }
            final Cuboid6[] cbs = RayCubeRegistry.instance.getBoundCubes6(bt);
            if (cbs != null) {
                return cbs;
            }
        }
        return new Cuboid6[] { new Cuboid6(world.func_180495_p(pos).func_185900_c((IBlockAccess)world, pos)) };
    }
    
    static {
        instance = new RayCubeRegistry();
    }
}
