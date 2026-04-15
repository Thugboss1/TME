// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import biomesoplenty.api.enums.BOPGems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemGem extends Item
{
    public ItemGem() {
        this.func_77627_a(true);
        this.func_77656_e(0);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final BOPGems gemType : BOPGems.values()) {
                subItems.add((Object)new ItemStack((Item)this, 1, gemType.ordinal()));
            }
        }
    }
    
    public int func_77647_b(final int metadata) {
        return metadata;
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int meta = stack.func_77960_j();
        String gemName;
        try {
            gemName = BOPGems.values()[meta].func_176610_l();
        }
        catch (final Exception e) {
            gemName = Integer.toString(meta);
        }
        return super.func_77658_a() + "_" + gemName;
    }
}
