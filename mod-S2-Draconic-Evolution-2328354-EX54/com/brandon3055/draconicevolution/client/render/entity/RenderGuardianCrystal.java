// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.client.model.ModelGuardianCrystal;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelBase;
import com.brandon3055.draconicevolution.entity.EntityGuardianCrystal;
import net.minecraft.client.renderer.entity.Render;

public class RenderGuardianCrystal extends Render<EntityGuardianCrystal>
{
    private ModelBase model;
    
    public RenderGuardianCrystal(final RenderManager renderManager) {
        super(renderManager);
        this.field_76989_e = 0.5f;
        this.model = new ModelGuardianCrystal(true);
    }
    
    public void doRender(final EntityGuardianCrystal crystal, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final float rotation = crystal.innerRotation + ((crystal.health > 0.0f) ? partialTicks : 0.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        ResourceHelperDE.bindTexture("textures/entity/guardian_crystal.png");
        float r2 = MathHelper.func_76126_a(rotation * 0.2f) / 2.0f + 0.5f;
        r2 += r2 * r2;
        this.model.func_78088_a((Entity)crystal, 0.0f, rotation * 3.0f, r2 * 0.2f, crystal.deathAnimation, crystal.health, 0.0625f);
        GL11.glPopMatrix();
        if (crystal.shieldTime > 0) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(-0.5, -1.5, -0.5);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            ResourceHelperDE.bindTexture(ResourceHelperDE.getResourceRAW("textures/entity/beacon_beam.png"));
            GlStateManager.func_187403_b(3553, 10242, 10497.0f);
            GlStateManager.func_187403_b(3553, 10243, 10497.0f);
            GlStateManager.func_179140_f();
            GlStateManager.func_179129_p();
            GlStateManager.func_179147_l();
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            GlStateManager.func_179132_a(false);
            final float f2 = crystal.field_70173_aa + partialTicks;
            final float f3 = -f2 * 0.2f - MathHelper.func_76141_d(-f2 * 0.1f);
            final double size = 0.38999998569488525;
            final double d30 = 0.2 - size;
            final double d31 = 0.2 - size;
            final double d32 = 0.8 + size;
            final double d33 = 0.2 - size;
            final double d34 = 0.2 - size;
            final double d35 = 0.8 + size;
            final double d36 = 0.8 + size;
            final double d37 = 0.8 + size;
            final double d38 = 256.0;
            final double d39 = 0.0;
            final double d40 = 1.0;
            final double d41 = -1.0f + f3;
            final double d42 = 256.0 + d41;
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            buffer.func_181662_b(x + d30, y + d38, z + d31).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d30, y, z + d31).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d32, y, z + d33).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d32, y + d38, z + d33).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d36, y + d38, z + d37).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d36, y, z + d37).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d34, y, z + d35).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d34, y + d38, z + d35).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d32, y + d38, z + d33).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d32, y, z + d33).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d36, y, z + d37).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d36, y + d38, z + d37).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d34, y + d38, z + d35).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d34, y, z + d35).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d30, y, z + d31).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 32).func_181675_d();
            buffer.func_181662_b(x + d30, y + d38, z + d31).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 32).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179145_e();
            GlStateManager.func_179098_w();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179121_F();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityGuardianCrystal entity) {
        return ResourceHelperDE.getResource("textures/entity/guardian_crystal.png");
    }
}
