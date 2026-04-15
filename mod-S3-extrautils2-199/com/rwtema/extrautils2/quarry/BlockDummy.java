// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.Explosion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockDummy extends Block
{
    public BlockDummy(final Material materialIn) {
        super(materialIn);
        throw new RuntimeException("This block is a dummy class and must never be assigned");
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
    }
    
    public void func_176206_d(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176206_d(worldIn, pos, state);
    }
    
    public void func_180652_a(final World worldIn, final BlockPos pos, final Explosion explosionIn) {
        super.func_180652_a(worldIn, pos, explosionIn);
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        super.func_176208_a(worldIn, pos, state, player);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack stack) {
        super.func_180657_a(worldIn, player, pos, state, te, stack);
    }
    
    public void func_180637_b(final World worldIn, final BlockPos pos, final int amount) {
        super.func_180637_b(worldIn, pos, amount);
    }
}
