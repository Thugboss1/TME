// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockMod extends ItemBlock
{
    public ItemBlockMod(final Block block) {
        super(block);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return this.getUnlocalizedNameInefficiently_(par1ItemStack).replaceAll("tile.", "tile.botania:");
    }
    
    public String getUnlocalizedNameInefficiently_(final ItemStack stack) {
        return super.func_77657_g(stack);
    }
}
