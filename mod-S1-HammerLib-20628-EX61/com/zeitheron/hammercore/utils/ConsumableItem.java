// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.inventory.IInventory;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.Ingredient;

public class ConsumableItem
{
    public final Ingredient ingr;
    public final int amount;
    
    public static ConsumableItem of(final int amount, final Ingredient... ing) {
        return new ConsumableItem(amount, ing);
    }
    
    public static ConsumableItem of(final int amount, final Item... items) {
        return new ConsumableItem(amount, new Ingredient[] { Ingredient.func_193368_a(items) });
    }
    
    public static ConsumableItem of(final int amount, final String oredict) {
        return new ConsumableItem(amount, new Ingredient[] { (Ingredient)new OreIngredient(oredict) });
    }
    
    public static ConsumableItem of(final int amount, final ItemStack... stacks) {
        return new ConsumableItem(amount, new Ingredient[] { Ingredient.func_193369_a(stacks) });
    }
    
    public ConsumableItem(final int amount, final Ingredient... ing) {
        this.amount = amount;
        this.ingr = Ingredient.merge((Collection)Arrays.asList(ing));
    }
    
    public boolean canConsume(final IInventory inv) {
        int co = 0;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack s = inv.func_70301_a(i);
            if (!s.func_190926_b() && this.ingr.apply(s)) {
                co += s.func_190916_E();
            }
        }
        return co >= this.amount;
    }
    
    public boolean consume(final IInventory inv) {
        if (this.canConsume(inv)) {
            int co = this.amount;
            for (int i = 0; i < inv.func_70302_i_() && co > 0; ++i) {
                final ItemStack s = inv.func_70301_a(i);
                if (!s.func_190926_b() && this.ingr.apply(s)) {
                    final int c = Math.min(co, s.func_190916_E());
                    s.func_190918_g(c);
                    co -= c;
                }
            }
            return co == 0;
        }
        return false;
    }
}
