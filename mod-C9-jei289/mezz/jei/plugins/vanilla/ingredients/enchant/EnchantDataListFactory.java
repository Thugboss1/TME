// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.enchant;

import java.util.Iterator;
import java.util.Collection;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.ArrayList;
import net.minecraft.enchantment.EnchantmentData;
import java.util.List;

public final class EnchantDataListFactory
{
    private EnchantDataListFactory() {
    }
    
    public static List<EnchantmentData> create() {
        final List<EnchantmentData> enchantData = new ArrayList<EnchantmentData>();
        final Collection<Enchantment> enchants = ForgeRegistries.ENCHANTMENTS.getValuesCollection();
        for (final Enchantment enchant : enchants) {
            for (int lvl = enchant.func_77319_d(); lvl <= enchant.func_77325_b(); ++lvl) {
                enchantData.add(new EnchantmentData(enchant, lvl));
            }
        }
        return enchantData;
    }
}
