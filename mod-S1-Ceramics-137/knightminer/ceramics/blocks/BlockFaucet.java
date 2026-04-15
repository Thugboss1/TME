// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import javax.annotation.Nullable;
import knightminer.ceramics.library.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.tileentity.TileFaucet;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableMap;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.BlockContainer;

public class BlockFaucet extends BlockContainer
{
    public static final PropertyDirection FACING;
    public static final PropertyBool CONNECTED;
    private static final ImmutableMap<EnumFacing, AxisAlignedBB> BOUNDS;
    
    public BlockFaucet() {
        super(Material.field_151576_e);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.func_149711_c(3.0f);
        this.func_149752_b(20.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockFaucet.CONNECTED, (Comparable)false));
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockFaucet.FACING, (IProperty)BlockFaucet.CONNECTED });
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= EnumFacing.values().length) {
            meta = 1;
        }
        EnumFacing face = EnumFacing.values()[meta];
        if (face == EnumFacing.DOWN) {
            face = EnumFacing.UP;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockFaucet.FACING, (Comparable)face);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockFaucet.FACING)).ordinal();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (playerIn.func_70093_af()) {
            return false;
        }
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TileFaucet) {
            ((TileFaucet)te).activate();
            return true;
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    @Deprecated
    public IBlockState func_176221_a(final IBlockState stateIn, final IBlockAccess world, final BlockPos pos) {
        IBlockState state = super.func_176221_a(stateIn, world, pos);
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockFaucet.FACING);
        if (facing != EnumFacing.UP) {
            final Block back = world.func_180495_p(pos.func_177972_a(facing)).func_177230_c();
            if (back instanceof BlockBarrel) {
                state = state.func_177226_a((IProperty)BlockFaucet.CONNECTED, (Comparable)true);
            }
        }
        return state;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (worldIn.field_72995_K) {
            return;
        }
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TileFaucet) {
            ((TileFaucet)te).handleRedstone(worldIn.func_175640_z(pos));
        }
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return (AxisAlignedBB)BlockFaucet.BOUNDS.get((Object)state.func_177229_b((IProperty)BlockFaucet.FACING));
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, @Nonnull final IBlockAccess blockAccess, @Nonnull final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return new TileFaucet();
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        EnumFacing enumfacing = facing.func_176734_d();
        if (enumfacing == EnumFacing.DOWN) {
            enumfacing = placer.func_174811_aO().func_176734_d();
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockFaucet.FACING, (Comparable)enumfacing);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (Config.faucetEnabled) {
            list.add((Object)new ItemStack((Block)this));
        }
    }
    
    static {
        FACING = PropertyDirection.func_177712_a("facing", @Nullable input -> input != EnumFacing.DOWN);
        CONNECTED = PropertyBool.func_177716_a("connected");
        final ImmutableMap.Builder<EnumFacing, AxisAlignedBB> builder = (ImmutableMap.Builder<EnumFacing, AxisAlignedBB>)ImmutableMap.builder();
        builder.put((Object)EnumFacing.UP, (Object)new AxisAlignedBB(0.25, 0.625, 0.25, 0.75, 1.0, 0.75));
        builder.put((Object)EnumFacing.NORTH, (Object)new AxisAlignedBB(0.25, 0.25, 0.0, 0.75, 0.625, 0.375));
        builder.put((Object)EnumFacing.SOUTH, (Object)new AxisAlignedBB(0.25, 0.25, 0.625, 0.75, 0.625, 1.0));
        builder.put((Object)EnumFacing.EAST, (Object)new AxisAlignedBB(0.625, 0.25, 0.25, 1.0, 0.625, 0.75));
        builder.put((Object)EnumFacing.WEST, (Object)new AxisAlignedBB(0.0, 0.25, 0.25, 0.375, 0.625, 0.75));
        builder.put((Object)EnumFacing.DOWN, (Object)BlockFaucet.field_185505_j);
        BOUNDS = builder.build();
    }
}
