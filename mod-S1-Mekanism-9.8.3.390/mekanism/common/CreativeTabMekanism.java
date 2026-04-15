// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabMekanism extends CreativeTabs
{
    public CreativeTabMekanism() {
        super("tabMekanism");
    }
    
    @Nonnull
    public ItemStack func_78016_d() {
        return new ItemStack(MekanismItems.AtomicAlloy);
    }
}
