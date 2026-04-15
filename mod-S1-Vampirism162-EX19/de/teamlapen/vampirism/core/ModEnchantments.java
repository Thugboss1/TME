// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.items.enchantment.EnchantmentVampireSlayer;
import de.teamlapen.vampirism.items.enchantment.EnchantmentArrowFrugality;
import de.teamlapen.vampirism.items.enchantment.EnchantmentCrossbowInfinite;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class ModEnchantments
{
    public static final EnchantmentCrossbowInfinite crossbowinfinite;
    public static final EnchantmentArrowFrugality crossbowfrugality;
    public static final EnchantmentVampireSlayer vampireslayer;
    
    static void registerEnchantments(final IForgeRegistry<Enchantment> registry) {
        registry.register((IForgeRegistryEntry)new EnchantmentCrossbowInfinite(Enchantment.Rarity.VERY_RARE));
        registry.register((IForgeRegistryEntry)new EnchantmentArrowFrugality(Enchantment.Rarity.VERY_RARE));
        registry.register((IForgeRegistryEntry)new EnchantmentVampireSlayer(Enchantment.Rarity.UNCOMMON));
    }
    
    static {
        crossbowinfinite = UtilLib.getNull();
        crossbowfrugality = UtilLib.getNull();
        vampireslayer = UtilLib.getNull();
    }
}
