// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.base;

import net.minecraft.block.BlockHorizontal;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import org.apache.commons.lang3.ArrayUtils;
import com.google.common.collect.Lists;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.util.IStringSerializable;

public class BlockEnumStairs<E extends Enum<E> & IStringSerializable> extends BlockEnum<E>
{
    public static final PropertyDirection FACING;
    protected static final AxisAlignedBB AABB_SLAB_TOP;
    protected static final AxisAlignedBB AABB_QTR_TOP_WEST;
    protected static final AxisAlignedBB AABB_QTR_TOP_EAST;
    protected static final AxisAlignedBB AABB_QTR_TOP_NORTH;
    protected static final AxisAlignedBB AABB_QTR_TOP_SOUTH;
    protected static final AxisAlignedBB AABB_OCT_TOP_NW;
    protected static final AxisAlignedBB AABB_OCT_TOP_NE;
    protected static final AxisAlignedBB AABB_OCT_TOP_SW;
    protected static final AxisAlignedBB AABB_OCT_TOP_SE;
    protected static final AxisAlignedBB AABB_SLAB_BOTTOM;
    protected static final AxisAlignedBB AABB_QTR_BOT_WEST;
    protected static final AxisAlignedBB AABB_QTR_BOT_EAST;
    protected static final AxisAlignedBB AABB_QTR_BOT_NORTH;
    protected static final AxisAlignedBB AABB_QTR_BOT_SOUTH;
    protected static final AxisAlignedBB AABB_OCT_BOT_NW;
    protected static final AxisAlignedBB AABB_OCT_BOT_NE;
    protected static final AxisAlignedBB AABB_OCT_BOT_SW;
    protected static final AxisAlignedBB AABB_OCT_BOT_SE;
    
    public BlockEnumStairs(final Material material, final Class<E> enumClass, final String propName) {
        super(material, enumClass, propName);
    }
    
    public BlockEnumStairs(final Material material, final Class<E> enumClass) {
        this(material, enumClass, "type");
    }
    
    @Override
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.getProperty(), (IProperty)BlockEnumStairs.FACING, (IProperty)BlockStairs.field_176308_b, (IProperty)BlockStairs.field_176310_M }).build();
    }
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean bool) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        for (final AxisAlignedBB axisalignedbb : getCollisionBoxList(state)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, axisalignedbb);
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        IBlockState state = super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
        state = state.func_177226_a((IProperty)BlockEnumStairs.FACING, (Comparable)placer.func_174811_aO()).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.STRAIGHT);
        return (facing != EnumFacing.DOWN && (facing == EnumFacing.UP || hitY <= 0.5)) ? state.func_177226_a((IProperty)BlockStairs.field_176308_b, (Comparable)BlockStairs.EnumHalf.BOTTOM) : state.func_177226_a((IProperty)BlockStairs.field_176308_b, (Comparable)BlockStairs.EnumHalf.TOP);
    }
    
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final List<RayTraceResult> list = Lists.newArrayList();
        for (final AxisAlignedBB axisalignedbb : getCollisionBoxList(this.func_176221_a(blockState, (IBlockAccess)worldIn, pos))) {
            list.add(this.func_185503_a(pos, start, end, axisalignedbb));
        }
        RayTraceResult rayTrace = null;
        double d1 = 0.0;
        for (final RayTraceResult raytraceresult : list) {
            if (raytraceresult != null) {
                final double d2 = raytraceresult.field_72307_f.func_72436_e(end);
                if (d2 <= d1) {
                    continue;
                }
                rayTrace = raytraceresult;
                d1 = d2;
            }
        }
        return rayTrace;
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockStairs.field_176308_b, (Comparable)(((meta & 0x8) > 0) ? BlockStairs.EnumHalf.TOP : BlockStairs.EnumHalf.BOTTOM));
        state = state.func_177226_a((IProperty)BlockEnumStairs.FACING, (Comparable)EnumFacing.func_82600_a(5 - (meta & 0x6) / 2)).func_177226_a((IProperty)this.getProperty(), (Comparable)this.getTypes()[meta % 2]);
        return state;
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        if (state.func_177229_b((IProperty)BlockStairs.field_176308_b) == BlockStairs.EnumHalf.TOP) {
            i |= 0x4;
        }
        i |= 5 - ((EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING)).func_176745_a();
        return i * 2 + ArrayUtils.indexOf(this.getTypes(), (Object)state.func_177229_b((IProperty)this.getProperty()));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return state.func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)getStairsShape(state, worldIn, pos));
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)BlockEnumStairs.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING);
        final BlockStairs.EnumShape stairShape = (BlockStairs.EnumShape)state.func_177229_b((IProperty)BlockStairs.field_176310_M);
        Label_0350: {
            switch (mirrorIn) {
                case LEFT_RIGHT: {
                    if (facing.func_176740_k() != EnumFacing.Axis.Z) {
                        break;
                    }
                    switch (stairShape) {
                        case OUTER_LEFT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.OUTER_RIGHT);
                        }
                        case OUTER_RIGHT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.OUTER_LEFT);
                        }
                        case INNER_RIGHT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.INNER_LEFT);
                        }
                        case INNER_LEFT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.INNER_RIGHT);
                        }
                        default: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180);
                        }
                    }
                    break;
                }
                case FRONT_BACK: {
                    if (facing.func_176740_k() != EnumFacing.Axis.X) {
                        break;
                    }
                    switch (stairShape) {
                        case OUTER_LEFT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.OUTER_RIGHT);
                        }
                        case OUTER_RIGHT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.OUTER_LEFT);
                        }
                        case INNER_RIGHT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.INNER_RIGHT);
                        }
                        case INNER_LEFT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180).func_177226_a((IProperty)BlockStairs.field_176310_M, (Comparable)BlockStairs.EnumShape.INNER_LEFT);
                        }
                        case STRAIGHT: {
                            return state.func_185907_a(Rotation.CLOCKWISE_180);
                        }
                        default: {
                            break Label_0350;
                        }
                    }
                    break;
                }
            }
        }
        return super.func_185471_a(state, mirrorIn);
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return super.func_176201_c(state);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    public boolean doesSideBlockRendering(IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (ForgeModContainer.disableStairSlabCulling) {
            return super.doesSideBlockRendering(state, world, pos, face);
        }
        if (state.func_185914_p()) {
            return true;
        }
        state = this.func_176221_a(state, world, pos);
        final BlockStairs.EnumHalf half = (BlockStairs.EnumHalf)state.func_177229_b((IProperty)BlockStairs.field_176308_b);
        final EnumFacing side = (EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING);
        final BlockStairs.EnumShape shape = (BlockStairs.EnumShape)state.func_177229_b((IProperty)BlockStairs.field_176310_M);
        if (face == EnumFacing.UP) {
            return half == BlockStairs.EnumHalf.TOP;
        }
        if (face == EnumFacing.DOWN) {
            return half == BlockStairs.EnumHalf.BOTTOM;
        }
        return shape != BlockStairs.EnumShape.OUTER_LEFT && shape != BlockStairs.EnumShape.OUTER_RIGHT && (face == side || (shape == BlockStairs.EnumShape.INNER_LEFT && face.func_176746_e() == side) || (shape == BlockStairs.EnumShape.INNER_RIGHT && face.func_176735_f() == side));
    }
    
    private static List<AxisAlignedBB> getCollisionBoxList(final IBlockState state) {
        final List<AxisAlignedBB> list = Lists.newArrayList();
        final boolean flag = state.func_177229_b((IProperty)BlockStairs.field_176308_b) == BlockStairs.EnumHalf.TOP;
        list.add(flag ? BlockEnumStairs.AABB_SLAB_TOP : BlockEnumStairs.AABB_SLAB_BOTTOM);
        final BlockStairs.EnumShape stairShape = (BlockStairs.EnumShape)state.func_177229_b((IProperty)BlockStairs.field_176310_M);
        if (stairShape == BlockStairs.EnumShape.STRAIGHT || stairShape == BlockStairs.EnumShape.INNER_LEFT || stairShape == BlockStairs.EnumShape.INNER_RIGHT) {
            list.add(getCollQuarterBlock(state));
        }
        if (stairShape != BlockStairs.EnumShape.STRAIGHT) {
            list.add(getCollEighthBlock(state));
        }
        return list;
    }
    
    private static AxisAlignedBB getCollQuarterBlock(final IBlockState state) {
        final boolean flag = state.func_177229_b((IProperty)BlockStairs.field_176308_b) == BlockStairs.EnumHalf.TOP;
        switch ((EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING)) {
            default: {
                return flag ? BlockEnumStairs.AABB_QTR_BOT_NORTH : BlockEnumStairs.AABB_QTR_TOP_NORTH;
            }
            case SOUTH: {
                return flag ? BlockEnumStairs.AABB_QTR_BOT_SOUTH : BlockEnumStairs.AABB_QTR_TOP_SOUTH;
            }
            case WEST: {
                return flag ? BlockEnumStairs.AABB_QTR_BOT_WEST : BlockEnumStairs.AABB_QTR_TOP_WEST;
            }
            case EAST: {
                return flag ? BlockEnumStairs.AABB_QTR_BOT_EAST : BlockEnumStairs.AABB_QTR_TOP_EAST;
            }
        }
    }
    
    private static AxisAlignedBB getCollEighthBlock(final IBlockState state) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING);
        EnumFacing newFacing = null;
        switch ((BlockStairs.EnumShape)state.func_177229_b((IProperty)BlockStairs.field_176310_M)) {
            default: {
                newFacing = facing;
                break;
            }
            case OUTER_RIGHT: {
                newFacing = facing.func_176746_e();
                break;
            }
            case INNER_RIGHT: {
                newFacing = facing.func_176734_d();
                break;
            }
            case INNER_LEFT: {
                newFacing = facing.func_176735_f();
                break;
            }
        }
        final boolean isTop = state.func_177229_b((IProperty)BlockStairs.field_176308_b) == BlockStairs.EnumHalf.TOP;
        switch (newFacing) {
            default: {
                return isTop ? BlockEnumStairs.AABB_OCT_BOT_NW : BlockEnumStairs.AABB_OCT_TOP_NW;
            }
            case SOUTH: {
                return isTop ? BlockEnumStairs.AABB_OCT_BOT_SE : BlockEnumStairs.AABB_OCT_TOP_SE;
            }
            case WEST: {
                return isTop ? BlockEnumStairs.AABB_OCT_BOT_SW : BlockEnumStairs.AABB_OCT_TOP_SW;
            }
            case EAST: {
                return isTop ? BlockEnumStairs.AABB_OCT_BOT_NE : BlockEnumStairs.AABB_OCT_TOP_NE;
            }
        }
    }
    
    private static BlockStairs.EnumShape getStairsShape(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING);
        final IBlockState offsetState = world.func_180495_p(pos.func_177972_a(facing));
        if (isBlockStairs(offsetState) && state.func_177229_b((IProperty)BlockStairs.field_176308_b) == offsetState.func_177229_b((IProperty)BlockStairs.field_176308_b)) {
            final EnumFacing offsetFacing = (EnumFacing)offsetState.func_177229_b((IProperty)BlockEnumStairs.FACING);
            if (offsetFacing.func_176740_k() != ((EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING)).func_176740_k() && isDifferentStairs(state, world, pos, offsetFacing.func_176734_d())) {
                if (offsetFacing == facing.func_176735_f()) {
                    return BlockStairs.EnumShape.OUTER_LEFT;
                }
                return BlockStairs.EnumShape.OUTER_RIGHT;
            }
        }
        final IBlockState oppositeOffsetState = world.func_180495_p(pos.func_177972_a(facing.func_176734_d()));
        if (isBlockStairs(oppositeOffsetState) && state.func_177229_b((IProperty)BlockStairs.field_176308_b) == oppositeOffsetState.func_177229_b((IProperty)BlockStairs.field_176308_b)) {
            final EnumFacing oppositeOffsetFacing = (EnumFacing)oppositeOffsetState.func_177229_b((IProperty)BlockEnumStairs.FACING);
            if (oppositeOffsetFacing.func_176740_k() != ((EnumFacing)state.func_177229_b((IProperty)BlockEnumStairs.FACING)).func_176740_k() && isDifferentStairs(state, world, pos, oppositeOffsetFacing)) {
                if (oppositeOffsetFacing == facing.func_176735_f()) {
                    return BlockStairs.EnumShape.INNER_LEFT;
                }
                return BlockStairs.EnumShape.INNER_RIGHT;
            }
        }
        return BlockStairs.EnumShape.STRAIGHT;
    }
    
    private static boolean isDifferentStairs(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final IBlockState offsetState = world.func_180495_p(pos.func_177972_a(facing));
        return !isBlockStairs(offsetState) || offsetState.func_177229_b((IProperty)BlockEnumStairs.FACING) != state.func_177229_b((IProperty)BlockEnumStairs.FACING) || offsetState.func_177229_b((IProperty)BlockStairs.field_176308_b) != state.func_177229_b((IProperty)BlockStairs.field_176308_b);
    }
    
    public static boolean isBlockStairs(final IBlockState state) {
        return state.func_177230_c() instanceof BlockStairs || state.func_177230_c() instanceof BlockEnumStairs;
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        AABB_SLAB_TOP = new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0);
        AABB_QTR_TOP_WEST = new AxisAlignedBB(0.0, 0.5, 0.0, 0.5, 1.0, 1.0);
        AABB_QTR_TOP_EAST = new AxisAlignedBB(0.5, 0.5, 0.0, 1.0, 1.0, 1.0);
        AABB_QTR_TOP_NORTH = new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 0.5);
        AABB_QTR_TOP_SOUTH = new AxisAlignedBB(0.0, 0.5, 0.5, 1.0, 1.0, 1.0);
        AABB_OCT_TOP_NW = new AxisAlignedBB(0.0, 0.5, 0.0, 0.5, 1.0, 0.5);
        AABB_OCT_TOP_NE = new AxisAlignedBB(0.5, 0.5, 0.0, 1.0, 1.0, 0.5);
        AABB_OCT_TOP_SW = new AxisAlignedBB(0.0, 0.5, 0.5, 0.5, 1.0, 1.0);
        AABB_OCT_TOP_SE = new AxisAlignedBB(0.5, 0.5, 0.5, 1.0, 1.0, 1.0);
        AABB_SLAB_BOTTOM = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        AABB_QTR_BOT_WEST = new AxisAlignedBB(0.0, 0.0, 0.0, 0.5, 0.5, 1.0);
        AABB_QTR_BOT_EAST = new AxisAlignedBB(0.5, 0.0, 0.0, 1.0, 0.5, 1.0);
        AABB_QTR_BOT_NORTH = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 0.5);
        AABB_QTR_BOT_SOUTH = new AxisAlignedBB(0.0, 0.0, 0.5, 1.0, 0.5, 1.0);
        AABB_OCT_BOT_NW = new AxisAlignedBB(0.0, 0.0, 0.0, 0.5, 0.5, 0.5);
        AABB_OCT_BOT_NE = new AxisAlignedBB(0.5, 0.0, 0.0, 1.0, 0.5, 0.5);
        AABB_OCT_BOT_SW = new AxisAlignedBB(0.0, 0.0, 0.5, 0.5, 0.5, 1.0);
        AABB_OCT_BOT_SE = new AxisAlignedBB(0.5, 0.0, 0.5, 1.0, 0.5, 1.0);
    }
}
