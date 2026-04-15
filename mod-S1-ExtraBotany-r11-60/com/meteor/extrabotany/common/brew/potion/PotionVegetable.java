// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.brew.ModPotions;
import baubles.api.BaublesApi;
import com.meteor.extrabotany.common.item.ModItems;
import com.meteor.extrabotany.common.core.handler.PersistentVariableHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionVegetable extends PotionMod
{
    public PotionVegetable() {
        super("vegetable", false, 64154, 9);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onPlayerHurt(final LivingHurtEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)) {
            return;
        }
        if (event.getSource().func_76364_f() == null || !(event.getSource().func_76364_f() instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        final EntityPlayer attacker = (EntityPlayer)event.getSource().func_76364_f();
        final boolean p = PersistentVariableHandler.contributors.contains(player.func_146103_bH().getName()) && BaublesApi.isBaubleEquipped(player, ModItems.mask) == -1;
        final boolean a = PersistentVariableHandler.contributors.contains(attacker.func_146103_bH().getName()) && BaublesApi.isBaubleEquipped(attacker, ModItems.mask) == -1;
        if (p && !a) {
            ExtraBotanyAPI.addPotionEffect((EntityLivingBase)attacker, ModPotions.vegetable, 200, 10, false);
        }
        if (a && !p) {
            ExtraBotanyAPI.addPotionEffect((EntityLivingBase)player, ModPotions.vegetable, 200, 10, false);
        }
        if (!a && !p && attacker.func_70644_a(ModPotions.vegetable)) {
            final int attackerAmp = attacker.func_70660_b(ModPotions.vegetable).func_76458_c();
            final int playerAmp = player.func_70644_a(ModPotions.vegetable) ? player.func_70660_b(ModPotions.vegetable).func_76458_c() : 0;
            final int hatsToGive = Math.min(10 - playerAmp, attackerAmp);
            player.func_70690_d(new PotionEffect(ModPotions.vegetable, 200, playerAmp + hatsToGive));
            attacker.func_184589_d(ModPotions.vegetable);
            if (attackerAmp > hatsToGive) {
                player.func_70690_d(new PotionEffect(ModPotions.vegetable, 200, attackerAmp - hatsToGive));
            }
        }
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
