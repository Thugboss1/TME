// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.entry;

import jeresources.util.TranslationHelper;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentEntry
{
    private Enchantment enchantment;
    
    public EnchantmentEntry(final Enchantment enchantment) {
        this.enchantment = enchantment;
    }
    
    public String getTranslatedWithLevels() {
        String s = this.enchantment.func_77316_c(1);
        if (this.enchantment.func_77319_d() != this.enchantment.func_77325_b()) {
            s = s + "-" + TranslationHelper.translateToLocal("enchantment.level." + this.enchantment.func_77325_b());
        }
        return s;
    }
    
    public Enchantment getEnchantment() {
        return this.enchantment;
    }
}
