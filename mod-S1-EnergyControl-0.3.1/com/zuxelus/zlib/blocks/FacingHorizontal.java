// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.blocks;

import net.minecraft.world.IBlockAccess;
import com.zuxelus.zlib.tileentities.TileEntityInventory;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.common.Optional;
import ic2.api.tile.IWrenchable;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.BlockHorizontal;

@Optional.Interface(modid = "ic2", iface = "ic2.api.tile.IWrenchable")
public abstract class FacingHorizontal extends BlockHorizontal implements ITileEntityProvider, IWrenchable
{
    public FacingHorizontal(final Material material) {
        super(material);
    }
    
    protected abstract TileEntityFacing createTileEntity(final int p0);
    
    public TileEntity func_149915_a(final World world, final int meta) {
        final TileEntityFacing te = this.createTileEntity(meta);
        te.setFacing(EnumFacing.func_176731_b(meta));
        return te;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)FacingHorizontal.field_185512_D, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FacingHorizontal.field_185512_D)).func_176736_b();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)FacingHorizontal.field_185512_D });
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)FacingHorizontal.field_185512_D, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IInventory) {
            InventoryHelper.func_180175_a(world, pos, (IInventory)te);
            world.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public EnumFacing getFacing(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityFacing) {
            return ((TileEntityFacing)te).getFacing();
        }
        return EnumFacing.NORTH;
    }
    
    public boolean setFacing(final World world, final BlockPos pos, final EnumFacing newDirection, final EntityPlayer player) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityFacing)) {
            return false;
        }
        if (newDirection == EnumFacing.UP || newDirection == EnumFacing.DOWN) {
            return true;
        }
        ((TileEntityFacing)te).setFacing(newDirection.func_176745_a());
        world.func_175656_a(pos, this.func_176223_P().func_177226_a((IProperty)FacingHorizontal.field_185512_D, (Comparable)newDirection));
        return true;
    }
    
    public boolean wrenchCanRemove(final World world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public List<ItemStack> getWrenchDrops(final World world, final BlockPos pos, final IBlockState state, final TileEntity te, final EntityPlayer player, final int fortune) {
        if (!(te instanceof TileEntityInventory)) {
            return this.getDrops((IBlockAccess)world, pos, state, 1);
        }
        final List<ItemStack> list = ((TileEntityInventory)te).getDrops(fortune);
        list.add(new ItemStack((Block)this));
        return list;
    }
}
