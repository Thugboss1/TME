// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.projectile.EntitySentientArrow;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderEntitySentientArrow extends Render<EntitySentientArrow>
{
    private static final ResourceLocation defaultTexture;
    private static final ResourceLocation corrosiveTexture;
    private static final ResourceLocation vengefulTexture;
    private static final ResourceLocation destructiveTexture;
    private static final ResourceLocation steadfastTexture;
    
    public RenderEntitySentientArrow(final RenderManager renderManagerIn) {
        super(renderManagerIn);
    }
    
    public void doRender(final EntitySentientArrow entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 0.0f, 0.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        final int i = 0;
        final float f = 0.0f;
        final float f2 = 0.5f;
        final float f3 = i * 10 / 32.0f;
        final float f4 = (5 + i * 10) / 32.0f;
        final float f5 = 0.0f;
        final float f6 = 0.15625f;
        final float f7 = (5 + i * 10) / 32.0f;
        final float f8 = (10 + i * 10) / 32.0f;
        final float f9 = 0.05625f;
        GlStateManager.func_179091_B();
        final float f10 = entity.field_70249_b - partialTicks;
        if (f10 > 0.0f) {
            final float f11 = -MathHelper.func_76126_a(f10 * 3.0f) * f10;
            GlStateManager.func_179114_b(f11, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179114_b(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(f9, f9, f9);
        GlStateManager.func_179109_b(-4.0f, 0.0f, 0.0f);
        GL11.glNormal3f(f9, 0.0f, 0.0f);
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(-7.0, -2.0, -2.0).func_187315_a((double)f5, (double)f7).func_181675_d();
        worldrenderer.func_181662_b(-7.0, -2.0, 2.0).func_187315_a((double)f6, (double)f7).func_181675_d();
        worldrenderer.func_181662_b(-7.0, 2.0, 2.0).func_187315_a((double)f6, (double)f8).func_181675_d();
        worldrenderer.func_181662_b(-7.0, 2.0, -2.0).func_187315_a((double)f5, (double)f8).func_181675_d();
        tessellator.func_78381_a();
        GL11.glNormal3f(-f9, 0.0f, 0.0f);
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(-7.0, 2.0, -2.0).func_187315_a((double)f5, (double)f7).func_181675_d();
        worldrenderer.func_181662_b(-7.0, 2.0, 2.0).func_187315_a((double)f6, (double)f7).func_181675_d();
        worldrenderer.func_181662_b(-7.0, -2.0, 2.0).func_187315_a((double)f6, (double)f8).func_181675_d();
        worldrenderer.func_181662_b(-7.0, -2.0, -2.0).func_187315_a((double)f5, (double)f8).func_181675_d();
        tessellator.func_78381_a();
        for (int j = 0; j < 4; ++j) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GL11.glNormal3f(0.0f, 0.0f, f9);
            worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            worldrenderer.func_181662_b(-8.0, -2.0, 0.0).func_187315_a((double)f, (double)f3).func_181675_d();
            worldrenderer.func_181662_b(8.0, -2.0, 0.0).func_187315_a((double)f2, (double)f3).func_181675_d();
            worldrenderer.func_181662_b(8.0, 2.0, 0.0).func_187315_a((double)f2, (double)f4).func_181675_d();
            worldrenderer.func_181662_b(-8.0, 2.0, 0.0).func_187315_a((double)f, (double)f4).func_181675_d();
            tessellator.func_78381_a();
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntitySentientArrow entity) {
        switch (entity.type) {
            case CORROSIVE: {
                return RenderEntitySentientArrow.corrosiveTexture;
            }
            case DESTRUCTIVE: {
                return RenderEntitySentientArrow.destructiveTexture;
            }
            case STEADFAST: {
                return RenderEntitySentientArrow.steadfastTexture;
            }
            case VENGEFUL: {
                return RenderEntitySentientArrow.vengefulTexture;
            }
            default: {
                return RenderEntitySentientArrow.defaultTexture;
            }
        }
    }
    
    static {
        defaultTexture = new ResourceLocation("bloodmagic:textures/entities/soulArrow.png");
        corrosiveTexture = new ResourceLocation("bloodmagic:textures/entities/soulArrow_corrosive.png");
        vengefulTexture = new ResourceLocation("bloodmagic:textures/entities/soulArrow_vengeful.png");
        destructiveTexture = new ResourceLocation("bloodmagic:textures/entities/soulArrow_destructive.png");
        steadfastTexture = new ResourceLocation("bloodmagic:textures/entities/soulArrow_steadfast.png");
    }
}
