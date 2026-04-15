// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import binnie.core.util.I18N;
import binnie.botany.blocks.PlantType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemWeed extends ItemBlock
{
    public ItemWeed(final Block block) {
        super(block);
        this.func_77627_a(true);
        this.field_77787_bX = true;
    }
    
    public String func_77653_i(final ItemStack stack) {
        return I18N.localise("botany.plant." + PlantType.values()[stack.func_77952_i()].func_176610_l());
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
}
