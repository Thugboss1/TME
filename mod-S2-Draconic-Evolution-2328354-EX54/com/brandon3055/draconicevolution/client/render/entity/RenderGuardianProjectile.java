// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.draconicevolution.entity.EntityGuardianProjectile;
import net.minecraft.client.renderer.entity.Render;

public class RenderGuardianProjectile extends Render<EntityGuardianProjectile>
{
    public RenderGuardianProjectile(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityGuardianProjectile projectile, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        float height = projectile.field_70173_aa % 8 * 1.0f / 8.0f;
        switch (projectile.type) {
            case 1:
            case 3: {
                height = 0.0f;
                break;
            }
            case 2: {
                height = 0.0f;
                break;
            }
        }
        this.func_180548_c((Entity)projectile);
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179092_a(516, 0.0f);
        GlStateManager.func_179140_f();
        final float f2 = (projectile.type == 6) ? (projectile.power / 10.0f) : (projectile.power / 5.0f);
        GlStateManager.func_179152_a(f2 / 1.0f, f2 / 1.0f, f2 / 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final float f3 = 0.0f;
        final float f4 = 1.0f;
        float f5 = height;
        float f6 = height + 0.125f;
        final float f7 = 1.0f;
        final float f8 = 0.5f;
        final float f9 = 0.25f;
        GlStateManager.func_179114_b(180.0f - this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        if (projectile.type == 1 || projectile.type == 3) {
            GlStateManager.func_179137_b(0.0, 0.25, 0.0);
            GlStateManager.func_179114_b(projectile.field_70173_aa * 40 + partialTicks * 40.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179137_b(0.0, -0.25, 0.0);
        }
        else if (projectile.type == 2) {
            f5 = 0.0f;
            f6 = 1.0f;
        }
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)(0.0f - f8), (double)(0.0f - f9), 0.0).func_187315_a((double)f3, (double)f6).func_181675_d();
        buffer.func_181662_b((double)(f7 - f8), (double)(0.0f - f9), 0.0).func_187315_a((double)f4, (double)f6).func_181675_d();
        buffer.func_181662_b((double)(f7 - f8), (double)(1.0f - f9), 0.0).func_187315_a((double)f4, (double)f5).func_181675_d();
        buffer.func_181662_b((double)(0.0f - f8), (double)(1.0f - f9), 0.0).func_187315_a((double)f3, (double)f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179145_e();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntityGuardianProjectile entity) {
        switch (entity.type) {
            case 1:
            case 3: {
                return ResourceHelperDE.getResource("textures/entity/projectile_fire.png");
            }
            case 2: {
                return ResourceHelperDE.getResourceRAW("textures/items/ender_pearl.png");
            }
            case 4: {
                return ResourceHelperDE.getResource("textures/entity/projectile_energy.png");
            }
            case 5:
            case 6: {
                return ResourceHelperDE.getResource("textures/entity/projectile_chaos.png");
            }
            case 7: {
                return ResourceHelperDE.getResource("textures/entity/projectile_ignition.png");
            }
            default: {
                return ResourceHelperDE.getResource("textures/entity/projectile_fire.png");
            }
        }
    }
}
