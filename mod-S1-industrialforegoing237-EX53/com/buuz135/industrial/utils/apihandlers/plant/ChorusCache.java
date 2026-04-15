// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.plant;

import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.utils.BlockUtils;
import java.util.Stack;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.List;

public class ChorusCache
{
    private List<BlockPos> chorus;
    private World world;
    
    public ChorusCache(final World world, final BlockPos current) {
        this.world = world;
        this.chorus = new ArrayList<BlockPos>();
        final Stack<BlockPos> chorus = new Stack<BlockPos>();
        chorus.push(current);
        while (!chorus.isEmpty()) {
            final BlockPos checking = chorus.pop();
            if (BlockUtils.isChorus(world, checking)) {
                final Iterable<BlockPos> area = BlockPos.func_177980_a(checking.func_177972_a(EnumFacing.DOWN).func_177972_a(EnumFacing.SOUTH).func_177972_a(EnumFacing.WEST), checking.func_177972_a(EnumFacing.UP).func_177972_a(EnumFacing.NORTH).func_177972_a(EnumFacing.EAST));
                for (final BlockPos blockPos : area) {
                    if (BlockUtils.isChorus(world, blockPos) && !this.chorus.contains(blockPos) && blockPos.func_177954_c((double)current.func_177958_n(), (double)current.func_177956_o(), (double)current.func_177952_p()) <= 1000.0) {
                        chorus.push(blockPos);
                        this.chorus.add(blockPos);
                    }
                }
            }
        }
    }
    
    public boolean isFullyGrown() {
        return this.chorus.stream().map(blockpos -> this.world.func_180495_p(blockpos)).allMatch(blockState -> blockState.func_177230_c().equals(Blocks.field_185765_cR) || (blockState.func_177230_c().equals(Blocks.field_185766_cS) && Blocks.field_185766_cS.func_176201_c(blockState) == 5));
    }
    
    public List<ItemStack> chop() {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final int maxY = this.getTopRowY();
        this.chorus.stream().filter(pos -> pos.func_177956_o() == maxY).forEach(pos -> this.chop((NonNullList<ItemStack>)stacks, pos));
        this.chorus.removeIf(pos -> pos.func_177956_o() == maxY);
        return (List<ItemStack>)stacks;
    }
    
    public void chop(final NonNullList<ItemStack> stacks, final BlockPos p) {
        if (BlockUtils.isChorus(this.world, p)) {
            if (this.world.func_180495_p(p).func_177230_c().equals(Blocks.field_185766_cS)) {
                stacks.add((Object)new ItemStack(Blocks.field_185766_cS));
            }
            else {
                stacks.addAll((Collection)BlockUtils.getBlockDrops(this.world, p));
            }
            this.world.func_175698_g(p);
        }
    }
    
    public int getTopRowY() {
        int i = 0;
        for (final BlockPos blockPos : this.chorus) {
            if (blockPos.func_177956_o() > i) {
                i = blockPos.func_177956_o();
            }
        }
        return i;
    }
    
    public List<BlockPos> getChorus() {
        return this.chorus;
    }
}
