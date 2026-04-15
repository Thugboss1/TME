// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.blocks;

import forestry.core.blocks.BlockBase;

public class BlockDatabase extends BlockBase<BlockTypeDatabase>
{
    public BlockDatabase(final BlockTypeDatabase blockType) {
        super(blockType);
        this.setHarvestLevel("pickaxe", 0);
    }
}
