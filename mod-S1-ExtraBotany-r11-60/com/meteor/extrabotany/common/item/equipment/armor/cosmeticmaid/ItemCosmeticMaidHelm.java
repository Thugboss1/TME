// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid;

import javax.annotation.Nullable;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.mana.IManaDiscountArmor;

public class ItemCosmeticMaidHelm extends ItemCosmeticMaidArmor implements IManaDiscountArmor
{
    public ItemCosmeticMaidHelm() {
        this("cosmeticmaidhelm");
    }
    
    public ItemCosmeticMaidHelm(final String name) {
        super(EntityEquipmentSlot.HEAD, name);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (this.hasArmorSet(player)) {
            ExtraBotanyAPI.unlockAdvancement(player, "armorsetCos");
        }
    }
    
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.6f : 0.0f;
    }
}
