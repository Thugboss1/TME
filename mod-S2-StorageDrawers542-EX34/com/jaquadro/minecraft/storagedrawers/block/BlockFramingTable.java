// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import com.jaquadro.minecraft.chameleon.block.properties.UnlistedTileEntity;
import com.google.common.base.Predicate;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.block.material.EnumPushReaction;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.IBlockAccess;
import com.jaquadro.minecraft.storagedrawers.core.handlers.GuiHandler;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.block.material.Material;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityFramingTable;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.BlockContainer;

public class BlockFramingTable extends BlockContainer
{
    public static final int[][] leftOffset;
    public static final int[][] rightOffset;
    public static final PropertyDirection FACING;
    public static final PropertyBool RIGHT_SIDE;
    public static final IUnlistedProperty<TileEntityFramingTable> TILE;
    
    public BlockFramingTable(final String registryName, final String blockName) {
        super(Material.field_151575_d);
        this.func_149647_a(ModCreativeTabs.tabStorageDrawers);
        this.func_149711_c(2.5f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149663_c(blockName);
        this.setRegistryName(registryName);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockFramingTable.RIGHT_SIDE, (Comparable)true).func_177226_a((IProperty)BlockFramingTable.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return new TileEntityFramingTable();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float vx, final float vy, final float vz) {
        final int priX = pos.func_177958_n() + this.getXOff(state);
        final int priZ = pos.func_177952_p() + this.getZOff(state);
        final IBlockState targetState = world.func_180495_p(new BlockPos(priX, pos.func_177956_o(), priZ));
        if (targetState.func_177230_c() != this || !isRightBlock(targetState)) {
            return false;
        }
        player.openGui((Object)StorageDrawers.instance, GuiHandler.framingGuiID, world, priX, pos.func_177956_o(), priZ);
        return true;
    }
    
    private int getXOff(final IBlockState state) {
        if (isRightBlock(state)) {
            return 0;
        }
        return BlockFramingTable.rightOffset[getDirection(state).func_176745_a()][0];
    }
    
    private int getZOff(final IBlockState state) {
        if (isRightBlock(state)) {
            return 0;
        }
        return BlockFramingTable.rightOffset[getDirection(state).func_176745_a()][1];
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        final EnumFacing side = getDirection(state);
        if (isRightBlock(state)) {
            final BlockPos otherPos = pos.func_177982_a(BlockFramingTable.leftOffset[side.func_176745_a()][0], 0, BlockFramingTable.leftOffset[side.func_176745_a()][1]);
            if (world.func_180495_p(otherPos).func_177230_c() != this) {
                world.func_175698_g(pos);
                if (!world.field_72995_K) {
                    this.func_176226_b(world, pos, state, 0);
                }
            }
        }
        else {
            final BlockPos otherPos = pos.func_177982_a(BlockFramingTable.rightOffset[side.func_176745_a()][0], 0, BlockFramingTable.rightOffset[side.func_176745_a()][1]);
            if (world.func_180495_p(otherPos).func_177230_c() != this) {
                world.func_175698_g(pos);
            }
        }
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return isPrimaryBlock(state) ? Item.func_150898_a((Block)ModBlocks.framingTable) : Item.func_150899_d(0);
    }
    
    public void func_180653_a(final World world, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        if (isPrimaryBlock(state)) {
            super.func_180653_a(world, pos, state, chance, fortune);
        }
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    public void func_176208_a(final World world, BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d && !isPrimaryBlock(state)) {
            final EnumFacing side = getDirection(state);
            pos = pos.func_177982_a(BlockFramingTable.rightOffset[side.func_176745_a()][0], 0, BlockFramingTable.rightOffset[side.func_176745_a()][1]);
            if (world.func_180495_p(pos).func_177230_c() == this) {
                world.func_175698_g(pos);
            }
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntityFramingTable tile = (TileEntityFramingTable)world.func_175625_s(pos);
        if (tile != null && isPrimaryBlock(state)) {
            InventoryHelper.func_180175_a(world, pos, (IInventory)tile);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public static EnumFacing getDirection(final IBlockState state) {
        return (EnumFacing)state.func_177229_b((IProperty)BlockFramingTable.FACING);
    }
    
    public static boolean isRightBlock(final IBlockState state) {
        return (boolean)state.func_177229_b((IProperty)BlockFramingTable.RIGHT_SIDE);
    }
    
    public static boolean isPrimaryBlock(final IBlockState state) {
        return isRightBlock(state);
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing side = EnumFacing.func_82600_a(meta & 0x7);
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            side = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockFramingTable.RIGHT_SIDE, (Comparable)((meta & 0x8) == 0x0)).func_177226_a((IProperty)BlockFramingTable.FACING, (Comparable)side);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (isRightBlock(state) ? 8 : 0) | getDirection(state).func_176745_a();
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockFramingTable.RIGHT_SIDE, (IProperty)BlockFramingTable.FACING }, new IUnlistedProperty[] { BlockFramingTable.TILE });
    }
    
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = state.func_185899_b(world, pos);
        if (!(state instanceof IExtendedBlockState)) {
            return state;
        }
        final TileEntityFramingTable tile = (TileEntityFramingTable)world.func_175625_s(pos);
        if (tile == null) {
            return state;
        }
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BlockFramingTable.TILE, (Object)tile);
    }
    
    static {
        leftOffset = new int[][] { { 0, 0 }, { 0, 0 }, { 1, 0 }, { -1, 0 }, { 0, -1 }, { 0, 1 } };
        rightOffset = new int[][] { { 0, 0 }, { 0, 0 }, { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
        FACING = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
        RIGHT_SIDE = PropertyBool.func_177716_a("right");
        TILE = (IUnlistedProperty)UnlistedTileEntity.create((Class)TileEntityFramingTable.class);
    }
}
