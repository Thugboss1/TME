// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.block;

import net.minecraft.block.properties.PropertyEnum;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import mekanism.generators.common.GeneratorsBlocks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.generators.common.tile.reactor.TileEntityReactorLogicAdapter;
import mekanism.generators.common.MekanismGenerators;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import buildcraft.api.tools.IToolWrench;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.tileentity.TileEntity;
import mekanism.generators.common.tile.reactor.TileEntityReactorPort;
import net.minecraft.block.properties.IProperty;
import mekanism.common.base.IActiveState;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import mekanism.generators.common.block.states.BlockStateReactor;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public abstract class BlockReactor extends Block implements ITileEntityProvider
{
    public BlockReactor() {
        super(Material.field_151573_f);
        this.func_149711_c(3.5f);
        this.func_149752_b(8.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public static BlockReactor getReactorBlock(final BlockStateReactor.ReactorBlock block) {
        return new BlockReactor() {
            @Override
            public BlockStateReactor.ReactorBlock getReactorBlock() {
                return block;
            }
        };
    }
    
    public abstract BlockStateReactor.ReactorBlock getReactorBlock();
    
    @Nonnull
    @Deprecated
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe(worldIn, pos);
        if (tile instanceof TileEntityReactorController) {
            state = state.func_177226_a((IProperty)BlockStateReactor.activeProperty, (Comparable)((IActiveState)tile).getActive());
        }
        if (tile instanceof TileEntityReactorPort) {
            state = state.func_177226_a((IProperty)BlockStateReactor.activeProperty, (Comparable)((TileEntityReactorPort)tile).fluidEject);
        }
        return state;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new BlockStateReactor(this, this.getTypeProperty());
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        final BlockStateReactor.ReactorBlockType type = BlockStateReactor.ReactorBlockType.get(this.getReactorBlock(), meta & 0xF);
        return this.func_176223_P().func_177226_a((IProperty)this.getTypeProperty(), (Comparable)type);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockStateReactor.ReactorBlockType)state.func_177229_b((IProperty)this.getTypeProperty())).meta;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileEntityBasicBlock) {
                ((TileEntityBasicBlock)tileEntity).onNeighborChange(neighborBlock);
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer entityplayer, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntityElectricBlock tileEntity = (TileEntityElectricBlock)world.func_175625_s(pos);
        final int metadata = state.func_177230_c().func_176201_c(state);
        final ItemStack stack = entityplayer.func_184586_b(hand);
        if (!stack.func_190926_b() && MekanismUtils.isBCWrench(stack.func_77973_b()) && !stack.func_77977_a().contains("omniwrench")) {
            if (entityplayer.func_70093_af()) {
                MekanismUtils.dismantleBlock((Block)this, state, world, pos);
                return true;
            }
            ((IToolWrench)stack.func_77973_b()).wrenchUsed(entityplayer, hand, stack, new RayTraceResult(new Vec3d((double)hitX, (double)hitY, (double)hitZ), side, pos));
            return true;
        }
        else {
            if (tileEntity instanceof TileEntityReactorController && !entityplayer.func_70093_af()) {
                entityplayer.openGui((Object)MekanismGenerators.instance, BlockStateReactor.ReactorBlockType.get(this, metadata).guiId, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                return true;
            }
            if (tileEntity instanceof TileEntityReactorLogicAdapter && !entityplayer.func_70093_af()) {
                entityplayer.openGui((Object)MekanismGenerators.instance, BlockStateReactor.ReactorBlockType.get(this, metadata).guiId, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                return true;
            }
            return false;
        }
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final BlockStateReactor.ReactorBlockType type : BlockStateReactor.ReactorBlockType.values()) {
            if (type.blockType == this.getReactorBlock()) {
                list.add((Object)new ItemStack((Block)this, 1, type.meta));
            }
        }
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        final int metadata = state.func_177230_c().func_176201_c(state);
        if (BlockStateReactor.ReactorBlockType.get(this.getReactorBlock(), metadata) == null) {
            return null;
        }
        return BlockStateReactor.ReactorBlockType.get(this.getReactorBlock(), metadata).create();
    }
    
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return (this == GeneratorsBlocks.Reactor) ? BlockRenderLayer.CUTOUT : BlockRenderLayer.TRANSLUCENT;
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public TileEntity func_149915_a(@Nonnull final World world, final int meta) {
        return null;
    }
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        final int meta = state.func_177230_c().func_176201_c(state);
        final BlockStateReactor.ReactorBlockType type = BlockStateReactor.ReactorBlockType.get(this.getReactorBlock(), meta);
        if (type == BlockStateReactor.ReactorBlockType.REACTOR_GLASS || type == BlockStateReactor.ReactorBlockType.LASER_FOCUS_MATRIX) {
            final IBlockState stateOffset = world.func_180495_p(pos.func_177972_a(side));
            if (this == stateOffset.func_177230_c()) {
                final int metaOffset = stateOffset.func_177230_c().func_176201_c(stateOffset);
                final BlockStateReactor.ReactorBlockType typeOffset = BlockStateReactor.ReactorBlockType.get(this.getReactorBlock(), metaOffset);
                if (typeOffset == BlockStateReactor.ReactorBlockType.REACTOR_GLASS || typeOffset == BlockStateReactor.ReactorBlockType.LASER_FOCUS_MATRIX) {
                    return false;
                }
            }
        }
        return super.func_176225_a(state, world, pos, side);
    }
    
    @Deprecated
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe(world, pos);
        if (tile instanceof TileEntityReactorLogicAdapter) {
            return ((TileEntityReactorLogicAdapter)tile).checkMode() ? 15 : 0;
        }
        return 0;
    }
    
    @Deprecated
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        final BlockStateReactor.ReactorBlockType type = BlockStateReactor.ReactorBlockType.get(this.getReactorBlock(), state.func_177230_c().func_176201_c(state));
        switch (type) {
            case REACTOR_FRAME:
            case REACTOR_PORT:
            case REACTOR_LOGIC_ADAPTER: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final BlockStateReactor.ReactorBlockType type = BlockStateReactor.ReactorBlockType.get(this, state.func_177230_c().func_176201_c(state));
        return type == BlockStateReactor.ReactorBlockType.REACTOR_LOGIC_ADAPTER;
    }
    
    public PropertyEnum<BlockStateReactor.ReactorBlockType> getTypeProperty() {
        return this.getReactorBlock().getProperty();
    }
}
