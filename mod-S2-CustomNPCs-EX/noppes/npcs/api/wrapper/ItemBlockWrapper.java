// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemBlock;

public class ItemBlockWrapper extends ItemStackWrapper implements IItemBlock
{
    protected String blockName;
    
    protected ItemBlockWrapper(final ItemStack item) {
        super(item);
        final Block b = Block.func_149634_a(item.func_77973_b());
        this.blockName = Block.field_149771_c.func_177774_c((Object)b) + "";
    }
    
    @Override
    public int getType() {
        return 2;
    }
    
    @Override
    public String getBlockName() {
        return this.blockName;
    }
}
