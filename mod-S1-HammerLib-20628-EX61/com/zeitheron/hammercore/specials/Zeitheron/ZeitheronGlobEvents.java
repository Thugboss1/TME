// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.specials.Zeitheron;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.client.HCClientOptions;
import com.zeitheron.hammercore.utils.color.ColorNamePicker;
import com.zeitheron.hammercore.client.color.PlayerInterpolator;
import com.zeitheron.hammercore.utils.color.Rainbow;
import com.zeitheron.hammercore.ServerHCClientPlayerData;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import com.zeitheron.hammercore.annotations.MCFBus;

@MCFBus(log = false)
public class ZeitheronGlobEvents
{
    final UUID damageBonusUUID;
    
    public ZeitheronGlobEvents() {
        this.damageBonusUUID = UUID.fromString("63fa4c48-5b56-4080-9727-d5d59663e603");
    }
    
    public float calculateMultipl(final EntityPlayer player) {
        float addf = 0.0f;
        final HCClientOptions clopts = ServerHCClientPlayerData.getOptionsFor(player);
        NBTTagCompound interp = null;
        if (clopts.customData != null && clopts.customData.func_150297_b("EyeColor", 10)) {
            interp = clopts.customData.func_74775_l("EyeColor");
        }
        final int rendered = (interp != null && interp.func_150297_b("RainbowCycle", 3)) ? Rainbow.doIt(0L, interp.func_74762_e("RainbowCycle") * 50) : PlayerInterpolator.getRendered(player, interp);
        final int mse = ColorNamePicker.red.computeMSE(rendered);
        if (mse < 5000) {
            addf += (5000 - mse) / 500.0f;
        }
        return addf;
    }
    
    @SubscribeEvent
    public void playerHurt(final LivingHurtEvent e) {
        if (e.getEntityLiving() instanceof EntityPlayer && ((EntityPlayer)e.getEntityLiving()).func_146103_bH().getName().equalsIgnoreCase("Zeitheron")) {
            final EntityPlayer player = (EntityPlayer)e.getEntityLiving();
            if (!player.field_70170_p.field_72995_K && player instanceof EntityPlayerMP && player.field_70173_aa - player.func_142013_aG() == 1) {
                HCNet.INSTANCE.sendTo(new PacketZeitheronHurt().setTime(player.field_70173_aa), (EntityPlayerMP)player);
            }
        }
    }
    
    @SubscribeEvent
    public void playerTick(final TickEvent.PlayerTickEvent e) {
        final EntityPlayer player = e.player;
        if (!player.field_70170_p.field_72995_K && player instanceof EntityPlayerMP && player.field_70173_aa - player.func_142013_aG() == 1) {
            HCNet.INSTANCE.sendTo(new PacketZeitheronAttack().setTime(player.field_70173_aa), (EntityPlayerMP)player);
        }
        if (e.phase == TickEvent.Phase.END && player.func_146103_bH().getName().equalsIgnoreCase("Zeitheron") && player.field_70173_aa % 5 == 0) {
            player.func_70050_g(300);
            final HCClientOptions options = ServerHCClientPlayerData.getOptionsFor(player);
            final NBTTagCompound data = (options == null) ? new NBTTagCompound() : options.getCustomData();
            player.field_71075_bZ.field_75101_c = (!data.func_74764_b("Flight") || data.func_74767_n("Flight"));
            if (!player.field_71075_bZ.field_75101_c && player.field_71075_bZ.field_75100_b) {
                player.field_71075_bZ.field_75100_b = false;
            }
            final IAttributeInstance dmg = player.func_110148_a(SharedMonsterAttributes.field_111264_e);
            final IAttributeInstance armor = player.func_110148_a(SharedMonsterAttributes.field_188791_g);
            final IAttributeInstance atksp = player.func_110148_a(SharedMonsterAttributes.field_188790_f);
            final boolean rage = !data.func_74764_b("Rage") || data.func_74767_n("Rage");
            if (atksp != null) {
                atksp.func_188479_b(this.damageBonusUUID);
                if (rage) {
                    atksp.func_111121_a(new AttributeModifier(this.damageBonusUUID, "AttackSpeedReset", 2.0, 2));
                }
            }
            final float mult = this.calculateMultipl(player);
            if (dmg != null) {
                dmg.func_188479_b(this.damageBonusUUID);
                if (rage) {
                    dmg.func_111121_a(new AttributeModifier(this.damageBonusUUID, "AttackBonus", (double)mult, 2));
                }
            }
            if (armor != null) {
                armor.func_188479_b(this.damageBonusUUID);
                if (rage) {
                    armor.func_111121_a(new AttributeModifier(this.damageBonusUUID, "ArmorBonus", (double)(mult * 4.0f), 0));
                }
            }
        }
    }
}
