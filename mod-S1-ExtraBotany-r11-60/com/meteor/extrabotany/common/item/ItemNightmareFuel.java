// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemNightmareFuel extends ItemFoodMod
{
    public ItemNightmareFuel() {
        super(0, 0.0f, false, "nightmarefuel");
    }
    
    public void func_77849_c(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        player.field_71071_by.func_70441_a(new ItemStack(ModItems.spiritFuel));
        if (!player.func_70644_a(MobEffects.field_76444_x)) {
            player.func_70097_a(DamageSource.field_76376_m, 6.0f);
            player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 500, 1));
            player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 500, 1));
            player.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 500, 1));
            player.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 500, 1));
        }
        ExtraBotanyAPI.unlockAdvancement(player, "nightmarefuelEating");
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        return 1000;
    }
}
