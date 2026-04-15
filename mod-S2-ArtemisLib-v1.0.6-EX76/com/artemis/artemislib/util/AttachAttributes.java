// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import com.artemis.artemislib.compatibilities.sizeCap.ISizeCap;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.artemis.artemislib.compatibilities.sizeCap.SizeCapPro;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.ai.attributes.AbstractAttributeMap;
import com.artemis.artemislib.util.attributes.ArtemisLibAttributes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.EntityEvent;

public class AttachAttributes
{
    @SubscribeEvent
    public void attachAttributes(final EntityEvent.EntityConstructing event) {
        if (event.getEntity() instanceof EntityLivingBase) {
            final EntityLivingBase entity = (EntityLivingBase)event.getEntity();
            final AbstractAttributeMap map = entity.func_110140_aT();
            map.func_111150_b(ArtemisLibAttributes.ENTITY_HEIGHT);
            map.func_111150_b(ArtemisLibAttributes.ENTITY_WIDTH);
        }
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        final EntityPlayer player = event.player;
        if (player.hasCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null)) {
            final ISizeCap cap = (ISizeCap)player.getCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null);
            final boolean hasHeightModifier = player.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_HEIGHT).func_111122_c().isEmpty();
            final boolean hasWidthModifier = player.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_WIDTH).func_111122_c().isEmpty();
            final double heightAttribute = player.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_HEIGHT).func_111126_e();
            final double widthAttribute = player.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_WIDTH).func_111126_e();
            float height = (float)(cap.getDefaultHeight() * heightAttribute);
            float width = (float)(cap.getDefaultWidth() * widthAttribute);
            if (!hasHeightModifier || !hasWidthModifier) {
                if (!cap.getTrans()) {
                    cap.setDefaultHeight(1.8f);
                    cap.setDefaultWidth(0.6f);
                    cap.setTrans(true);
                }
                if (cap.getTrans()) {
                    float eyeHeight = (float)(player.getDefaultEyeHeight() * heightAttribute);
                    if (player.func_70093_af()) {
                        height *= 0.9166667f;
                        eyeHeight *= 0.9382716f;
                    }
                    if (player.func_184613_cA()) {
                        height *= 0.33f;
                    }
                    if (player.func_70608_bn()) {
                        width = 0.2f;
                        height = 0.2f;
                    }
                    if (player.func_184218_aH()) {}
                    width = MathHelper.func_76131_a(width, 0.15f, width);
                    height = MathHelper.func_76131_a(height, 0.25f, height);
                    if (height >= 1.6f) {
                        player.eyeHeight = eyeHeight;
                    }
                    else {
                        player.eyeHeight = eyeHeight * 0.9876542f;
                    }
                    player.field_70131_O = height;
                    player.field_70130_N = width;
                    final double d0 = width / 2.0;
                    final AxisAlignedBB aabb = player.func_174813_aQ();
                    player.func_174826_a(new AxisAlignedBB(player.field_70165_t - d0, aabb.field_72338_b, player.field_70161_v - d0, player.field_70165_t + d0, aabb.field_72338_b + player.field_70131_O, player.field_70161_v + d0));
                }
            }
            else if (cap.getTrans()) {
                player.field_70131_O = height;
                player.field_70130_N = width;
                final double d2 = width / 2.0;
                final AxisAlignedBB aabb2 = player.func_174813_aQ();
                player.func_174826_a(new AxisAlignedBB(player.field_70165_t - d2, aabb2.field_72338_b, player.field_70161_v - d2, player.field_70165_t + d2, aabb2.field_72338_b + height, player.field_70161_v + d2));
                player.eyeHeight = player.getDefaultEyeHeight();
                cap.setTrans(false);
            }
        }
    }
    
    @SubscribeEvent
    public void onLivingUpdate(final LivingEvent.LivingUpdateEvent event) {
        final EntityLivingBase entity = event.getEntityLiving();
        if (!(entity instanceof EntityPlayer) && entity.hasCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null)) {
            final ISizeCap cap = (ISizeCap)entity.getCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null);
            final boolean hasHeightModifier = entity.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_HEIGHT).func_111122_c().isEmpty();
            final boolean hasWidthModifier = entity.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_WIDTH).func_111122_c().isEmpty();
            final double heightAttribute = entity.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_HEIGHT).func_111126_e();
            final double widthAttribute = entity.func_110140_aT().func_111151_a(ArtemisLibAttributes.ENTITY_WIDTH).func_111126_e();
            float height = (float)(cap.getDefaultHeight() * heightAttribute);
            float width = (float)(cap.getDefaultWidth() * widthAttribute);
            if (!hasHeightModifier || !hasWidthModifier) {
                if (!cap.getTrans()) {
                    cap.setDefaultHeight(entity.field_70131_O);
                    cap.setDefaultWidth(entity.field_70130_N);
                    cap.setTrans(true);
                }
                if (cap.getTrans()) {
                    width = MathHelper.func_76131_a(width, 0.04f, width);
                    height = MathHelper.func_76131_a(height, 0.08f, height);
                    entity.field_70131_O = height;
                    entity.field_70130_N = width;
                    final double d0 = width / 2.0;
                    final AxisAlignedBB aabb = entity.func_174813_aQ();
                    entity.func_174826_a(new AxisAlignedBB(entity.field_70165_t - d0, aabb.field_72338_b, entity.field_70161_v - d0, entity.field_70165_t + d0, aabb.field_72338_b + entity.field_70131_O, entity.field_70161_v + d0));
                }
            }
            else if (cap.getTrans()) {
                entity.field_70131_O = height;
                entity.field_70130_N = width;
                final double d0 = width / 2.0;
                final AxisAlignedBB aabb = entity.func_174813_aQ();
                entity.func_174826_a(new AxisAlignedBB(entity.field_70165_t - d0, aabb.field_72338_b, entity.field_70161_v - d0, entity.field_70165_t + d0, aabb.field_72338_b + height, entity.field_70161_v + d0));
                cap.setTrans(false);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onEntityRenderPre(final RenderLivingEvent.Pre event) {
        final EntityLivingBase entity = event.getEntity();
        if (entity.hasCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null)) {
            final ISizeCap cap = (ISizeCap)entity.getCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null);
            if (cap.getTrans()) {
                final float scaleHeight = entity.field_70131_O / cap.getDefaultHeight();
                final float scaleWidth = entity.field_70130_N / cap.getDefaultWidth();
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(scaleWidth, scaleHeight, scaleWidth);
                GlStateManager.func_179137_b(event.getX() / scaleWidth - event.getX(), event.getY() / scaleHeight - event.getY(), event.getZ() / scaleWidth - event.getZ());
            }
        }
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (player.func_184187_bx() instanceof AbstractHorse) {}
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onLivingRenderPost(final RenderLivingEvent.Post event) {
        final EntityLivingBase entity = event.getEntity();
        if (entity.hasCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null)) {
            final ISizeCap cap = (ISizeCap)entity.getCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null);
            if (cap.getTrans()) {
                GlStateManager.func_179121_F();
            }
        }
    }
}
