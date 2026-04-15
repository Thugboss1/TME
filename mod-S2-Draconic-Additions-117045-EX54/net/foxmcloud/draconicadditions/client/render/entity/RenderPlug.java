// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.render.entity;

import net.foxmcloud.draconicadditions.utils.DATextures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import net.foxmcloud.draconicadditions.items.tools.PortableWiredCharger;
import net.minecraft.util.EnumHandSide;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.foxmcloud.draconicadditions.entity.EntityPlug;
import net.minecraft.client.renderer.entity.Render;

public class RenderPlug extends Render<EntityPlug>
{
    public RenderPlug(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityPlug entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final EntityPlayer entityplayer = entity.getPlayer();
        if (entityplayer != null) {
            this.func_180548_c((Entity)entity);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder bufferbuilder = tessellator.func_178180_c();
            int k = (entityplayer.func_184591_cq() == EnumHandSide.RIGHT) ? 1 : -1;
            final ItemStack itemstack = entityplayer.func_184614_ca();
            if (!(itemstack.func_77973_b() instanceof PortableWiredCharger)) {
                k = -k;
            }
            final float f1 = entityplayer.func_70678_g(partialTicks);
            final float f2 = MathHelper.func_76126_a(MathHelper.func_76129_c(f1) * 3.1415927f);
            final float f3 = (entityplayer.field_70760_ar + (entityplayer.field_70761_aq - entityplayer.field_70760_ar) * partialTicks) * 0.017453292f;
            final double d0 = MathHelper.func_76126_a(f3);
            final double d2 = MathHelper.func_76134_b(f3);
            final double d3 = k * 0.35;
            double d4;
            double d5;
            double d6;
            double d7;
            if ((this.field_76990_c.field_78733_k == null || this.field_76990_c.field_78733_k.field_74320_O <= 0) && entityplayer == Minecraft.func_71410_x().field_71439_g) {
                float f4 = this.field_76990_c.field_78733_k.field_74334_X;
                f4 /= 100.0f;
                Vec3d vec3d = new Vec3d(k * -0.36 * f4 + ((k < 0) ? -0.07 : 0.0), -0.045 * f4, 0.4);
                vec3d = vec3d.func_178789_a(-(entityplayer.field_70127_C + (entityplayer.field_70125_A - entityplayer.field_70127_C) * partialTicks) * 0.017453292f);
                vec3d = vec3d.func_178785_b(-(entityplayer.field_70126_B + (entityplayer.field_70177_z - entityplayer.field_70126_B) * partialTicks) * 0.017453292f);
                vec3d = vec3d.func_178785_b(f2 * 0.5f);
                vec3d = vec3d.func_178789_a(-f2 * 0.7f);
                d4 = entityplayer.field_70169_q + (entityplayer.field_70165_t - entityplayer.field_70169_q) * partialTicks + vec3d.field_72450_a;
                d5 = -0.3 + entityplayer.field_70167_r + (entityplayer.field_70163_u - entityplayer.field_70167_r) * partialTicks + vec3d.field_72448_b;
                d6 = entityplayer.field_70166_s + (entityplayer.field_70161_v - entityplayer.field_70166_s) * partialTicks + vec3d.field_72449_c;
                d7 = entityplayer.func_70047_e();
            }
            else {
                d4 = entityplayer.field_70169_q + (entityplayer.field_70165_t - entityplayer.field_70169_q) * partialTicks - d2 * d3 - d0 * 0.8;
                d5 = entityplayer.field_70167_r + entityplayer.func_70047_e() + (entityplayer.field_70163_u - entityplayer.field_70167_r) * partialTicks - 0.45;
                d6 = entityplayer.field_70166_s + (entityplayer.field_70161_v - entityplayer.field_70166_s) * partialTicks - d0 * d3 + d2 * 0.8;
                d7 = (entityplayer.func_70093_af() ? -0.1875 : 0.0);
            }
            final double d8 = entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q);
            final double d9 = entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) + 0.2;
            final double d10 = entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s);
            final double d11 = (float)(d4 - d8);
            final double d12 = (float)(d5 - d9) + d7;
            final double d13 = (float)(d6 - d10);
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
            final int l = 16;
            for (int i1 = 0; i1 <= 16; ++i1) {
                final float f5 = i1 / 16.0f;
                bufferbuilder.func_181662_b(x + d11 * f5, y + d12 * (f5 * f5 + f5) * 0.5 + 0.5, z + d13 * f5).func_181669_b(0, 0, 0, 255).func_181675_d();
            }
            tessellator.func_78381_a();
            GlStateManager.func_179145_e();
            GlStateManager.func_179098_w();
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            GlStateManager.func_179114_b(entity.func_189653_aC().field_189983_j, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(-entity.func_189653_aC().field_189982_i, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(-0.5, (entity.func_189653_aC().field_189982_i == 0.0f) ? 0.0 : -0.5, (double)(entity.func_189653_aC().field_189982_i / 180.0f));
            GlStateManager.func_179139_a(0.125, 0.125, 0.125);
            GlStateManager.func_179137_b(3.5, 3.5, 0.1);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            bufferbuilder.func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
            bufferbuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
            bufferbuilder.func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            bufferbuilder.func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityPlug entity) {
        return DATextures.ENTITY_PLUG;
    }
}
