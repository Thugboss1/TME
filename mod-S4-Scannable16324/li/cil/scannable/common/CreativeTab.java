// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common;

import li.cil.scannable.common.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public final class CreativeTab extends CreativeTabs
{
    CreativeTab() {
        super("scannable");
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(Items.scanner);
    }
}
