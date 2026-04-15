// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderCrossed extends Render<EntityMiningLaser>
{
    private final ResourceLocation texture;
    
    public RenderCrossed(final RenderManager manager, final ResourceLocation texture) {
        super(manager);
        this.texture = texture;
    }
    
    public void doRender(final EntityMiningLaser entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        if (entity.field_70126_B == 0.0f && entity.field_70127_C == 0.0f) {
            return;
        }
        this.func_110776_a(this.getEntityTexture(entity));
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 0.0f, 0.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        final float uSideS = 0.0f;
        final float uSideE = 0.5f;
        final float vSideS = 0.0f;
        final float vSideE = 0.15625f;
        final float uBackS = 0.0f;
        final float uBackE = 0.15625f;
        final float vBackS = 0.15625f;
        final float vBackE = 0.3125f;
        final float scale = 0.05625f;
        GlStateManager.func_179091_B();
        GlStateManager.func_179114_b(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(scale, scale, scale);
        GlStateManager.func_179109_b(-4.0f, 0.0f, 0.0f);
        GL11.glNormal3f(scale, 0.0f, 0.0f);
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(-7.0, -2.0, -2.0).func_187315_a((double)uBackS, (double)vBackS).func_181675_d();
        worldrenderer.func_181662_b(-7.0, -2.0, 2.0).func_187315_a((double)uBackE, (double)vBackS).func_181675_d();
        worldrenderer.func_181662_b(-7.0, 2.0, 2.0).func_187315_a((double)uBackE, (double)vBackE).func_181675_d();
        worldrenderer.func_181662_b(-7.0, 2.0, -2.0).func_187315_a((double)uBackS, (double)vBackE).func_181675_d();
        tessellator.func_78381_a();
        GL11.glNormal3f(-scale, 0.0f, 0.0f);
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(-7.0, 2.0, -2.0).func_187315_a((double)uBackS, (double)vBackS).func_181675_d();
        worldrenderer.func_181662_b(-7.0, 2.0, 2.0).func_187315_a((double)uBackE, (double)vBackS).func_181675_d();
        worldrenderer.func_181662_b(-7.0, -2.0, 2.0).func_187315_a((double)uBackE, (double)vBackE).func_181675_d();
        worldrenderer.func_181662_b(-7.0, -2.0, -2.0).func_187315_a((double)uBackS, (double)vBackE).func_181675_d();
        tessellator.func_78381_a();
        for (int j = 0; j < 4; ++j) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GL11.glNormal3f(0.0f, 0.0f, scale);
            worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            worldrenderer.func_181662_b(-8.0, -2.0, 0.0).func_187315_a((double)uSideS, (double)vSideS).func_181675_d();
            worldrenderer.func_181662_b(8.0, -2.0, 0.0).func_187315_a((double)uSideE, (double)vSideS).func_181675_d();
            worldrenderer.func_181662_b(8.0, 2.0, 0.0).func_187315_a((double)uSideE, (double)vSideE).func_181675_d();
            worldrenderer.func_181662_b(-8.0, 2.0, 0.0).func_187315_a((double)uSideS, (double)vSideE).func_181675_d();
            tessellator.func_78381_a();
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntityMiningLaser entity) {
        return this.texture;
    }
}
