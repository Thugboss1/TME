// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.block.Block;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;

public class ak
{
    public static String a(final Item item) {
        if (item == null) {
            return a("itemname.air");
        }
        if (item instanceof ItemBlock) {
            final Class<? extends Block> blockClass = ((ItemBlock)item).func_179223_d().getClass();
            final String langKey = "itemname.blockclass." + blockClass.getSimpleName();
            if (I18n.func_188566_a(langKey)) {
                return a(langKey);
            }
        }
        return a("itemname.unknown");
    }
    
    private ak() {
    }
    
    private static String a(final String key) {
        return I18n.func_135052_a(key, new Object[0]);
    }
}
