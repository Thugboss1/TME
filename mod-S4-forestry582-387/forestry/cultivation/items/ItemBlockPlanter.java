// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.items;

import forestry.core.utils.Translator;
import net.minecraft.item.ItemStack;
import forestry.cultivation.blocks.BlockPlanter;
import forestry.core.items.ItemBlockForestry;

public class ItemBlockPlanter extends ItemBlockForestry<BlockPlanter>
{
    public ItemBlockPlanter(final BlockPlanter block) {
        super(block);
    }
    
    public String func_77653_i(final ItemStack stack) {
        return Translator.translateToLocalFormatted("tile.for.planter." + (BlockPlanter.isManual(stack) ? "manual" : "managed"), super.func_77653_i(stack));
    }
}
