// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.render.ShaderHelper;
import net.minecraft.client.entity.AbstractClientPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import java.util.ArrayList;
import net.minecraft.client.renderer.entity.RenderManager;

public class RenderPlayerRiding extends RenderPlayerAlt
{
    static EntityTransport transport;
    
    public RenderPlayerRiding(final RenderManager renderManager) {
        super(renderManager);
        final List<LayerRenderer<?>> layersToRemove = new ArrayList<LayerRenderer<?>>();
        for (final LayerRenderer<?> layer : this.field_177097_h) {
            if (!(layer instanceof LayerBipedArmor) && !(layer instanceof LayerDeadmau5Head)) {
                if (layer instanceof LayerCustomHead) {
                    continue;
                }
                layersToRemove.add(layer);
            }
        }
        this.field_177097_h.removeAll(layersToRemove);
    }
    
    protected void func_77043_a(final AbstractClientPlayer entityLiving, final float p_77043_2_, final float p_77043_3_, final float partialTicks) {
        if (RenderPlayerRiding.transport == null) {
            return;
        }
        entityLiving.field_70758_at = 0.0f;
        entityLiving.field_70759_as = 0.0f;
        entityLiving.field_70127_C = -90.0f;
        entityLiving.field_70125_A = -90.0f;
        final int d = RenderPlayerRiding.transport.direction;
        final int od = RenderPlayerRiding.transport.oldDirection;
        final float stepTime = (RenderPlayerRiding.transport.progress + ((RenderPlayerRiding.transport.pause > 0) ? 0 : RenderPlayerRiding.transport.step) * ShaderHelper.midGameTick) / 100.0f;
        float yaw = 0.0f;
        float pitch = 0.0f;
        switch (d) {
            case 0: {
                pitch = 180.0f;
                break;
            }
            case 1: {
                pitch = 0.0f;
                break;
            }
            case 2: {
                yaw = 0.0f;
                pitch = 270.0f;
                break;
            }
            case 3: {
                yaw = 180.0f;
                pitch = 270.0f;
                break;
            }
            case 4: {
                yaw = 90.0f;
                pitch = 270.0f;
                break;
            }
            case 5: {
                yaw = 270.0f;
                pitch = 270.0f;
                break;
            }
            default: {
                return;
            }
        }
        final double scale = 0.85;
        GlStateManager.func_179139_a(scale, scale, scale);
        if (d != od && d != (od ^ 0x1)) {
            float prevYaw = 0.0f;
            float prevPitch = 0.0f;
            switch (od) {
                case 0: {
                    prevPitch = 180.0f;
                    break;
                }
                case 1: {
                    prevPitch = 0.0f;
                    break;
                }
                case 2: {
                    prevYaw = 0.0f;
                    prevPitch = 270.0f;
                    break;
                }
                case 3: {
                    prevYaw = 180.0f;
                    prevPitch = 270.0f;
                    break;
                }
                case 4: {
                    prevYaw = 90.0f;
                    prevPitch = 270.0f;
                    break;
                }
                case 5: {
                    prevYaw = 270.0f;
                    prevPitch = 270.0f;
                    break;
                }
                default: {
                    return;
                }
            }
            if (d < 2) {
                yaw = prevYaw;
            }
            else if (od < 2) {
                prevYaw = yaw;
            }
            final float v = MathHelper.clamp((stepTime - 0.25f) / 0.75f, 0.0f, 1.0f);
            if (Math.abs(prevYaw - yaw) > Math.abs(prevYaw - yaw - 360.0f)) {
                yaw += 360.0f;
            }
            if (Math.abs(prevYaw - yaw) > Math.abs(prevYaw - yaw + 360.0f)) {
                yaw -= 360.0f;
            }
            yaw = yaw * v + prevYaw * (1.0f - v);
            pitch = pitch * v + prevPitch * (1.0f - v);
        }
        GlStateManager.func_179114_b(yaw, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(pitch, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        if (od != d) {
            GlStateManager.func_179109_b(0.0f, -0.3f, 0.0f);
        }
        else if (stepTime < 0.5f && RenderPlayerRiding.transport.pos != null) {
            final TileEntity tile = RenderPlayerRiding.transport.field_70170_p.func_175625_s(RenderPlayerRiding.transport.pos.func_177972_a(EnumFacing.field_82609_l[d].func_176734_d()));
            if (tile instanceof IDuctHolder) {
                final DuctUnitTransportBase base = ((IDuctHolder)tile).getDuct(DuctToken.TRANSPORT);
                if (base != null && base.getRenderConnectionType(d ^ 0x1).renderDuct()) {
                    GlStateManager.func_179109_b(0.0f, -0.3f * (1.0f - stepTime * 2.0f), 0.0f);
                }
            }
            else {
                GlStateManager.func_179109_b(0.0f, -0.3f * (1.0f - stepTime * 2.0f), 0.0f);
            }
        }
    }
    
    protected boolean canRenderName(final AbstractClientPlayer entity) {
        return RenderPlayerRiding.transport != null && (RenderPlayerRiding.transport.func_184188_bt().isEmpty() || RenderPlayerRiding.transport.func_184188_bt().get(0) != Minecraft.func_71410_x().field_71439_g);
    }
}
