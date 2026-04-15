// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.network.SpecialChat;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionSecondChance extends XUPotion
{
    public PotionSecondChance() {
        super("Second Chance", false, 6356848);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onDeath(final LivingDeathEvent event) {
        final EntityLivingBase entityLiving = event.getEntityLiving();
        if (entityLiving.field_70170_p.field_72995_K) {
            return;
        }
        if (event.getSource().func_76357_e()) {
            return;
        }
        final PotionEffect curEffect = entityLiving.func_70660_b((Potion)this);
        if (curEffect == null) {
            return;
        }
        final NBTTagCompound entityData = entityLiving.getEntityData();
        if (entityData.func_74767_n("AlreadyHadOneChance")) {
            return;
        }
        entityLiving.func_184589_d((Potion)this);
        if (curEffect.func_76458_c() > 0) {
            entityLiving.func_70690_d(new PotionEffect(curEffect.func_188419_a(), curEffect.func_76459_b(), curEffect.func_76458_c() - 1, curEffect.func_82720_e(), curEffect.func_188418_e()));
        }
        entityLiving.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 200));
        entityLiving.func_70606_j(0.01f);
        entityLiving.func_70691_i(entityLiving.func_110138_aP());
        if (entityLiving instanceof EntityPlayer) {
            SpecialChat.sendChat((EntityPlayer)entityLiving, (ITextComponent)Lang.chat("Second Chance!", new Object[0]));
        }
        entityData.func_74757_a("AlreadyHadOneChance", true);
        event.setCanceled(true);
    }
}
