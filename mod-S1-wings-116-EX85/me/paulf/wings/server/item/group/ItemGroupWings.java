// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.item.group;

import me.paulf.wings.server.item.WingsItems;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public final class ItemGroupWings extends CreativeTabs
{
    private ItemGroupWings() {
        super("wings");
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(WingsItems.ANGEL_WINGS);
    }
    
    public static ItemGroupWings instance() {
        return Holder.INSTANCE;
    }
    
    private static final class Holder
    {
        private static final ItemGroupWings INSTANCE;
        
        static {
            INSTANCE = new ItemGroupWings(null);
        }
    }
}
