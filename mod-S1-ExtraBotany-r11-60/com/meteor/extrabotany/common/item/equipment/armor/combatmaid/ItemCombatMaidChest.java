// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.combatmaid;

import net.minecraft.inventory.EntityEquipmentSlot;

public class ItemCombatMaidChest extends ItemCombatMaidArmor
{
    public ItemCombatMaidChest() {
        this("combatmaidchest");
    }
    
    public ItemCombatMaidChest(final String name) {
        super(EntityEquipmentSlot.CHEST, name);
    }
}
