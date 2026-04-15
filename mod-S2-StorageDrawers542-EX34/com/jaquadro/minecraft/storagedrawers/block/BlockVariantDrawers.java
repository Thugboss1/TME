// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.PropertyEnum;

public class BlockVariantDrawers extends BlockStandardDrawers
{
    public static final PropertyEnum<BlockPlanks.EnumType> VARIANT;
    
    public BlockVariantDrawers(final String registryName, final String blockName) {
        super(registryName, blockName);
    }
    
    @Override
    protected void initDefaultState() {
        super.initDefaultState();
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockVariantDrawers.VARIANT, (Comparable)BlockPlanks.EnumType.OAK));
    }
    
    @Override
    protected ItemStack getMainDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        final ItemStack drop = super.getMainDrop(world, pos, state);
        final TileEntityDrawers tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return drop;
        }
        NBTTagCompound data = drop.func_77978_p();
        if (data == null) {
            data = new NBTTagCompound();
        }
        final BlockPlanks.EnumType material = this.translateMaterial(tile.getMaterialOrDefault());
        data.func_74778_a("material", material.func_176610_l());
        drop.func_77982_d(data);
        return drop;
    }
    
    public void func_149666_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        for (final EnumBasicDrawer type : EnumBasicDrawer.values()) {
            for (final BlockPlanks.EnumType material : BlockPlanks.EnumType.values()) {
                final ItemStack stack = new ItemStack((Block)this, 1, type.getMetadata());
                final NBTTagCompound data = new NBTTagCompound();
                data.func_74778_a("material", material.func_176610_l());
                stack.func_77982_d(data);
                if (StorageDrawers.config.cache.creativeTabVanillaWoods || material == BlockPlanks.EnumType.OAK) {
                    list.add((Object)stack);
                }
            }
        }
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockVariantDrawers.BLOCK, (IProperty)BlockVariantDrawers.VARIANT, (IProperty)BlockVariantDrawers.FACING }, new IUnlistedProperty[] { BlockVariantDrawers.STATE_MODEL });
    }
    
    @Override
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntityDrawers tile = this.getTileEntity(worldIn, pos);
        if (tile == null) {
            return state;
        }
        return super.func_176221_a(state, worldIn, pos).func_177226_a((IProperty)BlockVariantDrawers.VARIANT, (Comparable)this.translateMaterial(tile.getMaterialOrDefault()));
    }
    
    @Override
    public boolean retrimBlock(final World world, final BlockPos pos, final ItemStack prototype) {
        if (this.retrimType() == null) {
            return false;
        }
        final IBlockState curState = this.func_176221_a(world.func_180495_p(pos), (IBlockAccess)world, pos);
        if (curState == null || !(curState.func_177230_c() instanceof BlockDrawers)) {
            return false;
        }
        final Block protoBlock = Block.func_149634_a(prototype.func_77973_b());
        final int protoMeta = prototype.func_77952_i();
        final IBlockState newState = protoBlock.func_176203_a(protoMeta);
        if (newState == null || !(newState.func_177230_c() instanceof BlockTrim)) {
            return false;
        }
        final BlockPlanks.EnumType curVariant = (BlockPlanks.EnumType)curState.func_177229_b((IProperty)BlockVariantDrawers.VARIANT);
        final BlockPlanks.EnumType newVariant = (BlockPlanks.EnumType)newState.func_177229_b((IProperty)BlockVariantDrawers.VARIANT);
        if (curVariant == newVariant) {
            return false;
        }
        final TileEntityDrawers tile = this.getTileEntity((IBlockAccess)world, pos);
        tile.setMaterial(newVariant.func_176610_l());
        world.func_175656_a(pos, curState.func_177226_a((IProperty)BlockVariantDrawers.VARIANT, (Comparable)newVariant));
        return true;
    }
    
    private BlockPlanks.EnumType translateMaterial(final String materal) {
        for (final BlockPlanks.EnumType type : BlockPlanks.EnumType.values()) {
            if (materal.equals(type.func_176610_l())) {
                return type;
            }
        }
        return BlockPlanks.EnumType.OAK;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)BlockPlanks.EnumType.class);
    }
}
