// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemNpcBlock extends ItemBlock
{
    public ItemNpcBlock(final Block block) {
        super(block);
        final String name = block.func_149739_a().substring(5);
        this.setRegistryName(name);
        this.func_77655_b(name);
    }
}
