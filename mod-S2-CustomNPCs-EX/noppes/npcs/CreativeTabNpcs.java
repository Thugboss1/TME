// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabNpcs extends CreativeTabs
{
    public Item item;
    public int meta;
    
    public CreativeTabNpcs(final String label) {
        super(label);
        this.item = Items.field_151054_z;
        this.meta = 0;
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(this.item, 1, this.meta);
    }
}
