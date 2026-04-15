// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.Tessellator;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;

public abstract class RenderSparkBase<T extends Entity> extends Render<T>
{
    public RenderSparkBase(final RenderManager manager) {
        super(manager);
    }
    
    public void func_76986_a(@Nonnull final T tEntity, final double par2, final double par4, final double par6, final float par8, final float par9) {
        final TextureAtlasSprite iicon = this.getBaseIcon(tEntity);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)par2, (float)par4, (float)par6);
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179092_a(516, 0.05f);
        double time = ClientTickHandler.ticksInGame + par9;
        time += new Random(tEntity.func_145782_y()).nextInt();
        final float a = 0.1f + (tEntity.func_82150_aj() ? 0 : 1) * 0.8f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, (0.7f + 0.3f * (float)(Math.sin(time / 5.0) + 0.5) * 2.0f) * a);
        final float scale = 0.75f + 0.1f * (float)Math.sin(time / 10.0);
        GlStateManager.func_179152_a(scale, scale, scale);
        this.func_180548_c((Entity)tEntity);
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        final float r = 180.0f - this.field_76990_c.field_78735_i;
        GlStateManager.func_179114_b(r, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        this.renderIcon(tessellator, iicon);
        final TextureAtlasSprite spinningIcon = this.getSpinningIcon(tEntity);
        if (spinningIcon != null) {
            GlStateManager.func_179109_b(-0.02f + (float)Math.sin(time / 20.0) * 0.2f, 0.24f + (float)Math.cos(time / 20.0) * 0.2f, 0.005f);
            GlStateManager.func_179152_a(0.2f, 0.2f, 0.2f);
            this.colorSpinningIcon(tEntity, a);
            this.renderIcon(tessellator, spinningIcon);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.renderCallback(tEntity, par9);
        GlStateManager.func_179084_k();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    protected TextureAtlasSprite getBaseIcon(final T entity) {
        return MiscellaneousIcons.INSTANCE.sparkWorldIcon;
    }
    
    protected void colorSpinningIcon(final T entity, final float a) {
    }
    
    protected TextureAtlasSprite getSpinningIcon(final T entity) {
        return null;
    }
    
    protected void renderCallback(final T entity, final float pticks) {
    }
    
    @Nonnull
    protected ResourceLocation func_110775_a(@Nonnull final Entity entity) {
        return TextureMap.field_110575_b;
    }
    
    private void renderIcon(final Tessellator tess, final TextureAtlasSprite icon) {
        final float f = icon.func_94209_e();
        final float f2 = icon.func_94212_f();
        final float f3 = icon.func_94206_g();
        final float f4 = icon.func_94210_h();
        final float f5 = 1.0f;
        final float f6 = 0.5f;
        final float f7 = 0.25f;
        tess.func_178180_c().func_181668_a(7, ClientProxy.POSITION_TEX_LMAP_NORMAL);
        tess.func_178180_c().func_181662_b((double)(0.0f - f6), (double)(0.0f - f7), 0.0).func_187315_a((double)f, (double)f4).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_178180_c().func_181662_b((double)(f5 - f6), (double)(0.0f - f7), 0.0).func_187315_a((double)f2, (double)f4).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_178180_c().func_181662_b((double)(f5 - f6), (double)(f5 - f7), 0.0).func_187315_a((double)f2, (double)f3).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_178180_c().func_181662_b((double)(0.0f - f6), (double)(f5 - f7), 0.0).func_187315_a((double)f, (double)f3).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_78381_a();
    }
}
