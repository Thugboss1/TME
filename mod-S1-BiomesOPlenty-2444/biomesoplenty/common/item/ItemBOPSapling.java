// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import biomesoplenty.api.enums.BOPTrees;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import biomesoplenty.common.block.BlockBOPSapling;

public class ItemBOPSapling extends ItemBOPBlock
{
    public BlockBOPSapling saplingBlock;
    
    public ItemBOPSapling(final Block block) {
        super(block);
        if (!(block instanceof BlockBOPSapling)) {
            throw new IllegalArgumentException("ItemBOPSapling must be created with a BlockBOPSapling block");
        }
        this.saplingBlock = (BlockBOPSapling)block;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        final BOPTrees tree = BlockBOPSapling.paging.getVariant(this.saplingBlock, stack.func_77960_j());
        switch (tree) {
            case SACRED_OAK: {
                return true;
            }
            default: {
                return super.func_77636_d(stack);
            }
        }
    }
}
