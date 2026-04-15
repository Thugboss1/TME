// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.combatmaid;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemCombatMaidChestDarkened extends ItemCombatMaidChest
{
    public static final String TAG_NIGHT = "isnight";
    
    public ItemCombatMaidChestDarkened() {
        super("combatmaidchestdarkened");
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (this.hasArmorSet(player) && !world.func_72935_r()) {
            ItemNBTHelper.setBoolean(stack, "isnight", true);
            player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 300, 1));
        }
        else {
            ItemNBTHelper.setBoolean(stack, "isnight", false);
        }
    }
}
