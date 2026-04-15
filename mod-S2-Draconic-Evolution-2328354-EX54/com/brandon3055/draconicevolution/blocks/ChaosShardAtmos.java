// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.brandonscore.utils.Utils;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ChaosShardAtmos extends BlockBCore
{
    public ChaosShardAtmos() {
        super(Material.field_151579_a);
        this.func_149675_a(true);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (world.field_72995_K || Utils.getClosestPlayer(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 24.0, true, true) == null) {
            return;
        }
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    @Nullable
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return null;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_176209_a(final IBlockState state, final boolean hitIfLiquid) {
        return false;
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
}
