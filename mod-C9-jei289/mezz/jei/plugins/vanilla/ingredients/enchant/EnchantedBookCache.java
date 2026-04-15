// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.enchant;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mezz.jei.startup.PlayerJoinedWorldEvent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import mezz.jei.collect.Table;

public class EnchantedBookCache
{
    private final Table<ResourceLocation, Integer, ItemStack> cache;
    
    public EnchantedBookCache() {
        this.cache = Table.hashBasedTable();
    }
    
    public ItemStack getEnchantedBook(final EnchantmentData enchantmentData) {
        final Enchantment enchantment = enchantmentData.field_76302_b;
        final ResourceLocation registryName = enchantment.getRegistryName();
        if (registryName == null) {
            throw new IllegalArgumentException("Enchantment has no registry name: " + enchantment.func_77320_a());
        }
        return this.cache.computeIfAbsent(registryName, enchantmentData.field_76303_c, () -> ItemEnchantedBook.func_92111_a(enchantmentData));
    }
    
    @SubscribeEvent
    public void onPlayerJoinedWorldEvent(final PlayerJoinedWorldEvent event) {
        this.cache.clear();
    }
}
