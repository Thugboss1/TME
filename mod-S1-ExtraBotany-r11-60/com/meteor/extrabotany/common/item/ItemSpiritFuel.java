// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSpiritFuel extends ItemFoodMod
{
    public ItemSpiritFuel() {
        super(0, 0.0f, false, "spiritfuel");
    }
    
    public void func_77849_c(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 500, 1));
        player.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 500, 1));
        player.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 500, 1));
        player.func_70690_d(new PotionEffect(MobEffects.field_188425_z, 500, 1));
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        return 1400;
    }
}
