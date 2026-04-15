// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import com.jaquadro.minecraft.chameleon.block.properties.UnlistedModelData;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.nbt.NBTBase;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.nbt.NBTTagCompound;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomDrawers;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.BlockType;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.MaterialModelData;
import net.minecraftforge.common.property.IUnlistedProperty;

public class BlockDrawersCustom extends BlockStandardDrawers
{
    public static final IUnlistedProperty<MaterialModelData> MAT_MODEL;
    
    public BlockDrawersCustom(final String registryName, final String blockName) {
        super(registryName, blockName);
    }
    
    @Override
    protected void initDefaultState() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockDrawersCustom.BLOCK, (Comparable)EnumBasicDrawer.FULL2).func_177226_a((IProperty)BlockDrawersCustom.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @Override
    public boolean doesSideBlockRendering(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        return (tile == null || !tile.material().getEffectiveSide().func_190926_b()) && super.doesSideBlockRendering(state, world, pos, face);
    }
    
    @Override
    public BlockType retrimType() {
        return null;
    }
    
    @Nonnull
    @Override
    protected ItemStack getMainDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return ItemCustomDrawers.makeItemStack(state, 1, ItemStack.field_190927_a, ItemStack.field_190927_a, ItemStack.field_190927_a);
        }
        final ItemStack drop = ItemCustomDrawers.makeItemStack(state, 1, tile.material().getSide(), tile.material().getTrim(), tile.material().getFront());
        if (drop.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        NBTTagCompound data = drop.func_77978_p();
        if (data == null) {
            data = new NBTTagCompound();
        }
        boolean hasContents = false;
        if (StorageDrawers.config.cache.keepContentsOnBreak) {
            for (int i = 0; i < tile.getGroup().getDrawerCount(); ++i) {
                final IDrawer drawer = tile.getGroup().getDrawer(i);
                if (drawer != null && !drawer.isEmpty()) {
                    hasContents = true;
                }
            }
            for (int i = 0; i < tile.upgrades().getSlotCount(); ++i) {
                if (!tile.upgrades().getUpgrade(i).func_190926_b()) {
                    hasContents = true;
                }
            }
        }
        if (tile.isSealed() || (StorageDrawers.config.cache.keepContentsOnBreak && hasContents)) {
            final NBTTagCompound tiledata = new NBTTagCompound();
            tile.func_189515_b(tiledata);
            data.func_74782_a("tile", (NBTBase)tiledata);
        }
        drop.func_77982_d(data);
        return drop;
    }
    
    public void func_149666_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        for (final EnumBasicDrawer type : EnumBasicDrawer.values()) {
            list.add((Object)new ItemStack((Block)this, 1, type.getMetadata()));
        }
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntityDrawers tile = this.getTileEntity((IBlockAccess)world, pos);
        return (tile == null || !tile.material().getSide().func_190926_b()) && super.func_180639_a(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockDrawersCustom.BLOCK, (IProperty)BlockDrawersCustom.FACING }, new IUnlistedProperty[] { BlockDrawersCustom.STATE_MODEL, BlockDrawersCustom.MAT_MODEL });
    }
    
    @Override
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntityDrawers tile = this.getTileEntity(worldIn, pos);
        if (tile == null) {
            return state;
        }
        EnumFacing facing = EnumFacing.func_82600_a(tile.getDirection());
        if (facing.func_176740_k() == EnumFacing.Axis.Y) {
            facing = EnumFacing.NORTH;
        }
        return state.func_177226_a((IProperty)BlockDrawersCustom.BLOCK, state.func_177229_b((IProperty)BlockDrawersCustom.BLOCK)).func_177226_a((IProperty)BlockDrawersCustom.FACING, (Comparable)facing);
    }
    
    @Override
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.getExtendedState(state, world, pos);
        if (!(state instanceof IExtendedBlockState)) {
            return state;
        }
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return state;
        }
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BlockDrawersCustom.MAT_MODEL, (Object)new MaterialModelData(tile));
    }
    
    static {
        MAT_MODEL = (IUnlistedProperty)UnlistedModelData.create((Class)MaterialModelData.class);
    }
}
