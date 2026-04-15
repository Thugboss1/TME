// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util;

import java.util.function.Supplier;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class L9CreativeTab extends CreativeTabs
{
    private final LazyConstant<ItemStack> icon;
    
    public L9CreativeTab(final String name, final Supplier<ItemStack> iconFactory) {
        super(name);
        this.icon = new LazyConstant<ItemStack>(iconFactory);
    }
    
    public ItemStack func_78016_d() {
        return this.icon.get();
    }
}
