// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

public abstract class BlockNoMeta$class
{
    public static int getMetaFromState(final BlockNoMeta $this, final IBlockState state) {
        return 0;
    }
    
    public static IBlockState getStateFromMeta(final BlockNoMeta $this, final int meta) {
        return ((Block)$this).func_176223_P();
    }
    
    public static void $init$(final BlockNoMeta $this) {
    }
}
