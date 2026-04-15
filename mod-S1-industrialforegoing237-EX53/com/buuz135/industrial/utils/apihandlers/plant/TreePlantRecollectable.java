// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.plant;

import java.util.Arrays;
import java.util.Collection;
import com.buuz135.industrial.proxy.BlockRegistry;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.buuz135.industrial.utils.BlockUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import com.buuz135.industrial.api.plant.PlantRecollectable;

public class TreePlantRecollectable extends PlantRecollectable
{
    private final HashMap<BlockPos, TreeCache> treeCache;
    
    public TreePlantRecollectable() {
        super("tree");
        this.treeCache = new HashMap<BlockPos, TreeCache>();
    }
    
    @Override
    public boolean canBeHarvested(final World world, final BlockPos pos, final IBlockState blockState) {
        if (this.treeCache.containsKey(pos)) {
            return true;
        }
        if (BlockUtils.isLog(world, pos)) {
            final TreeCache cache = new TreeCache(world, pos);
            cache.scanForTreeBlockSection();
            this.treeCache.put(pos, cache);
            return true;
        }
        return false;
    }
    
    @Override
    public List<ItemStack> doHarvestOperation(final World world, final BlockPos pos, final IBlockState blockState) {
        return new ArrayList<ItemStack>();
    }
    
    @Override
    public List<ItemStack> doHarvestOperation(final World world, final BlockPos pos, final IBlockState blockState, final Object... extras) {
        final List<ItemStack> itemStacks = new ArrayList<ItemStack>();
        if (this.treeCache.containsKey(pos)) {
            final TreeCache cache = this.treeCache.get(pos);
            if (cache.getWoodCache().isEmpty() && cache.getLeavesCache().isEmpty() && this.canBeHarvested(world, pos, blockState)) {
                cache.scanForTreeBlockSection();
            }
            int operations = BlockRegistry.cropRecolectorBlock.getTreeOperations();
            if (BlockRegistry.cropRecolectorBlock.isReducedChunkUpdates()) {
                operations = 0;
                if (cache.getLeavesCache().size() + cache.getWoodCache().size() <= (int)extras[1] * BlockRegistry.cropRecolectorBlock.getTreeOperations()) {
                    operations = cache.getLeavesCache().size() + cache.getWoodCache().size();
                }
            }
            for (int i = 0; i < operations && (!cache.getWoodCache().isEmpty() || !cache.getLeavesCache().isEmpty()); ++i) {
                if (!cache.getLeavesCache().isEmpty()) {
                    itemStacks.addAll(cache.chop(cache.getLeavesCache(), (boolean)extras[0]));
                }
                else {
                    itemStacks.addAll(cache.chop(cache.getWoodCache(), (boolean)extras[0]));
                }
            }
            if (cache.getWoodCache().isEmpty() && cache.getLeavesCache().isEmpty()) {
                this.treeCache.remove(pos);
            }
        }
        return itemStacks;
    }
    
    @Override
    public boolean shouldCheckNextPlant(final World world, final BlockPos pos, final IBlockState blockState) {
        return !this.canBeHarvested(world, pos, blockState);
    }
    
    @Override
    public List<String> getRecollectablesNames() {
        return Arrays.asList("text.industrialforegoing.plant.any_tree", "text.industrialforegoing.plant.slime_tree");
    }
    
    @Override
    public Type getRecollectableType() {
        return Type.TREE;
    }
}
