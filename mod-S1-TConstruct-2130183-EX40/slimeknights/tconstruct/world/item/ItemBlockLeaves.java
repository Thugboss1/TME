// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.world.item;

import net.minecraft.block.Block;
import slimeknights.mantle.item.ItemBlockMeta;

public class ItemBlockLeaves extends ItemBlockMeta
{
    public ItemBlockLeaves(final Block block) {
        super(block);
    }
    
    public int func_77647_b(final int damage) {
        return damage | 0x4;
    }
}
