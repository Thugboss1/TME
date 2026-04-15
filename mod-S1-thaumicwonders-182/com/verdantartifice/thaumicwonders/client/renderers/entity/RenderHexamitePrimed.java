// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.entity;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.entities.EntityHexamitePrimed;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderHexamitePrimed extends Render<EntityHexamitePrimed>
{
    public RenderHexamitePrimed(final RenderManager renderManager) {
        super(renderManager);
        this.field_76989_e = 0.5f;
    }
    
    public void doRender(final EntityHexamitePrimed entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final BlockRendererDispatcher blockrendererdispatcher = Minecraft.func_71410_x().func_175602_ab();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y + 0.5f, (float)z);
        if (entity.func_184536_l() - partialTicks + 1.0f < 10.0f) {
            float f = 1.0f - (entity.func_184536_l() - partialTicks + 1.0f) / 10.0f;
            f = MathHelper.func_76131_a(f, 0.0f, 1.0f);
            f *= f;
            f *= f;
            final float f2 = 1.0f + f * 0.3f;
            GlStateManager.func_179152_a(f2, f2, f2);
        }
        final float f3 = (1.0f - (entity.func_184536_l() - partialTicks + 1.0f) / 100.0f) * 0.8f;
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, 0.5f);
        blockrendererdispatcher.func_175016_a(BlocksTW.HEXAMITE.func_176223_P(), entity.func_70013_c());
        GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
            blockrendererdispatcher.func_175016_a(BlocksTW.HEXAMITE.func_176223_P(), 1.0f);
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        else if (entity.func_184536_l() / 5 % 2 == 0) {
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.DST_ALPHA);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f3);
            GlStateManager.func_179136_a(-3.0f, -3.0f);
            GlStateManager.func_179088_q();
            blockrendererdispatcher.func_175016_a(BlocksTW.HEXAMITE.func_176223_P(), 1.0f);
            GlStateManager.func_179136_a(0.0f, 0.0f);
            GlStateManager.func_179113_r();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179098_w();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityHexamitePrimed entity) {
        return TextureMap.field_110575_b;
    }
}
