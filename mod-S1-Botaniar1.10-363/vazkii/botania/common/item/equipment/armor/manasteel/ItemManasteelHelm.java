// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.manasteel;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.mana.IManaDiscountArmor;

public class ItemManasteelHelm extends ItemManasteelArmor implements IManaDiscountArmor
{
    public ItemManasteelHelm() {
        this("manasteelHelm");
    }
    
    public ItemManasteelHelm(final String name) {
        super(EntityEquipmentSlot.HEAD, name);
    }
    
    @Override
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.1f : 0.0f;
    }
}
