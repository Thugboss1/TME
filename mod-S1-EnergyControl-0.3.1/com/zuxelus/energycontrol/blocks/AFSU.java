// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.zlib.tileentities.TileEntityInventory;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumFacing;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import com.zuxelus.zlib.blocks.FacingBlock;

public class AFSU extends FacingBlock
{
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityAFSU();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 14;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final NBTTagCompound tag = stack.func_77978_p();
        if (tag == null) {
            return;
        }
        final double energy = tag.func_74769_h("energy");
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityAFSU) || energy == 0.0) {
            return;
        }
        ((TileEntityAFSU)te).setEnergy(energy);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!world.field_72995_K) {
            world.func_184138_a(pos, state, state, 2);
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)CrossModLoader.getCrossMod("ic2").getItemStack("mfsu"));
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = blockAccess.func_175625_s(pos);
        if (!(te instanceof TileEntityAFSU)) {
            return 0;
        }
        return ((TileEntityAFSU)te).getPowered() ? 15 : 0;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        items.add((Object)this.getStackwithEnergy(0.0));
        items.add((Object)this.getStackwithEnergy(4.0E8));
    }
    
    private ItemStack getStackwithEnergy(final double energy) {
        final ItemStack stack = new ItemStack((Block)this);
        final NBTTagCompound tag = new NBTTagCompound();
        stack.func_77982_d(tag);
        tag.func_74780_a("energy", energy);
        return stack;
    }
    
    @Override
    public List<ItemStack> getWrenchDrops(final World world, final BlockPos pos, final IBlockState state, final TileEntity te, final EntityPlayer player, final int fortune) {
        if (!(te instanceof TileEntityAFSU)) {
            return Collections.emptyList();
        }
        final List<ItemStack> list = ((TileEntityInventory)te).getDrops(fortune);
        list.add(this.getStackwithEnergy(((TileEntityAFSU)te).getEnergy() * 0.8));
        return list;
    }
}
