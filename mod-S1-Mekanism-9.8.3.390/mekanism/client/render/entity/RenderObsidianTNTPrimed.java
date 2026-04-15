// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.entity;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.MekanismBlocks;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.entity.EntityObsidianTNT;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderObsidianTNTPrimed extends Render<EntityObsidianTNT>
{
    public RenderObsidianTNTPrimed(final RenderManager renderManager) {
        super(renderManager);
        this.field_76989_e = 0.5f;
    }
    
    public void doRender(@Nonnull final EntityObsidianTNT entityobsidiantnt, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final BlockRendererDispatcher renderer = Minecraft.func_71410_x().func_175602_ab();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y + 0.5f, (float)z);
        if (entityobsidiantnt.fuse - partialTicks + 1.0f < 10.0f) {
            float f = 1.0f - (entityobsidiantnt.fuse - partialTicks + 1.0f) / 10.0f;
            f = MathHelper.func_76131_a(f, 0.0f, 1.0f);
            f *= f;
            f *= f;
            final float scale = 1.0f + f * 0.3f;
            GlStateManager.func_179152_a(scale, scale, scale);
        }
        final float f2 = (1.0f - (entityobsidiantnt.fuse - partialTicks + 1.0f) / 100.0f) * 0.8f;
        this.func_180548_c((Entity)entityobsidiantnt);
        GlStateManager.func_179109_b(-0.5f, -0.5f, 0.5f);
        renderer.func_175016_a(MekanismBlocks.ObsidianTNT.func_176223_P(), entityobsidiantnt.func_70013_c());
        GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
        if (entityobsidiantnt.fuse / 5 % 2 == 0) {
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.DST_ALPHA);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f2);
            GlStateManager.func_179136_a(-3.0f, -3.0f);
            GlStateManager.func_179088_q();
            renderer.func_175016_a(MekanismBlocks.ObsidianTNT.func_176223_P(), 1.0f);
            GlStateManager.func_179136_a(0.0f, 0.0f);
            GlStateManager.func_179113_r();
            MekanismRenderer.resetColor();
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179098_w();
        }
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(@Nonnull final EntityObsidianTNT entity) {
        return TextureMap.field_110575_b;
    }
}
