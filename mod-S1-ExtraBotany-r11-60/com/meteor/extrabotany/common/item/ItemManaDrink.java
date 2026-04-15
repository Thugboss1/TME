// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaGivingItem;

public class ItemManaDrink extends ItemFoodMod implements IManaGivingItem
{
    public ItemManaDrink() {
        super(1, 0.1f, false, "manadrink");
    }
    
    public void func_77849_c(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        super.func_77849_c(stack, worldIn, player);
        if (player.func_70996_bM()) {
            player.func_70691_i(5.0f);
        }
        player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 1200, 0));
        player.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 1200, 0));
        player.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 1200, 0));
        player.func_70690_d(new PotionEffect(MobEffects.field_76430_j, 1200, 0));
        ManaItemHandler.dispatchManaExact(stack, player, 10000, true);
        player.func_191521_c(new ItemStack(ModItems.material, 1, 4));
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.DRINK;
    }
}
