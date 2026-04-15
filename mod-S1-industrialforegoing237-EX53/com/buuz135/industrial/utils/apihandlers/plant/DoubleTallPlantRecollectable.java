// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.plant;

import java.util.Arrays;
import java.util.Collection;
import com.buuz135.industrial.utils.BlockUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.api.plant.PlantRecollectable;

public class DoubleTallPlantRecollectable extends PlantRecollectable
{
    public DoubleTallPlantRecollectable() {
        super("blocksugarandcactus");
    }
    
    @Override
    public boolean canBeHarvested(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() instanceof BlockCactus || blockState.func_177230_c() instanceof BlockReed;
    }
    
    @Override
    public List<ItemStack> doHarvestOperation(final World world, final BlockPos pos, final IBlockState blockState) {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.harvestBlock(stacks, world, pos.func_177967_a(EnumFacing.UP, 2));
        this.harvestBlock(stacks, world, pos.func_177967_a(EnumFacing.UP, 1));
        return (List<ItemStack>)stacks;
    }
    
    @Override
    public boolean shouldCheckNextPlant(final World world, final BlockPos pos, final IBlockState blockState) {
        return true;
    }
    
    private void harvestBlock(final NonNullList<ItemStack> stacks, final World world, final BlockPos pos) {
        if (this.canBeHarvested(world, pos, world.func_180495_p(pos))) {
            stacks.addAll((Collection)BlockUtils.getBlockDrops(world, pos));
            world.func_175698_g(pos);
        }
    }
    
    @Override
    public List<String> getRecollectablesNames() {
        return Arrays.asList("text.industrialforegoing.plant.sugar_cane", "text.industrialforegoing.plant.cactus");
    }
}
