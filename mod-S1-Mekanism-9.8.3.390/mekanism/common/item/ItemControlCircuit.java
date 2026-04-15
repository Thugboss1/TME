// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.tier.BaseTier;
import mekanism.common.base.IMetaItem;

public class ItemControlCircuit extends ItemMekanism implements IMetaItem
{
    public ItemControlCircuit() {
        this.func_77627_a(true);
    }
    
    @Override
    public String getTexture(final int meta) {
        return BaseTier.values()[meta].getSimpleName() + "ControlCircuit";
    }
    
    @Override
    public int getVariants() {
        return BaseTier.values().length - 1;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tabs)) {
            for (final BaseTier tier : BaseTier.values()) {
                if (tier.isObtainable()) {
                    itemList.add((Object)new ItemStack((Item)this, 1, tier.ordinal()));
                }
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack item) {
        return "item." + BaseTier.values()[item.func_77952_i()].getSimpleName() + "ControlCircuit";
    }
}
