// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.entity.Entity;
import java.util.Iterator;
import com.google.common.collect.Lists;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemBlock;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.tile.TileInventory;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.soul.IDemonWillGem;
import WayofTime.bloodmagic.soul.IDiscreteDemonWill;
import WayofTime.bloodmagic.tile.TileDemonCrucible;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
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
import net.minecraft.block.Block;

public class BlockDemonCrucible extends Block implements IVariantProvider, IBMBlock
{
    protected static final AxisAlignedBB BODY;
    private static final AxisAlignedBB[] ARMS;
    private static final AxisAlignedBB[] FEET;
    
    public BlockDemonCrucible() {
        super(Material.field_151576_e);
        this.func_149663_c("bloodmagic.demonCrucible");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    private static List<AxisAlignedBB> getCollisionBoxList(final IBlockState state) {
        final ArrayList<AxisAlignedBB> collBox = new ArrayList<AxisAlignedBB>(Arrays.asList(BlockDemonCrucible.ARMS));
        collBox.add(BlockDemonCrucible.BODY);
        collBox.addAll(Arrays.asList(BlockDemonCrucible.FEET));
        return collBox;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockDemonCrucible.BODY;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = player.func_184586_b(hand);
        final TileDemonCrucible crucible = (TileDemonCrucible)world.func_175625_s(pos);
        if (crucible == null || player.func_70093_af()) {
            return false;
        }
        if (!heldItem.func_190926_b() && !(heldItem.func_77973_b() instanceof IDiscreteDemonWill) && !(heldItem.func_77973_b() instanceof IDemonWillGem)) {
            return true;
        }
        Utils.insertItemToTile(crucible, player);
        world.func_184138_a(pos, state, state, 3);
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileDemonCrucible tile = (TileDemonCrucible)world.func_175625_s(blockPos);
        if (tile != null) {
            tile.dropItems();
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileDemonCrucible();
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
        BODY = new AxisAlignedBB(0.125, 0.4375, 0.125, 0.875, 0.9375, 0.875);
        ARMS = new AxisAlignedBB[] { new AxisAlignedBB(0.3125, 0.8125, 0.0, 0.6875, 1.5625, 0.125), new AxisAlignedBB(0.875, 0.8125, 0.3125, 1.0, 1.5625, 0.6875), new AxisAlignedBB(0.3125, 0.8125, 0.875, 0.6875, 1.5625, 1.0), new AxisAlignedBB(0.0, 0.8125, 0.3125, 0.125, 1.5625, 0.6875) };
        FEET = new AxisAlignedBB[] { new AxisAlignedBB(0.625, 0.0, 0.125, 0.875, 0.4375, 0.375), new AxisAlignedBB(0.625, 0.0, 0.625, 0.875, 0.4375, 0.875), new AxisAlignedBB(0.125, 0.0, 0.625, 0.375, 0.4375, 0.875), new AxisAlignedBB(0.125, 0.0, 0.125, 0.375, 0.4375, 0.375) };
    }
}
