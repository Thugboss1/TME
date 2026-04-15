// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import vazkii.botania.api.recipe.IElvenItem;

public class ItemBlockDreamwood extends ItemBlockWithMetadataAndName implements IElvenItem
{
    public ItemBlockDreamwood(final Block block) {
        super(block);
    }
    
    @Override
    public boolean isElvenItem(final ItemStack stack) {
        return true;
    }
}
