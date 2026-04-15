// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.SpecialChat;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.common.MinecraftForge;

public class ProddingStickHandler
{
    public static void register() {
        MinecraftForge.EVENT_BUS.register((Object)new ProddingStickHandler());
    }
    
    @SubscribeEvent
    public void prod(final AttackEntityEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player == null || player.field_70170_p == null || player.field_70170_p.field_72995_K) {
            return;
        }
        final ItemStack heldItem = player.func_184614_ca();
        if (StackHelper.isNull(heldItem) || heldItem.func_77973_b() != Items.field_151055_y) {
            return;
        }
        final Entity targetEntity = event.getTarget();
        if (!targetEntity.func_70075_an() || targetEntity.func_85031_j((Entity)player) || !(targetEntity instanceof EntityLivingBase)) {
            return;
        }
        final double i = 1 + EnchantmentHelper.func_77501_a((EntityLivingBase)player) + (player.func_70051_ag() ? 1 : 0);
        if (i <= 0.0) {
            return;
        }
        final double d0 = targetEntity.field_70159_w;
        final double d2 = targetEntity.field_70181_x;
        final double d3 = targetEntity.field_70179_y;
        if (!targetEntity.func_70097_a(DamageSource.func_76365_a(player), 1.0E-4f)) {
            return;
        }
        final float rotation = player.field_70177_z * 3.1415927f / 180.0f;
        targetEntity.func_70024_g(-MathHelper.func_76126_a(rotation) * i * 0.5, 0.1, MathHelper.func_76134_b(rotation) * i * 0.5);
        final EntityPlayer entityPlayer = player;
        entityPlayer.field_70159_w *= 0.6;
        final EntityPlayer entityPlayer2 = player;
        entityPlayer2.field_70179_y *= 0.6;
        player.func_70031_b(false);
        if (targetEntity instanceof EntityPlayerMP && targetEntity.field_70133_I) {
            final EntityPlayerMP playerMP = (EntityPlayerMP)targetEntity;
            playerMP.field_71135_a.func_147359_a((Packet)new SPacketEntityVelocity(targetEntity));
            SpecialChat.sendChat((EntityPlayer)playerMP, (ITextComponent)Lang.chat("Poke!", new Object[0]));
            targetEntity.field_70133_I = false;
            targetEntity.field_70159_w = d0;
            targetEntity.field_70181_x = d2;
            targetEntity.field_70179_y = d3;
        }
        if (targetEntity instanceof EntityAnimal) {
            ((EntityAnimal)targetEntity).func_70604_c((EntityLivingBase)null);
        }
        player.func_130011_c(targetEntity);
        EnchantmentHelper.func_151384_a((EntityLivingBase)targetEntity, (Entity)player);
        heldItem.func_77961_a((EntityLivingBase)targetEntity, player);
        if (StackHelper.getStacksize(heldItem) <= 0) {
            player.field_71071_by.func_184437_d(heldItem);
        }
        player.func_71020_j(0.3f);
        event.setCanceled(true);
    }
}
