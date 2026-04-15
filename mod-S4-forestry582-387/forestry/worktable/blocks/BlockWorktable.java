// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.blocks;

import forestry.core.blocks.BlockBase;

public class BlockWorktable extends BlockBase<BlockTypeWorktable>
{
    public BlockWorktable(final BlockTypeWorktable worktable) {
        super(worktable);
        this.setHarvestLevel("pickaxe", 0);
    }
}
