// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.blocks;

import forestry.core.blocks.BlockBase;

public class BlockFactoryPlain extends BlockBase<BlockTypeFactoryPlain>
{
    public BlockFactoryPlain(final BlockTypeFactoryPlain type) {
        super(type);
        this.setHarvestLevel("pickaxe", 0);
    }
}
