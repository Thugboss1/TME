// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.common.entity.EntityManaStorm;
import net.minecraft.client.renderer.entity.Render;

public class RenderManaStorm extends Render<EntityManaStorm>
{
    public RenderManaStorm(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntityManaStorm storm, final double x, final double y, final double z, final float something, final float pticks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        final float maxScale = 1.95f;
        final float scale = 0.05f + (storm.burstsFired / 250.0f - ((storm.deathTime == 0) ? 0.0f : (storm.deathTime + pticks)) / 200.0f) * maxScale;
        RenderHelper.renderStar(65280, scale, scale, scale, storm.func_110124_au().getMostSignificantBits());
        GlStateManager.func_179084_k();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntityManaStorm entity) {
        return TextureMap.field_110575_b;
    }
}
