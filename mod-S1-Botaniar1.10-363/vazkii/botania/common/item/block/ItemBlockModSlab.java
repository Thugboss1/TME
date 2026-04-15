// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.block.decor.slabs.BlockModSlab;
import net.minecraft.block.Block;
import net.minecraft.item.ItemSlab;

public class ItemBlockModSlab extends ItemSlab
{
    public ItemBlockModSlab(final Block par1) {
        super(par1, ((BlockModSlab)par1).getSingleBlock(), ((BlockModSlab)par1).getFullBlock());
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return this.field_150939_a.func_149739_a().replaceAll("tile.", "tile.botania:");
    }
}
