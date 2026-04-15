// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.entities.EntityChemthrowerShot;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.Render;

public class EntityRenderChemthrowerShot extends Render
{
    public EntityRenderChemthrowerShot(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void func_76986_a(final Entity entity, final double x, final double y, final double z, final float f0, final float f1) {
        FluidStack f2 = ((EntityChemthrowerShot)entity).getFluid();
        if (f2 == null) {
            f2 = ((EntityChemthrowerShot)entity).getFluidSynced();
            if (f2 == null) {
                return;
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        RenderHelper.func_74518_a();
        final Tessellator tessellator = ClientUtils.tes();
        GlStateManager.func_179114_b(180.0f - this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        final TextureAtlasSprite sprite = ClientUtils.mc().func_147117_R().func_110572_b(f2.getFluid().getStill(f2).toString());
        if (sprite != null) {
            final int colour = f2.getFluid().getColor(f2);
            final float a = (colour >> 24 & 0xFF) / 255.0f;
            final float r = (colour >> 16 & 0xFF) / 255.0f;
            final float g = (colour >> 8 & 0xFF) / 255.0f;
            final float b = (colour & 0xFF) / 255.0f;
            ClientUtils.bindAtlas();
            final int lightAll = entity.func_70070_b();
            final int lightA = lightAll >> 16 & 0xFFFF;
            final int lightB = lightAll & 0xFFFF;
            GlStateManager.func_179152_a(0.25f, 0.25f, 0.25f);
            final BufferBuilder worldrenderer = ClientUtils.tes().func_178180_c();
            worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181711_k);
            worldrenderer.func_181662_b(-0.25, -0.25, 0.0).func_187315_a((double)sprite.func_94214_a(4.0), (double)sprite.func_94207_b(4.0)).func_187314_a(lightA, lightB).func_181666_a(r, g, b, a).func_181675_d();
            worldrenderer.func_181662_b(0.25, -0.25, 0.0).func_187315_a((double)sprite.func_94214_a(0.0), (double)sprite.func_94207_b(4.0)).func_187314_a(lightA, lightB).func_181666_a(r, g, b, a).func_181675_d();
            worldrenderer.func_181662_b(0.25, 0.25, 0.0).func_187315_a((double)sprite.func_94214_a(0.0), (double)sprite.func_94207_b(0.0)).func_187314_a(lightA, lightB).func_181666_a(r, g, b, a).func_181675_d();
            worldrenderer.func_181662_b(-0.25, 0.25, 0.0).func_187315_a((double)sprite.func_94214_a(4.0), (double)sprite.func_94207_b(0.0)).func_187314_a(lightA, lightB).func_181666_a(r, g, b, a).func_181675_d();
            tessellator.func_78381_a();
        }
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation func_110775_a(final Entity p_110775_1_) {
        return new ResourceLocation("immersiveengineering:textures/models/bullet.png");
    }
}
