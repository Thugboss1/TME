// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.elementium;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;

public class ItemElementiumChest extends ItemElementiumArmor
{
    public ItemElementiumChest() {
        super(EntityEquipmentSlot.CHEST, "elementiumChest");
    }
    
    @Override
    public float getPixieChance(final ItemStack stack) {
        return 0.17f;
    }
}
