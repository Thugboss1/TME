// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawersComp;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.BlockType;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.block.dynamic.StatusModelData;
import net.minecraft.block.properties.PropertyEnum;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;

public class BlockCompDrawers extends BlockDrawers implements INetworked
{
    public static final PropertyEnum SLOTS;
    @SideOnly(Side.CLIENT)
    private StatusModelData statusInfo;
    
    public BlockCompDrawers(final String registryName, final String blockName) {
        super(Material.field_151576_e, registryName, blockName);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    protected void initDefaultState() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCompDrawers.SLOTS, (Comparable)EnumCompDrawer.OPEN1).func_177226_a((IProperty)BlockCompDrawers.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initDynamic() {
        final ResourceLocation location = new ResourceLocation("storagedrawers:models/dynamic/compDrawers.json");
        this.statusInfo = new StatusModelData(3, location);
    }
    
    @Override
    public StatusModelData getStatusInfo(final IBlockState state) {
        return this.statusInfo;
    }
    
    @Override
    public int getDrawerCount(final IBlockState state) {
        return 3;
    }
    
    @Override
    public boolean isHalfDepth(final IBlockState state) {
        return false;
    }
    
    @Override
    protected int getDrawerSlot(final int drawerCount, final int side, final float hitX, final float hitY, final float hitZ) {
        if (this.hitTop(hitY)) {
            return 0;
        }
        if (this.hitLeft(side, hitX, hitZ)) {
            return 1;
        }
        return 2;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P();
    }
    
    @Override
    public BlockType retrimType() {
        return null;
    }
    
    public TileEntityDrawers createNewTileEntity(final World world, final int meta) {
        return new TileEntityDrawersComp();
    }
    
    public void func_149666_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockCompDrawers.SLOTS, (IProperty)BlockCompDrawers.FACING }, new IUnlistedProperty[] { BlockCompDrawers.STATE_MODEL });
    }
    
    @Override
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return state;
        }
        EnumCompDrawer slots = EnumCompDrawer.OPEN1;
        if (tile.getDrawer(1).isEnabled()) {
            slots = EnumCompDrawer.OPEN2;
        }
        if (tile.getDrawer(2).isEnabled()) {
            slots = EnumCompDrawer.OPEN3;
        }
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)BlockCompDrawers.SLOTS, (Comparable)slots);
    }
    
    static {
        SLOTS = PropertyEnum.func_177709_a("slots", (Class)EnumCompDrawer.class);
    }
}
