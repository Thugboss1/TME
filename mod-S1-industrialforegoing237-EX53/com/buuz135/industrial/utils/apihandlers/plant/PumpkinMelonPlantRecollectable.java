// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.plant;

import java.util.Arrays;
import java.util.Collection;
import com.buuz135.industrial.utils.BlockUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.BlockMelon;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.api.plant.PlantRecollectable;

public class PumpkinMelonPlantRecollectable extends PlantRecollectable
{
    public PumpkinMelonPlantRecollectable() {
        super("blockpumpkingandmelon");
    }
    
    @Override
    public boolean canBeHarvested(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() instanceof BlockPumpkin || blockState.func_177230_c() instanceof BlockMelon;
    }
    
    @Override
    public List<ItemStack> doHarvestOperation(final World world, final BlockPos pos, final IBlockState blockState) {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        stacks.addAll((Collection)BlockUtils.getBlockDrops(world, pos));
        world.func_175698_g(pos);
        return (List<ItemStack>)stacks;
    }
    
    @Override
    public boolean shouldCheckNextPlant(final World world, final BlockPos pos, final IBlockState blockState) {
        return true;
    }
    
    @Override
    public List<String> getRecollectablesNames() {
        return Arrays.asList("text.industrialforegoing.plant.pumpkin", "text.industrialforegoing.plant.melon");
    }
}
