// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.magic;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentReaper extends Enchantment
{
    public static EnchantmentReaper instance;
    
    public EnchantmentReaper() {
        super(Enchantment.Rarity.RARE, EnumEnchantmentType.WEAPON, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND, EntityEquipmentSlot.OFFHAND });
        this.func_77322_b("draconicevolution.reaperEnchant");
        this.setRegistryName(new ResourceLocation("draconicevolution", "enchant_reaper"));
    }
    
    public static void init() {
        EnchantmentReaper.instance = new EnchantmentReaper();
        ForgeRegistries.ENCHANTMENTS.register((IForgeRegistryEntry)EnchantmentReaper.instance);
    }
    
    public int func_77325_b() {
        return 5;
    }
    
    public int func_77321_a(final int level) {
        return 1 + 10 * (level - 1);
    }
    
    public int func_77317_b(final int level) {
        return super.func_77321_a(level) + 50;
    }
}
