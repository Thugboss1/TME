// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Iterator;
import java.util.IdentityHashMap;
import java.util.HashSet;
import net.minecraft.block.Block;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
import java.util.AbstractSet;

public class BlockStateSet extends AbstractSet<IBlockState>
{
    private final Set<IBlockState> blockStates;
    private final Map<Block, Integer> blocks;
    
    public BlockStateSet() {
        this.blockStates = new HashSet<IBlockState>();
        this.blocks = new IdentityHashMap<Block, Integer>();
    }
    
    @Override
    public boolean add(final IBlockState blockState) {
        final Block block = blockState.func_177230_c();
        final Integer count = this.blocks.getOrDefault(block, 0);
        this.blocks.put(block, count + 1);
        return this.blockStates.add(blockState);
    }
    
    @Override
    public boolean remove(final Object o) {
        final IBlockState blockState = (IBlockState)o;
        final Block block = blockState.func_177230_c();
        final Integer count = this.blocks.getOrDefault(block, 0);
        if (count > 0) {
            this.blocks.put(block, count - 1);
        }
        else {
            this.blocks.remove(block);
        }
        return this.blockStates.remove(blockState);
    }
    
    @Override
    public boolean contains(final Object o) {
        final IBlockState blockState = (IBlockState)o;
        final Block block = blockState.func_177230_c();
        return this.blocks.containsKey(block) && this.blockStates.contains(blockState);
    }
    
    @Override
    public void clear() {
        this.blockStates.clear();
        this.blocks.clear();
    }
    
    @Override
    public Iterator<IBlockState> iterator() {
        return this.blockStates.iterator();
    }
    
    @Override
    public int size() {
        return this.blockStates.size();
    }
}
