// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.plant;

import java.util.Set;
import java.util.Iterator;
import com.buuz135.industrial.proxy.BlockRegistry;
import java.util.Stack;
import java.util.HashSet;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraftforge.common.IShearable;
import com.buuz135.industrial.utils.BlockUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Comparator;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.Queue;

public class TreeCache
{
    private Queue<BlockPos> woodCache;
    private Queue<BlockPos> leavesCache;
    private World world;
    private BlockPos current;
    
    public TreeCache(final World world, final BlockPos current) {
        this.woodCache = new PriorityQueue<BlockPos>(Comparator.comparingDouble(value -> ((BlockPos)value).func_177954_c((double)((BlockPos)value).func_177958_n(), (double)current.func_177956_o(), (double)((BlockPos)value).func_177952_p())).reversed());
        this.leavesCache = new PriorityQueue<BlockPos>(Comparator.comparingDouble(value -> ((BlockPos)value).func_177954_c((double)current.func_177958_n(), (double)((BlockPos)value).func_177956_o(), (double)current.func_177952_p())).reversed());
        this.world = world;
        this.current = current;
    }
    
    public List<ItemStack> chop(final Queue<BlockPos> cache, final boolean shear) {
        final BlockPos p = cache.peek();
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (BlockUtils.isLeaves(this.world, p) || BlockUtils.isLog(this.world, p)) {
            final IBlockState s = this.world.func_180495_p(p);
            if (s.func_177230_c() instanceof IShearable && shear) {
                stacks.addAll((Collection)((IShearable)s.func_177230_c()).onSheared(new ItemStack((Item)Items.field_151097_aZ), (IBlockAccess)this.world, p, 0));
            }
            else {
                stacks.addAll((Collection)BlockUtils.getBlockDrops(this.world, p));
            }
            this.world.func_175698_g(p);
        }
        cache.poll();
        return (List<ItemStack>)stacks;
    }
    
    public Queue<BlockPos> getWoodCache() {
        return this.woodCache;
    }
    
    public Queue<BlockPos> getLeavesCache() {
        return this.leavesCache;
    }
    
    public void scanForTreeBlockSection() {
        BlockPos yCheck = this.getHighestBlock(this.current);
        for (final BlockPos pos : BlockPos.func_177980_a(yCheck.func_177982_a(1, 0, 0), yCheck.func_177982_a(0, 0, 1))) {
            final BlockPos tempHigh = this.getHighestBlock(pos);
            if (tempHigh.func_177956_o() > yCheck.func_177956_o()) {
                yCheck = tempHigh;
            }
        }
        yCheck = yCheck.func_177982_a(0, -Math.min(20, yCheck.func_177956_o() - this.current.func_177956_o()), 0);
        final Set<BlockPos> checkedPositions = new HashSet<BlockPos>();
        final Stack<BlockPos> tree = new Stack<BlockPos>();
        final BlockPos test = new BlockPos(this.current.func_177958_n(), yCheck.func_177956_o(), this.current.func_177952_p());
        for (final BlockPos pos2 : BlockPos.func_177980_a(test.func_177982_a(1, 0, 0), test.func_177982_a(0, 0, 1))) {
            tree.push(pos2);
        }
        while (!tree.isEmpty()) {
            final BlockPos checking = tree.pop();
            if (BlockUtils.isLeaves(this.world, checking) || BlockUtils.isLog(this.world, checking)) {
                for (final BlockPos blockPos : BlockPos.func_177980_a(checking.func_177982_a(-1, 0, -1), checking.func_177982_a(1, 1, 1))) {
                    if (!this.world.func_175623_d(blockPos) && !checkedPositions.contains(blockPos)) {
                        if (blockPos.func_185332_f(this.current.func_177958_n(), this.current.func_177956_o(), this.current.func_177952_p()) > BlockRegistry.cropRecolectorBlock.getMaxDistanceTreeBlocksScan()) {
                            continue;
                        }
                        if (BlockUtils.isLeaves(this.world, blockPos)) {
                            tree.push(blockPos);
                            this.leavesCache.add(blockPos);
                            checkedPositions.add(blockPos);
                        }
                        else {
                            if (!BlockUtils.isLog(this.world, blockPos)) {
                                continue;
                            }
                            tree.push(blockPos);
                            this.woodCache.add(blockPos);
                            checkedPositions.add(blockPos);
                        }
                    }
                }
            }
        }
    }
    
    public BlockPos getHighestBlock(BlockPos position) {
        while (!this.world.func_175623_d(position.func_177984_a()) && (BlockUtils.isLog(this.world, position.func_177984_a()) || BlockUtils.isLeaves(this.world, position.func_177984_a()))) {
            position = position.func_177984_a();
        }
        return position;
    }
}
