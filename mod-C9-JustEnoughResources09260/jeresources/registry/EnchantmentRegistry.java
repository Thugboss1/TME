// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.registry;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.enchantment.Enchantment;
import java.util.HashSet;
import jeresources.entry.EnchantmentEntry;
import java.util.Set;

public class EnchantmentRegistry
{
    private Set<EnchantmentEntry> enchantments;
    private static EnchantmentRegistry instance;
    
    public static EnchantmentRegistry getInstance() {
        if (EnchantmentRegistry.instance == null) {
            return EnchantmentRegistry.instance = new EnchantmentRegistry();
        }
        return EnchantmentRegistry.instance;
    }
    
    public EnchantmentRegistry() {
        this.enchantments = new HashSet<EnchantmentEntry>();
        for (final Enchantment enchantment : getEnchants()) {
            if (enchantment != null) {
                this.enchantments.add(new EnchantmentEntry(enchantment));
            }
        }
    }
    
    public Set<EnchantmentEntry> getEnchantments(final ItemStack itemStack) {
        final Set<EnchantmentEntry> set = new HashSet<EnchantmentEntry>();
        for (final EnchantmentEntry enchantment : this.enchantments) {
            if (itemStack.func_77973_b() == Items.field_151122_aG && enchantment.getEnchantment().isAllowedOnBooks()) {
                set.add(enchantment);
            }
            else {
                if (!enchantment.getEnchantment().func_92089_a(itemStack)) {
                    continue;
                }
                set.add(enchantment);
            }
        }
        return set;
    }
    
    private void excludeFormRegistry(final Enchantment enchantment) {
        this.enchantments.removeIf(enchantmentEntry -> enchantmentEntry.getEnchantment().getRegistryName().toString().equals(enchantment.getRegistryName().toString()));
    }
    
    private void excludeFormRegistry(final String sEnchantment) {
        for (final Enchantment enchantment : getEnchants()) {
            if (enchantment != null && enchantment.getRegistryName().toString().toLowerCase().contains(sEnchantment.toLowerCase())) {
                this.excludeFormRegistry(enchantment);
            }
        }
    }
    
    public void removeAll(final String[] excludedEnchants) {
        for (final String enchant : excludedEnchants) {
            this.excludeFormRegistry(enchant);
        }
    }
    
    private static Iterable<Enchantment> getEnchants() {
        return (Iterable<Enchantment>)Enchantment.field_185264_b;
    }
}
