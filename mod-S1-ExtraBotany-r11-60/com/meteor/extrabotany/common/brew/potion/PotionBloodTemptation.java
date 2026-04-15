// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.SharedMonsterAttributes;

public class PotionBloodTemptation extends PotionMod
{
    public PotionBloodTemptation() {
        super("bloodtemptation", true, 14423100, 6);
        this.func_111184_a(SharedMonsterAttributes.field_111264_e, "8107BD5F-4CF8-4030-441D-534C1F140890", 0.05000000074505806, 1);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onTakenDamage(final LivingHurtEvent event) {
        final Entity attacker = event.getSource().func_76364_f();
        if (attacker instanceof EntityLivingBase) {
            final EntityLivingBase living = (EntityLivingBase)attacker;
            if (living.func_70644_a(ModPotions.bloodtemptation)) {
                final int level = living.func_70660_b(ModPotions.bloodtemptation).func_76458_c();
                living.func_70691_i(event.getAmount() * 0.1f * level);
                ExtraBotanyAPI.addPotionEffect(event.getEntityLiving(), ModPotions.bloodtemptation, 100, 10, true);
            }
        }
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return duration % 20 == 0;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase living, final int amplified) {
        if (living instanceof EntityPlayer) {
            ((EntityPlayer)living).func_71020_j(0.1f * amplified);
        }
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
