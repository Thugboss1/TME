// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import net.minecraft.advancements.critereon.EnchantmentPredicate;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.advancements.critereon.MinMaxBounds;

public class EnchantmentData
{
    private MinMaxBounds levels;
    private Enchantment enchantment;
    
    public EnchantmentData() {
        this.levels = MinMaxBounds.field_192516_a;
    }
    
    public EnchantmentPredicate buildPredicate() {
        if (this.enchantment == null && this.levels == MinMaxBounds.field_192516_a) {
            return new EnchantmentPredicate();
        }
        return new EnchantmentPredicate(this.enchantment, this.levels);
    }
    
    public void setEnchantment(final String enchantment) throws Exception {
        this.enchantment = Enchantment.func_180305_b(enchantment);
        if (this.enchantment == null) {
            throw new Exception(enchantment + " is not a valid enchantment id!");
        }
    }
    
    public void setMinMaxBounds(final MinMaxBounds levels) {
        this.levels = levels;
    }
}
