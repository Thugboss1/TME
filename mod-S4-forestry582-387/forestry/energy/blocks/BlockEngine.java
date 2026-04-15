// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.blocks;

import com.google.common.collect.ImmutableList;
import forestry.energy.EnergyManager;
import forestry.core.tiles.TileEngine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import forestry.energy.EnergyHelper;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import forestry.core.blocks.BlockBase;

public class BlockEngine extends BlockBase<BlockTypeEngine>
{
    private static final EnumMap<EnumFacing, List<AxisAlignedBB>> boundingBoxesForDirections;
    
    public BlockEngine(final BlockTypeEngine blockType) {
        super(blockType);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    public void func_185477_a(final IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        final EnumFacing orientation = (EnumFacing)state.func_177229_b((IProperty)BlockEngine.FACING);
        final List<AxisAlignedBB> boundingBoxes = BlockEngine.boundingBoxesForDirections.get(orientation);
        if (boundingBoxes == null) {
            return;
        }
        for (final AxisAlignedBB boundingBoxBase : boundingBoxes) {
            final AxisAlignedBB boundingBox = boundingBoxBase.func_72317_d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
            if (entityBox.func_72326_a(boundingBox)) {
                collidingBoxes.add(boundingBox);
            }
        }
    }
    
    @Override
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final EnumFacing orientation = (EnumFacing)blockState.func_177229_b((IProperty)BlockEngine.FACING);
        final List<AxisAlignedBB> boundingBoxes = BlockEngine.boundingBoxesForDirections.get(orientation);
        if (boundingBoxes == null) {
            return super.func_180636_a(blockState, worldIn, pos, start, end);
        }
        RayTraceResult nearestIntersection = null;
        for (final AxisAlignedBB boundingBoxBase : boundingBoxes) {
            final AxisAlignedBB boundingBox = boundingBoxBase.func_72317_d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
            final RayTraceResult intersection = boundingBox.func_72327_a(start, end);
            if (intersection != null && (nearestIntersection == null || intersection.field_72307_f.func_72438_d(start) < nearestIntersection.field_72307_f.func_72438_d(start))) {
                nearestIntersection = intersection;
            }
        }
        if (nearestIntersection != null) {
            final Object hitInfo = nearestIntersection.hitInfo;
            final Entity entityHit = nearestIntersection.field_72308_g;
            nearestIntersection = new RayTraceResult(nearestIntersection.field_72313_a, nearestIntersection.field_72307_f, nearestIntersection.field_178784_b, pos);
            nearestIntersection.hitInfo = hitInfo;
            nearestIntersection.field_72308_g = entityHit;
        }
        return nearestIntersection;
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        return rotate(world, pos) || super.rotateBlock(world, pos, axis);
    }
    
    private static boolean isOrientedAtEnergyReciever(final World world, final BlockPos pos, final EnumFacing orientation) {
        final BlockPos offsetPos = pos.func_177972_a(orientation);
        final TileEntity tile = TileUtil.getTile((IBlockAccess)world, offsetPos);
        return EnergyHelper.isEnergyReceiverOrEngine(orientation.func_176734_d(), tile);
    }
    
    private static boolean rotate(final World world, final BlockPos pos) {
        IBlockState blockState = world.func_180495_p(pos);
        final EnumFacing blockFacing = (EnumFacing)blockState.func_177229_b((IProperty)BlockEngine.FACING);
        for (int i = blockFacing.ordinal() + 1; i <= blockFacing.ordinal() + 6; ++i) {
            final EnumFacing orientation = EnumFacing.values()[i % 6];
            if (isOrientedAtEnergyReciever(world, pos, orientation)) {
                blockState = blockState.func_177226_a((IProperty)BlockEngine.FACING, (Comparable)orientation);
                world.func_175656_a(pos, blockState);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void rotateAfterPlacement(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final EnumFacing orientation = side.func_176734_d();
        if (isOrientedAtEnergyReciever(world, pos, orientation)) {
            IBlockState blockState = world.func_180495_p(pos);
            blockState = blockState.func_177226_a((IProperty)BlockEngine.FACING, (Comparable)orientation);
            world.func_175656_a(pos, blockState);
        }
        else {
            super.rotateAfterPlacement(player, world, pos, side);
            rotate(world, pos);
        }
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final IBlockState blockState = world.func_180495_p(pos);
        final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
        return facing.func_176734_d() == side;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEngine tileEngine = TileUtil.getTile((IBlockAccess)worldIn, pos, TileEngine.class);
        if (tileEngine != null) {
            final EnergyManager energyManager = tileEngine.getEnergyManager();
            return energyManager.calculateRedstone();
        }
        return 0;
    }
    
    static {
        (boundingBoxesForDirections = new EnumMap<EnumFacing, List<AxisAlignedBB>>(EnumFacing.class)).put(EnumFacing.DOWN, (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0), (Object)new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.5, 0.75)));
        BlockEngine.boundingBoxesForDirections.put(EnumFacing.UP, (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0), (Object)new AxisAlignedBB(0.25, 0.5, 0.25, 0.75, 1.0, 0.75)));
        BlockEngine.boundingBoxesForDirections.put(EnumFacing.NORTH, (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 0.0, 0.5, 1.0, 1.0, 1.0), (Object)new AxisAlignedBB(0.25, 0.25, 0.0, 0.75, 0.75, 0.5)));
        BlockEngine.boundingBoxesForDirections.put(EnumFacing.SOUTH, (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.5), (Object)new AxisAlignedBB(0.25, 0.25, 0.5, 0.75, 0.75, 1.0)));
        BlockEngine.boundingBoxesForDirections.put(EnumFacing.WEST, (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.5, 0.0, 0.0, 1.0, 1.0, 1.0), (Object)new AxisAlignedBB(0.0, 0.25, 0.25, 0.5, 0.75, 0.75)));
        BlockEngine.boundingBoxesForDirections.put(EnumFacing.EAST, (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 0.0, 0.0, 0.5, 1.0, 1.0), (Object)new AxisAlignedBB(0.5, 0.25, 0.25, 1.0, 0.75, 0.75)));
    }
}
