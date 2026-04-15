// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import mekanism.common.util.MultipartUtils;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import mekanism.common.MekanismBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.property.IUnlistedProperty;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.states.BlockStateFacing;
import javax.annotation.Nonnull;
import mekanism.common.block.states.BlockStateGlowPanel;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import mekanism.common.util.MekanismUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.tile.TileEntityGlowPanel;
import mekanism.common.integration.multipart.MultipartMekanism;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.ITileEntityProvider;

public class BlockGlowPanel extends BlockTileDrops implements ITileEntityProvider
{
    public static AxisAlignedBB[] bounds;
    
    public BlockGlowPanel() {
        super(Material.field_76233_E);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
        this.func_149711_c(1.0f);
        this.func_149752_b(10.0f);
    }
    
    public static boolean canStay(final IBlockAccess world, final BlockPos pos) {
        boolean canStay = false;
        if (Mekanism.hooks.MCMPLoaded) {
            canStay = MultipartMekanism.hasCenterSlot(world, pos);
        }
        if (!canStay) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileEntityGlowPanel) {
                final TileEntityGlowPanel glowPanel = (TileEntityGlowPanel)tileEntity;
                final Coord4D adj = new Coord4D(glowPanel.func_174877_v().func_177972_a(glowPanel.side), glowPanel.func_145831_w());
                canStay = glowPanel.func_145831_w().isSideSolid(adj.getPos(), glowPanel.side.func_176734_d());
            }
        }
        return canStay;
    }
    
    private static TileEntityGlowPanel getTileEntityGlowPanel(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = MekanismUtils.getTileEntitySafe(world, pos);
        TileEntityGlowPanel glowPanel = null;
        if (tileEntity instanceof TileEntityGlowPanel) {
            glowPanel = (TileEntityGlowPanel)tileEntity;
        }
        else if (Mekanism.hooks.MCMPLoaded) {
            final TileEntity childEntity = MultipartMekanism.unwrapTileEntity(world);
            if (childEntity instanceof TileEntityGlowPanel) {
                glowPanel = (TileEntityGlowPanel)childEntity;
            }
        }
        return glowPanel;
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new BlockStateGlowPanel(this);
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176221_a(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityGlowPanel tileEntity = getTileEntityGlowPanel(world, pos);
        return (tileEntity != null) ? state.func_177226_a((IProperty)BlockStateFacing.facingProperty, (Comparable)tileEntity.side) : state;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public IBlockState getExtendedState(@Nonnull IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityGlowPanel tileEntity = getTileEntityGlowPanel(world, pos);
        if (tileEntity != null) {
            state = state.func_177226_a((IProperty)BlockStateFacing.facingProperty, (Comparable)tileEntity.side);
            if (state instanceof IExtendedBlockState) {
                return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)PropertyColor.INSTANCE, (Object)new PropertyColor(tileEntity.colour));
            }
        }
        return state;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos neighbor) {
        final TileEntityGlowPanel tileEntity = getTileEntityGlowPanel((IBlockAccess)world, pos);
        if (tileEntity != null && !world.field_72995_K && !canStay((IBlockAccess)world, pos)) {
            this.func_176226_b(world, pos, world.func_180495_p(pos), 0);
            world.func_175698_g(pos);
        }
    }
    
    @Nonnull
    @Deprecated
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityGlowPanel tileEntity = getTileEntityGlowPanel(world, pos);
        if (tileEntity != null) {
            return BlockGlowPanel.bounds[tileEntity.side.ordinal()];
        }
        return super.func_185496_a(state, world, pos);
    }
    
    public boolean func_176198_a(@Nonnull final World world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return world.isSideSolid(pos.func_177972_a(side.func_176734_d()), side);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 15;
    }
    
    @Nonnull
    @Override
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        final TileEntityGlowPanel tileEntity = (TileEntityGlowPanel)world.func_175625_s(pos);
        return new ItemStack(MekanismBlocks.GlowPanel, 1, tileEntity.colour.getMetaValue());
    }
    
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return new TileEntityGlowPanel();
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return true;
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Deprecated
    public boolean func_149637_q(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        BlockGlowPanel.bounds = new AxisAlignedBB[6];
        final AxisAlignedBB cuboid = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.125, 0.75);
        final Vec3d fromOrigin = new Vec3d(-0.5, -0.5, -0.5);
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            BlockGlowPanel.bounds[side.ordinal()] = MultipartUtils.rotate(cuboid.func_72317_d(fromOrigin.field_72450_a, fromOrigin.field_72448_b, fromOrigin.field_72449_c), side).func_72317_d(-fromOrigin.field_72450_a, -fromOrigin.field_72449_c, -fromOrigin.field_72449_c);
        }
    }
}
