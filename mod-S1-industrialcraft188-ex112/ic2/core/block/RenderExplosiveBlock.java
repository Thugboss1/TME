// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.entity.Entity;
import ic2.core.util.Util;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderExplosiveBlock extends Render<EntityIC2Explosive>
{
    public RenderExplosiveBlock(final RenderManager manager) {
        super(manager);
        this.field_76989_e = 0.5f;
    }
    
    public void doRender(final EntityIC2Explosive entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y + 0.5f, (float)z);
        if (entity.fuse - partialTicks + 1.0f < 10.0f) {
            float scale = 1.0f - (entity.fuse - partialTicks + 1.0f) / 10.0f;
            scale = Util.limit(scale, 0.0f, 1.0f);
            scale = Util.square(Util.square(scale));
            scale = 1.0f + scale * 0.3f;
            GlStateManager.func_179152_a(scale, scale, scale);
        }
        final float alpha = (1.0f - (entity.fuse - partialTicks + 1.0f) / 100.0f) * 0.8f;
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, 0.5f);
        blockRenderer.func_175016_a(entity.renderBlockState, entity.func_70013_c());
        GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
        if (entity.fuse / 5 % 2 == 0) {
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 772);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
            GlStateManager.func_179136_a(-3.0f, -3.0f);
            GlStateManager.func_179088_q();
            blockRenderer.func_175016_a(entity.renderBlockState, 1.0f);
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
    
    protected ResourceLocation getEntityTexture(final EntityIC2Explosive entity) {
        return TextureMap.field_110575_b;
    }
}
