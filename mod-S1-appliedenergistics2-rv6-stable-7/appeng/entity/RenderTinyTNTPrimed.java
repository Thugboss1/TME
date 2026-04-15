// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderTinyTNTPrimed extends Render<EntityTinyTNTPrimed>
{
    public RenderTinyTNTPrimed(final RenderManager p_i46134_1_) {
        super(p_i46134_1_);
        this.field_76989_e = 0.5f;
    }
    
    public void doRender(final EntityTinyTNTPrimed tnt, final double x, final double y, final double z, final float unused, final float life) {
        final BlockRendererDispatcher blockrendererdispatcher = Minecraft.func_71410_x().func_175602_ab();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y + 0.25f, (float)z);
        if (tnt.func_184536_l() - life + 1.0f < 10.0f) {
            float f2 = 1.0f - (tnt.func_184536_l() - life + 1.0f) / 10.0f;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            f2 *= f2;
            f2 *= f2;
            final float f3 = 1.0f + f2 * 0.3f;
            GlStateManager.func_179152_a(f3, f3, f3);
        }
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        float f2 = (1.0f - (tnt.func_184536_l() - life + 1.0f) / 100.0f) * 0.8f;
        this.func_180548_c((Entity)tnt);
        GlStateManager.func_179109_b(-0.5f, -0.5f, 0.5f);
        blockrendererdispatcher.func_175016_a(Blocks.field_150335_W.func_176223_P(), tnt.func_70013_c());
        GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
        if (tnt.func_184536_l() / 5 % 2 == 0) {
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 772);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f2);
            GlStateManager.func_179136_a(-3.0f, -3.0f);
            GlStateManager.func_179088_q();
            blockrendererdispatcher.func_175016_a(Blocks.field_150335_W.func_176223_P(), 1.0f);
            GlStateManager.func_179136_a(0.0f, 0.0f);
            GlStateManager.func_179113_r();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179098_w();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)tnt, x, y, z, unused, life);
    }
    
    protected ResourceLocation getEntityTexture(final EntityTinyTNTPrimed entity) {
        return TextureMap.field_110575_b;
    }
}
