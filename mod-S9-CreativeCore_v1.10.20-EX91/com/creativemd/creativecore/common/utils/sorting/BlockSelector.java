// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.sorting;

import net.minecraft.block.state.IBlockState;
import com.creativemd.creativecore.common.utils.mc.BlockUtils;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;

public abstract class BlockSelector
{
    public abstract boolean is(final Block p0, final int p1);
    
    public static class BlockSelectorAnd extends BlockSelector
    {
        public BlockSelector[] selectors;
        
        public BlockSelectorAnd(final BlockSelector... selectors) {
            this.selectors = selectors;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            for (final BlockSelector selector : this.selectors) {
                if (!selector.is(block, meta)) {
                    return false;
                }
            }
            return true;
        }
    }
    
    public static class BlockSelectorOr extends BlockSelector
    {
        public BlockSelector[] selectors;
        
        public BlockSelectorOr(final BlockSelector... selectors) {
            this.selectors = selectors;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            for (final BlockSelector selector : this.selectors) {
                if (selector.is(block, meta)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    public static class BlockSelectorBlock extends BlockSelector
    {
        public Block block;
        
        public BlockSelectorBlock(final Block block) {
            this.block = block;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            return this.block == block;
        }
    }
    
    public static class BlockSelectorBlocks extends BlockSelector
    {
        public Block[] blocks;
        
        public BlockSelectorBlocks(final Block... blocks) {
            this.blocks = blocks;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            for (final Block searchBlock : this.blocks) {
                if (searchBlock == block) {
                    return true;
                }
            }
            return false;
        }
    }
    
    public static class BlockSelectorState extends BlockSelector
    {
        public Block block;
        public int meta;
        
        public BlockSelectorState(final Block block, final int meta) {
            this.block = block;
            this.meta = meta;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            return this.block == block && this.meta == meta;
        }
    }
    
    public static class BlockSelectorClass extends BlockSelector
    {
        public Class<? extends Block>[] classes;
        
        public BlockSelectorClass(final Class<? extends Block>... classes) {
            this.classes = classes;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            for (final Class<? extends Block> clazz : this.classes) {
                if (clazz.isInstance(block)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    public static class BlockSelectorProperty extends BlockSelector
    {
        public IProperty[] properties;
        
        public BlockSelectorProperty(final IProperty... properties) {
            this.properties = properties;
        }
        
        @Override
        public boolean is(final Block block, final int meta) {
            final IBlockState state = BlockUtils.getState(block, meta);
            for (final IProperty iProperty : this.properties) {
                if (state.func_177227_a().contains(iProperty)) {
                    return true;
                }
            }
            return false;
        }
    }
}
