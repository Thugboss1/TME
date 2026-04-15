// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import biomesoplenty.common.block.BlockBOPFlower;
import biomesoplenty.api.enums.BOPFlowers;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBOPFlower extends ItemBOPBlock
{
    public ItemBOPFlower(final Block block) {
        super(block);
    }
    
    public BOPFlowers getFlower(final ItemStack stack) {
        if (!(this.field_150939_a instanceof BlockBOPFlower)) {
            return null;
        }
        return BlockBOPFlower.paging.getVariant((BlockBOPFlower)this.field_150939_a, stack.func_77960_j());
    }
}
