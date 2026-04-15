// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemGildedMashedPotato extends ItemFoodMod
{
    public ItemGildedMashedPotato() {
        super(4, 0.2f, false, "gildedmashedpotato");
    }
    
    public void func_77849_c(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        super.func_77849_c(stack, worldIn, player);
        player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 600, 3));
        player.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 600, 3));
        player.func_70690_d(new PotionEffect(MobEffects.field_76444_x, 600, 1));
    }
}
