// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;

public interface IBABlock
{
    default ItemBlock getItemBlock(final Block block) {
        final ItemBlock itemBlock = new ItemBlock(block);
        itemBlock.setRegistryName(block.getRegistryName());
        return itemBlock;
    }
}
