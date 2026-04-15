// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePortalClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorReceptacle;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePortal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class Portal extends BlockBCore implements ITileEntityProvider
{
    public static final PropertyEnum<EnumFacing.Axis> AXIS;
    public static final PropertyBool DRAW_UP;
    public static final PropertyBool DRAW_DOWN;
    public static final PropertyBool DRAW_EAST;
    public static final PropertyBool DRAW_WEST;
    public static final PropertyBool VISIBLE;
    
    public Portal() {
        this.func_149711_c(Float.MAX_VALUE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)Portal.AXIS, (Comparable)EnumFacing.Axis.X).func_177226_a((IProperty)Portal.DRAW_UP, (Comparable)true).func_177226_a((IProperty)Portal.DRAW_DOWN, (Comparable)true).func_177226_a((IProperty)Portal.DRAW_EAST, (Comparable)true).func_177226_a((IProperty)Portal.DRAW_WEST, (Comparable)true).func_177226_a((IProperty)Portal.VISIBLE, (Comparable)true));
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (state.func_177229_b((IProperty)Portal.AXIS) == EnumFacing.Axis.X) ? 0 : ((state.func_177229_b((IProperty)Portal.AXIS) == EnumFacing.Axis.Y) ? 1 : 2);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)Portal.AXIS, (Comparable)((meta == 0) ? EnumFacing.Axis.X : ((meta == 1) ? EnumFacing.Axis.Y : EnumFacing.Axis.Z)));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)Portal.AXIS, (IProperty)Portal.DRAW_UP, (IProperty)Portal.DRAW_DOWN, (IProperty)Portal.DRAW_EAST, (IProperty)Portal.DRAW_WEST, (IProperty)Portal.VISIBLE });
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final EnumFacing.Axis axix = (EnumFacing.Axis)state.func_177229_b((IProperty)Portal.AXIS);
        final IBlockState north = world.func_180495_p(pos.func_177982_a(0, 0, -1));
        final IBlockState south = world.func_180495_p(pos.func_177982_a(0, 0, 1));
        final IBlockState east = world.func_180495_p(pos.func_177982_a(1, 0, 0));
        final IBlockState west = world.func_180495_p(pos.func_177982_a(-1, 0, 0));
        final IBlockState up = world.func_180495_p(pos.func_177982_a(0, 1, 0));
        final IBlockState down = world.func_180495_p(pos.func_177982_a(0, -1, 0));
        boolean visible = true;
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePortal) {
            final TileDislocatorReceptacle receptacle = ((TilePortal)tile).getMaster();
            visible = (receptacle == null || receptacle.hiddenTime == 0);
            ((TilePortal)tile).disabled = !visible;
        }
        state = state.func_177226_a((IProperty)Portal.VISIBLE, (Comparable)visible);
        switch (axix) {
            case X: {
                return state.func_177226_a((IProperty)Portal.DRAW_UP, (Comparable)(up.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_DOWN, (Comparable)(down.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_EAST, (Comparable)(south.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_WEST, (Comparable)(north.func_177230_c() != this));
            }
            case Y: {
                return state.func_177226_a((IProperty)Portal.DRAW_UP, (Comparable)(south.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_DOWN, (Comparable)(north.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_EAST, (Comparable)(east.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_WEST, (Comparable)(west.func_177230_c() != this));
            }
            case Z: {
                return state.func_177226_a((IProperty)Portal.DRAW_UP, (Comparable)(up.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_DOWN, (Comparable)(down.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_EAST, (Comparable)(east.func_177230_c() != this)).func_177226_a((IProperty)Portal.DRAW_WEST, (Comparable)(west.func_177230_c() != this));
            }
            default: {
                return state;
            }
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack heldStack) {
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)(worldIn.field_72995_K ? new TilePortalClient() : new TilePortal());
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return new AxisAlignedBB(0.5, 0.5, 0.5, 0.5, 0.5, 0.5);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return Portal.field_185506_k;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePortal) {
            ((TilePortal)tile).validatePortal();
        }
        else {
            world.func_175698_g(pos);
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePortal && ((TilePortal)tile).getMaster() != null) {
            ((TilePortal)tile).getMaster().handleEntityTeleport(entity);
        }
    }
    
    static {
        AXIS = PropertyEnum.func_177709_a("axis", (Class)EnumFacing.Axis.class);
        DRAW_UP = PropertyBool.func_177716_a("drawup");
        DRAW_DOWN = PropertyBool.func_177716_a("drawdown");
        DRAW_EAST = PropertyBool.func_177716_a("draweast");
        DRAW_WEST = PropertyBool.func_177716_a("drawwest");
        VISIBLE = PropertyBool.func_177716_a("visible");
    }
}
