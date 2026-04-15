// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import com.jaquadro.minecraft.chameleon.block.properties.UnlistedModelData;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityTrim;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomTrim;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.MaterialModelData;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.ITileEntityProvider;

public class BlockTrimCustom extends BlockTrim implements ITileEntityProvider
{
    public static final IUnlistedProperty<MaterialModelData> MAT_MODEL;
    
    public BlockTrimCustom(final String registryName, final String name) {
        super(registryName, name);
        this.field_149758_A = true;
    }
    
    @Override
    protected void setDefaultState() {
        this.func_180632_j(this.field_176227_L.func_177621_b());
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Override
    protected ItemStack getMainDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        final TileEntityTrim tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return ItemCustomTrim.makeItemStack(this, 1, ItemStack.field_190927_a, ItemStack.field_190927_a);
        }
        return ItemCustomTrim.makeItemStack(this, 1, tile.material().getSide(), tile.material().getTrim());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_149666_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this));
    }
    
    public TileEntityTrim getTileEntity(final IBlockAccess blockAccess, final BlockPos pos) {
        final TileEntity tile = blockAccess.func_175625_s(pos);
        return (tile instanceof TileEntityTrim) ? tile : null;
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return (TileEntity)new TileEntityTrim();
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_175713_t(pos);
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, world, pos, id, param);
        final TileEntity tile = world.func_175625_s(pos);
        return tile != null && tile.func_145842_c(id, param);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { BlockTrimCustom.MAT_MODEL });
    }
    
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = this.func_176221_a(state, world, pos);
        if (!(state instanceof IExtendedBlockState)) {
            return state;
        }
        final TileEntityTrim tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return state;
        }
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BlockTrimCustom.MAT_MODEL, (Object)new MaterialModelData(tile));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    static {
        MAT_MODEL = (IUnlistedProperty)UnlistedModelData.create((Class)MaterialModelData.class);
    }
}
