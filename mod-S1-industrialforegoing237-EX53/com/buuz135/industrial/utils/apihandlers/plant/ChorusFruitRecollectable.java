// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.plant;

import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.buuz135.industrial.utils.BlockUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import com.buuz135.industrial.api.plant.PlantRecollectable;

public class ChorusFruitRecollectable extends PlantRecollectable
{
    private final HashMap<BlockPos, ChorusCache> chorusCacheHashMap;
    
    public ChorusFruitRecollectable() {
        super("chorus_fruit");
        this.chorusCacheHashMap = new HashMap<BlockPos, ChorusCache>();
    }
    
    @Override
    public boolean canBeHarvested(final World world, final BlockPos pos, final IBlockState blockState) {
        if (this.chorusCacheHashMap.containsKey(pos)) {
            return true;
        }
        if (BlockUtils.isChorus(world, pos)) {
            final ChorusCache chorusCache = new ChorusCache(world, pos);
            if (chorusCache.isFullyGrown()) {
                this.chorusCacheHashMap.put(pos, chorusCache);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public List<ItemStack> doHarvestOperation(final World world, final BlockPos pos, final IBlockState blockState) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        if (this.chorusCacheHashMap.containsKey(pos)) {
            final ChorusCache chorusCache = this.chorusCacheHashMap.get(pos);
            stacks.addAll(chorusCache.chop());
            if (chorusCache.getChorus().isEmpty()) {
                this.chorusCacheHashMap.remove(pos);
            }
        }
        return stacks;
    }
    
    @Override
    public boolean shouldCheckNextPlant(final World world, final BlockPos pos, final IBlockState blockState) {
        return !this.canBeHarvested(world, pos, blockState);
    }
    
    @Override
    public List<String> getRecollectablesNames() {
        return Arrays.asList("text.industrialforegoing.plant.chorus");
    }
}
