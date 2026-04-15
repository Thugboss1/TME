// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.blocks;

import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import forestry.core.items.ItemBlockNBT;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryWorktable extends BlockRegistry
{
    public final BlockWorktable worktable;
    
    public BlockRegistryWorktable() {
        this.registerBlock(this.worktable = new BlockWorktable(BlockTypeWorktable.WORKTABLE), new ItemBlockNBT(this.worktable), "worktable");
    }
}
