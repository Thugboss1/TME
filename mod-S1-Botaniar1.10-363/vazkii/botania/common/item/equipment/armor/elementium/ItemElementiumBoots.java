// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.elementium;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;

public class ItemElementiumBoots extends ItemElementiumArmor
{
    public ItemElementiumBoots() {
        super(EntityEquipmentSlot.FEET, "elementiumBoots");
    }
    
    @Override
    public float getPixieChance(final ItemStack stack) {
        return 0.09f;
    }
}
