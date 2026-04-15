// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.blocks;

import forestry.core.blocks.BlockBase;

public class BlockMail extends BlockBase<BlockTypeMail>
{
    public BlockMail(final BlockTypeMail blockType) {
        super(blockType);
        this.setHarvestLevel("pickaxe", 0);
    }
}
