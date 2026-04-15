// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import com.google.common.collect.Lists;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import WayofTime.bloodmagic.tile.TileDemonPylon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockContainer;

public class BlockDemonPylon extends BlockContainer implements IBMBlock, IVariantProvider
{
    protected static final AxisAlignedBB BODY;
    private static final AxisAlignedBB[] FEET;
    private static final AxisAlignedBB[] ARMS;
    
    public BlockDemonPylon() {
        super(Material.field_151576_e);
        this.func_149663_c("bloodmagic.demonPylon");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    private static List<AxisAlignedBB> getCollisionBoxList(final IBlockState state) {
        final ArrayList<AxisAlignedBB> collBox = new ArrayList<AxisAlignedBB>(Arrays.asList(BlockDemonPylon.ARMS));
        collBox.add(BlockDemonPylon.BODY);
        collBox.addAll(Arrays.asList(BlockDemonPylon.FEET));
        return collBox;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockDemonPylon.BODY;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return new TileDemonPylon();
    }
    
    public ItemBlock getItem() {
        return new ItemBlock((Block)this);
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
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean bool) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        for (final AxisAlignedBB axisalignedbb : getCollisionBoxList(state)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, axisalignedbb);
        }
    }
    
    static {
        BODY = new AxisAlignedBB(0.125, 0.4375, 0.125, 0.875, 1.25, 0.875);
        FEET = new AxisAlignedBB[] { new AxisAlignedBB(0.625, 0.0, 0.125, 0.875, 0.4375, 0.375), new AxisAlignedBB(0.625, 0.0, 0.625, 0.875, 0.4375, 0.875), new AxisAlignedBB(0.125, 0.0, 0.625, 0.375, 0.4375, 0.875), new AxisAlignedBB(0.125, 0.0, 0.125, 0.375, 0.4375, 0.375) };
        ARMS = new AxisAlignedBB[0];
    }
}
