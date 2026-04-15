// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.handlers;

import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import com.focamacho.vampiresneedumbrellas.config.ConfigUmbrella;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.ai.attributes.IAttribute;

public class VampirismHandler
{
    public static IAttribute sunDamage;
    
    public static void applyEffect(final ItemStack stack, final World worldIn, final Entity entityIn, final boolean breakable) {
        if (canApplyEffect(entityIn)) {
            final EntityPlayer player = (EntityPlayer)entityIn;
            if (((ConfigUmbrella.umbrellaMainHand && player.func_184614_ca().equals(stack)) || (ConfigUmbrella.umbrellaOffHand && player.func_184592_cb().equals(stack))) && !player.func_70644_a(ModPotions.sunscreen)) {
                player.func_70690_d(new PotionEffect(ModPotions.sunscreen, ConfigUmbrella.umbrellaProtectionTime * 20, 5, false, false));
                if (breakable) {
                    stack.func_77972_a(ConfigUmbrella.umbrellaProtectionTime, (EntityLivingBase)player);
                }
            }
        }
    }
    
    public static void applyCreativeEffect(final ItemStack stack, final World worldIn, final Entity entityIn) {
        if (entityIn instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityIn;
            if (ConfigUmbrella.creativeUmbrellaConfigs && ((ConfigUmbrella.umbrellaMainHand && player.func_184614_ca().equals(stack)) || (ConfigUmbrella.umbrellaOffHand && player.func_184592_cb().equals(stack)))) {
                if (!player.func_70644_a(ModPotions.sunscreen)) {
                    player.func_70690_d(new PotionEffect(ModPotions.sunscreen, ConfigUmbrella.umbrellaProtectionTime * 20, 5, false, false));
                }
            }
            else if ((player.func_184614_ca().equals(stack) || player.func_184592_cb().equals(stack)) && !player.func_70644_a(ModPotions.sunscreen)) {
                player.func_70690_d(new PotionEffect(ModPotions.sunscreen, ConfigUmbrella.umbrellaProtectionTime * 20, 5, false, false));
            }
        }
    }
    
    public static void applyBaubleEffect(final ItemStack stack, final World worldIn, final Entity entityIn, final boolean breakable) {
        if (canApplyEffect(entityIn)) {
            final EntityPlayer player = (EntityPlayer)entityIn;
            if (!player.func_70644_a(ModPotions.sunscreen)) {
                player.func_70690_d(new PotionEffect(ModPotions.sunscreen, ConfigUmbrella.umbrellaProtectionTime * 20, 5, false, false));
                if (breakable) {
                    stack.func_77972_a(ConfigUmbrella.umbrellaProtectionTime, (EntityLivingBase)player);
                }
            }
        }
    }
    
    private static boolean canApplyEffect(final Entity entity) {
        if (entity.field_70170_p.field_72995_K || !(entity instanceof EntityPlayer)) {
            return false;
        }
        final VampirePlayer vampire = VampirePlayer.get((EntityPlayer)entity);
        return vampire.isGettingSundamage();
    }
    
    static {
        VampirismHandler.sunDamage = VReference.sunDamage;
    }
}
