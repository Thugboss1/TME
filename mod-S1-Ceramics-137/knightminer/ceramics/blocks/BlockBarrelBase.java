// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import java.util.Iterator;
import com.google.common.collect.Lists;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.Block;

public class BlockBarrelBase extends Block
{
    public static PropertyBool EXTENSION;
    protected static final AxisAlignedBB AABB_BASE;
    protected static final AxisAlignedBB AABB_WALL_NORTH;
    protected static final AxisAlignedBB AABB_WALL_SOUTH;
    protected static final AxisAlignedBB AABB_WALL_EAST;
    protected static final AxisAlignedBB AABB_WALL_WEST;
    protected static final AxisAlignedBB BOUNDS;
    protected static final AxisAlignedBB[] EXTENSION_BOUNDS;
    
    public BlockBarrelBase(final Material material) {
        super(material);
    }
    
    public boolean isExtension(final IBlockState state) {
        return (boolean)state.func_177229_b((IProperty)BlockBarrelBase.EXTENSION);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.DOWN && !this.isExtension(state)) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entity, final boolean p_185477_7_) {
        if (!this.isExtension(state)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, BlockBarrelBase.AABB_BASE);
        }
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockBarrelBase.AABB_WALL_WEST);
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockBarrelBase.AABB_WALL_NORTH);
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockBarrelBase.AABB_WALL_EAST);
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockBarrelBase.AABB_WALL_SOUTH);
    }
    
    @Deprecated
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockBarrelBase.BOUNDS;
    }
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBarrelBase.BOUNDS;
    }
    
    @Deprecated
    public RayTraceResult func_180636_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final Vec3d start, @Nonnull final Vec3d end) {
        if (!this.isExtension(state)) {
            return super.func_180636_a(state, world, pos, start, end);
        }
        final List<RayTraceResult> list = Lists.newArrayList();
        for (final AxisAlignedBB axisalignedbb : BlockBarrelBase.EXTENSION_BOUNDS) {
            list.add(this.func_185503_a(pos, start, end, axisalignedbb));
        }
        RayTraceResult raytraceresult1 = null;
        double d1 = 0.0;
        for (final RayTraceResult raytraceresult2 : list) {
            if (raytraceresult2 != null) {
                final double d2 = raytraceresult2.field_72307_f.func_72436_e(end);
                if (d2 <= d1) {
                    continue;
                }
                raytraceresult1 = raytraceresult2;
                d1 = d2;
            }
        }
        return raytraceresult1;
    }
    
    static {
        BlockBarrelBase.EXTENSION = PropertyBool.func_177716_a("extension");
        AABB_BASE = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.0625, 0.875);
        AABB_WALL_NORTH = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.125);
        AABB_WALL_SOUTH = new AxisAlignedBB(0.0625, 0.0, 0.875, 0.9375, 1.0, 0.9375);
        AABB_WALL_EAST = new AxisAlignedBB(0.875, 0.0, 0.0625, 0.9375, 1.0, 0.9375);
        AABB_WALL_WEST = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.125, 1.0, 0.9375);
        BOUNDS = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375);
        EXTENSION_BOUNDS = new AxisAlignedBB[] { BlockBarrelBase.AABB_WALL_NORTH, BlockBarrelBase.AABB_WALL_SOUTH, BlockBarrelBase.AABB_WALL_EAST, BlockBarrelBase.AABB_WALL_WEST };
    }
}
