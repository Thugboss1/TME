// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.EnchantmentPredicate;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentData
{
    private Enchantment enchantment;
    private final MinMaxBoundsData levels;
    
    public EnchantmentData() {
        this.levels = new MinMaxBoundsData();
    }
    
    public EnchantmentPredicate buildPredicate() {
        final MinMaxBounds bounds = this.levels.buildBounds();
        if (this.enchantment == null && bounds == MinMaxBounds.field_192516_a) {
            return new EnchantmentPredicate();
        }
        return new EnchantmentPredicate(this.enchantment, bounds);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "enchantment path", notes = "Sets the enchantment.")
    public void setEnchantment(final String enchantment) {
        this.enchantment = Enchantment.func_180305_b(enchantment);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max levels.")
    public void setLevelsMinMax(final float min, final float max) {
        this.setLevelsMin(min);
        this.setLevelsMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min level.")
    public void setLevelsMin(final float min) {
        this.levels.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max level.")
    public void setLevelsMax(final float max) {
        this.levels.setMax(max);
    }
}
