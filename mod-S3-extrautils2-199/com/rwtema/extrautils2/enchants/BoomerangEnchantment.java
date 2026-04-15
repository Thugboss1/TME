// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.enchants;

import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;

public class BoomerangEnchantment extends XUEnchantment
{
    public static EnumEnchantmentType BOOMERANG_TYPE;
    
    public BoomerangEnchantment(final String name, final int maxLevel, final Enchantment.Rarity rarityIn) {
        super(name, maxLevel, rarityIn, BoomerangEnchantment.BOOMERANG_TYPE, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND, EntityEquipmentSlot.OFFHAND });
        this.register();
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return StackHelper.isNonNull(stack) && stack.func_77973_b() == XU2Entries.boomerang.value;
    }
    
    public boolean isAllowedOnBooks() {
        return false;
    }
    
    static {
        BoomerangEnchantment.BOOMERANG_TYPE = XUEnchantment.getOrRegisterEnchantmentType("BOOMERANG");
    }
}
