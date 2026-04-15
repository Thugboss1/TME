// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items.enchantment;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnchantmentDamage;
import de.teamlapen.vampirism.items.ItemPitchfork;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentVampireSlayer extends Enchantment
{
    public EnchantmentVampireSlayer(final Enchantment.Rarity rarityIn) {
        super(rarityIn, EnumEnchantmentType.WEAPON, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND });
        this.func_77322_b("vampirism.vampire_slayer");
        this.setRegistryName("vampirism", "vampireslayer");
    }
    
    public float func_152376_a(final int level, final EnumCreatureAttribute creatureType) {
        return (creatureType == VReference.VAMPIRE_CREATURE_ATTRIBUTE) ? (level * 2.5f) : 0.0f;
    }
    
    public int func_77318_a(final int level, final DamageSource source) {
        return super.func_77318_a(level, source);
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemPitchfork) || super.canApplyAtEnchantingTable(stack);
    }
    
    public boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && !(ench instanceof EnchantmentDamage);
    }
    
    public int func_77317_b(final int enchantmentLevel) {
        return this.func_77321_a(enchantmentLevel) + 20;
    }
    
    public int func_77325_b() {
        return 5;
    }
    
    public int func_77321_a(final int enchantmentLevel) {
        return 3 + (enchantmentLevel - 1) * 10;
    }
    
    public void func_151368_a(final EntityLivingBase user, final Entity target, final int level) {
        super.func_151368_a(user, target, level);
    }
}
