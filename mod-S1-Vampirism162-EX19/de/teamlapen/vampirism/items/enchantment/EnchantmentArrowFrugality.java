// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items.enchantment;

import de.teamlapen.vampirism.core.ModEnchantments;
import de.teamlapen.vampirism.items.VampirismItemCrossbow;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentArrowFrugality extends Enchantment
{
    public EnchantmentArrowFrugality(final Enchantment.Rarity rarityIn) {
        super(rarityIn, VReference.CROSSBOW_ENCHANTMENT, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND });
        this.func_77322_b("vampirism.arrow_frugality");
        this.setRegistryName("vampirism", "crossbowfrugality");
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof VampirismItemCrossbow;
    }
    
    protected boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && ench != ModEnchantments.crossbowinfinite;
    }
    
    public int func_77317_b(final int enchantmentLevel) {
        return 50;
    }
    
    public int func_77325_b() {
        return 2;
    }
    
    public int func_77321_a(final int enchantmentLevel) {
        return 10 + enchantmentLevel * 5;
    }
}
