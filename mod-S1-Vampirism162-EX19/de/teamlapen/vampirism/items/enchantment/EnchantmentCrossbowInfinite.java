// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items.enchantment;

import de.teamlapen.vampirism.core.ModEnchantments;
import de.teamlapen.vampirism.items.ItemTechCrossbow;
import de.teamlapen.vampirism.items.VampirismItemCrossbow;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentCrossbowInfinite extends Enchantment
{
    public EnchantmentCrossbowInfinite(final Enchantment.Rarity rarityIn) {
        super(rarityIn, VReference.CROSSBOW_ENCHANTMENT, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND });
        this.func_77322_b("arrowInfinite");
        this.setRegistryName("vampirism", "crossbowinfinite");
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof VampirismItemCrossbow && !(stack.func_77973_b() instanceof ItemTechCrossbow);
    }
    
    protected boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && ench != ModEnchantments.crossbowfrugality;
    }
    
    public int func_77317_b(final int enchantmentLevel) {
        return 50;
    }
    
    public int func_77325_b() {
        return 1;
    }
    
    public int func_77321_a(final int enchantmentLevel) {
        return 20;
    }
}
