// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.entity;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityAsIcon extends Render<Entity>
{
    private TextureAtlasSprite icon;
    private String iconName;
    
    public RenderEntityAsIcon(final RenderManager renderManager) {
        super(renderManager);
        this.iconName = "";
    }
    
    public RenderEntityAsIcon(final RenderManager renderManager, final TextureAtlasSprite icon) {
        this(renderManager);
        this.icon = icon;
    }
    
    public RenderEntityAsIcon setIcon(final String iconName) {
        this.iconName = iconName;
        return this;
    }
    
    public void func_76986_a(final Entity entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        if (this.icon == null) {
            this.icon = RenderHelper.getTexture(this.iconName);
        }
        if (this.icon != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            GlStateManager.func_179091_B();
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            this.func_180548_c(entity);
            this.renderIcon(this.icon);
            GlStateManager.func_179101_C();
            GlStateManager.func_179121_F();
        }
    }
    
    protected ResourceLocation func_110775_a(final Entity entity) {
        return TextureMap.field_110575_b;
    }
    
    private void renderIcon(final TextureAtlasSprite textureAtlasSprite) {
        final float minU = textureAtlasSprite.func_94209_e();
        final float maxU = textureAtlasSprite.func_94212_f();
        final float minV = textureAtlasSprite.func_94206_g();
        final float maxV = textureAtlasSprite.func_94210_h();
        final float f4 = 1.0f;
        final float f5 = 0.5f;
        final float f6 = 0.25f;
        GL11.glRotatef(180.0f - this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        buffer.func_181662_b((double)(0.0f - f5), (double)(0.0f - f6), 0.0).func_187315_a((double)minU, (double)maxV).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b((double)(f4 - f5), (double)(0.0f - f6), 0.0).func_187315_a((double)maxU, (double)maxV).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b((double)(f4 - f5), (double)(f4 - f6), 0.0).func_187315_a((double)maxU, (double)minV).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        buffer.func_181662_b((double)(0.0f - f5), (double)(f4 - f6), 0.0).func_187315_a((double)minU, (double)minV).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
}
