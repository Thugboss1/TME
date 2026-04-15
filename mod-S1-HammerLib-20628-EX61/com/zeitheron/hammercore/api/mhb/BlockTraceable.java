// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.mhb;

import com.zeitheron.hammercore.raytracer.IndexedCuboid6;
import java.util.LinkedList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import java.util.List;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.zeitheron.hammercore.RayCubeRegistry;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.raytracer.RayTracer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;

public abstract class BlockTraceable extends Block
{
    public static EnumFacing current_face;
    protected final RayTracer RayTracer;
    private boolean exited;
    
    public BlockTraceable(final Material material) {
        super(material);
        this.RayTracer = new RayTracer();
        this.exited = true;
    }
    
    public BlockTraceable(final Material material, final MapColor mapColor) {
        super(material, mapColor);
        this.RayTracer = new RayTracer();
        this.exited = true;
    }
    
    public AxisAlignedBB getFullBoundingBox(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockTraceable.field_185505_j;
    }
    
    public boolean includeAllHitboxes(final World world, final BlockPos pos, final IBlockState state) {
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.getFullBoundingBox(world, pos, state);
    }
    
    public boolean onBoxActivated(final int boxID, final Cuboid6 box, final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public boolean canSeeCouboid(final World w, final BlockPos p, final int boxID, final Cuboid6 box, final Vector3 start, final Vector3 end) {
        return this.RayTracer.rayTraceCuboid(start, end, box);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final RayTraceResult hit = com.zeitheron.hammercore.raytracer.RayTracer.retraceBlock(worldIn, playerIn, pos);
        final int boxID = (hit != null) ? Math.max(0, hit.subHit) : 0;
        final Cuboid6[] boxes = this.getCurrentCuboids(worldIn, pos);
        final Cuboid6 box = (boxes != null && boxes.length > 0) ? boxes[(hit != null) ? Math.max(0, Math.min(hit.subHit, boxes.length - 1)) : 0] : null;
        return this.onBoxActivated(boxID, box, worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    public Cuboid6[] getCurrentCuboids(final World world, final BlockPos pos) {
        final Cuboid6[] boxes = RayCubeRegistry.getCuboidsAt(world, pos);
        return (Cuboid6[])((boxes == null || boxes.length == 0) ? null : boxes);
    }
    
    public final AxisAlignedBB func_180640_a(final IBlockState s, final World w, final BlockPos p) {
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            return this.selectAxis(s, w, p, HammerCore.renderProxy.getClientPlayer());
        }
        return BlockTraceable.field_185505_j;
    }
    
    protected final AxisAlignedBB selectAxis(final IBlockState s, final World w, final BlockPos p, final EntityPlayer player) {
        if (player == null) {
            return this.getFullBoundingBox((IBlockAccess)w, p, s);
        }
        final RayTraceResult hit = com.zeitheron.hammercore.raytracer.RayTracer.retraceBlock(w, player, p);
        AxisAlignedBB aabb = this.getFullBoundingBox((IBlockAccess)w, p, s);
        final Cuboid6[] boxes = this.getCurrentCuboids(w, p);
        if (hit != null && boxes != null && hit.subHit >= 0 && hit.subHit < boxes.length) {
            BlockTraceable.current_face = hit.field_178784_b;
            aabb = new AxisAlignedBB(boxes[hit.subHit].min.x + p.func_177958_n(), boxes[hit.subHit].min.y + p.func_177956_o(), boxes[hit.subHit].min.z + p.func_177952_p(), boxes[hit.subHit].max.x + p.func_177958_n(), boxes[hit.subHit].max.y + p.func_177956_o(), boxes[hit.subHit].max.z + p.func_177952_p());
        }
        return aabb;
    }
    
    public void func_185477_a(final IBlockState s, final World w, final BlockPos p, final AxisAlignedBB aabb, final List<AxisAlignedBB> l, final Entity ent, final boolean wut) {
        if (!this.includeAllHitboxes(w, p, s)) {
            super.func_185477_a(s, w, p, aabb, (List)l, ent, wut);
            return;
        }
        final Cuboid6[] boxes = this.getCurrentCuboids(w, p);
        if (boxes != null) {
            for (final Cuboid6 c : boxes) {
                func_185492_a(p, aabb, (List)l, c.aabb());
            }
        }
    }
    
    public final RayTraceResult func_180636_a(final IBlockState s, final World world, final BlockPos p, final Vec3d start, final Vec3d end) {
        this.exited = false;
        final List<IndexedCuboid6> cuboids = new LinkedList<IndexedCuboid6>();
        final Cuboid6[] cbs = this.getCurrentCuboids(world, p);
        if (cbs == null) {
            return super.func_180636_a(s, world, p, start, end);
        }
        if (cbs != null) {
            for (int i = 0; i < cbs.length; ++i) {
                final Cuboid6 c = cbs[i];
                final Cuboid6 cc = new Cuboid6(c.aabb().field_72340_a + p.func_177958_n(), c.aabb().field_72338_b + p.func_177956_o(), c.aabb().field_72339_c + p.func_177952_p(), c.aabb().field_72336_d + p.func_177958_n(), c.aabb().field_72337_e + p.func_177956_o(), c.aabb().field_72334_f + p.func_177952_p());
                if (this.canSeeCouboid(world, p, i, cc, new Vector3(start), new Vector3(end))) {
                    cuboids.add(new IndexedCuboid6(i, c));
                }
            }
        }
        this.exited = true;
        return com.zeitheron.hammercore.raytracer.RayTracer.rayTraceCuboidsClosest(new Vector3(start), new Vector3(end), p, cuboids);
    }
    
    public Cuboid6 getCuboidFromPlayer(final EntityPlayer player, final BlockPos pos) {
        final RayTraceResult hit = com.zeitheron.hammercore.raytracer.RayTracer.retraceBlock(player.field_70170_p, player, pos);
        final Cuboid6[] cubes = this.getCurrentCuboids(player.func_130014_f_(), pos);
        return (hit != null && cubes != null && hit.subHit >= 0 && hit.subHit < cubes.length) ? cubes[hit.subHit] : null;
    }
    
    public Cuboid6 getCuboidFromRTR(final World world, final RayTraceResult hit) {
        final BlockPos pos = (hit == null) ? null : hit.func_178782_a();
        if (pos == null) {
            return null;
        }
        final Cuboid6[] cubes = this.getCurrentCuboids(world, pos);
        return (hit != null && cubes != null && hit.subHit >= 0 && hit.subHit < cubes.length) ? cubes[hit.subHit] : null;
    }
    
    static {
        BlockTraceable.current_face = EnumFacing.DOWN;
    }
}
