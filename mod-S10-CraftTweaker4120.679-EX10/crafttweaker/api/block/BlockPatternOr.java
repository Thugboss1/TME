// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import crafttweaker.util.ArrayUtil;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class BlockPatternOr implements IBlockPattern
{
    private final IBlockPattern[] elements;
    
    public BlockPatternOr(final IBlockPattern[] elements) {
        this.elements = elements;
    }
    
    public BlockPatternOr(final IBlockPattern a, final IBlockPattern b) {
        this.elements = new IBlockPattern[] { a, b };
    }
    
    @Override
    public List<IBlock> getBlocks() {
        final List<IBlock> blocks = new ArrayList<IBlock>();
        for (final IBlockPattern pattern : this.elements) {
            blocks.addAll(pattern.getBlocks());
        }
        return blocks;
    }
    
    @Override
    public boolean matches(final IBlock block) {
        for (final IBlockPattern pattern : this.elements) {
            if (pattern.matches(block)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getDisplayName() {
        final StringBuilder result = new StringBuilder();
        boolean first = true;
        for (final IBlockPattern pattern : this.elements) {
            if (first) {
                first = false;
            }
            else {
                result.append(" | ");
            }
            result.append(pattern.getDisplayName());
        }
        return result.toString();
    }
    
    @Override
    public IBlockPattern or(final IBlockPattern pattern) {
        return new BlockPatternOr(ArrayUtil.append(this.elements, pattern));
    }
}
