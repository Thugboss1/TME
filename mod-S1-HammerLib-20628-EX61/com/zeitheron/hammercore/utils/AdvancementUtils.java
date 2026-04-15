// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.Iterator;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.PacketAdvancementToast;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.advancements.Advancement;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

public class AdvancementUtils
{
    public static boolean isAdvancementCompleted(final ResourceLocation advancement, final EntityPlayer player) {
        if (player instanceof EntityPlayerMP && !player.field_70170_p.field_72995_K && player.func_184102_h() != null) {
            final EntityPlayerMP mp = (EntityPlayerMP)player;
            final MinecraftServer mc = player.func_184102_h();
            final Advancement adv = mc.func_191949_aK().func_192778_a(advancement);
            return adv != null && mp.func_192039_O().func_192747_a(adv).func_192105_a();
        }
        return false;
    }
    
    public static void completeAdvancement(final ResourceLocation advancement, final EntityPlayer player) {
        if (player instanceof EntityPlayerMP && !player.field_70170_p.field_72995_K && player.func_184102_h() != null) {
            final EntityPlayerMP mp = (EntityPlayerMP)player;
            final MinecraftServer mc = player.func_184102_h();
            final Advancement adv = mc.func_191949_aK().func_192778_a(advancement);
            if (adv == null) {
                return;
            }
            final boolean done = mp.func_192039_O().func_192747_a(adv).func_192105_a();
            if (!done) {
                for (final String criteria : mp.func_192039_O().func_192747_a(adv).func_192107_d()) {
                    mp.func_192039_O().func_192747_a(adv).func_192109_a(criteria);
                }
            }
            if (!done && mp.func_192039_O().func_192747_a(adv).func_192105_a()) {
                HCNet.INSTANCE.sendTo(new PacketAdvancementToast(advancement), mp);
            }
        }
    }
}
