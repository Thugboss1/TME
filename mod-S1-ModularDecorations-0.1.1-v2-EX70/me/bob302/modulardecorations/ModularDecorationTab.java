// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations;

import me.bob302.modulardecorations.common.registry.RegistryItems;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class ModularDecorationTab extends CreativeTabs
{
    public ModularDecorationTab() {
        super("modulardecorations");
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(RegistryItems.SATELLITE_DISH);
    }
}
