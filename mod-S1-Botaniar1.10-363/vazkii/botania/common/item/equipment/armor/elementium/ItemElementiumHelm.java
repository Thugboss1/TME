// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.elementium;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.mana.IManaDiscountArmor;

public class ItemElementiumHelm extends ItemElementiumArmor implements IManaDiscountArmor
{
    public ItemElementiumHelm() {
        this("elementiumHelm");
    }
    
    public ItemElementiumHelm(final String name) {
        super(EntityEquipmentSlot.HEAD, name);
    }
    
    @Override
    public float getPixieChance(final ItemStack stack) {
        return 0.11f;
    }
    
    @Override
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.1f : 0.0f;
    }
}
