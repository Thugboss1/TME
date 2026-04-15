// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderManager;
import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import net.minecraft.client.renderer.entity.Render;

public class RenderDimensionalFracture extends Render<EntityDimensionalFracture>
{
    public RenderDimensionalFracture(final RenderManager manager) {
        super(manager);
        this.field_76989_e = 0.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityDimensionalFracture entity) {
        return TATextures.EMPTINESS_SKY;
    }
    
    public void doRender(final EntityDimensionalFracture entity, final double x, final double y, final double z, final float yaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179114_b(yaw, 0.0f, 1.0f, 0.0f);
        ThaumicAugmentation.proxy.getRenderHelper().renderDimensionalFracture(entity.isOpen(), entity.func_130014_f_().func_82737_E(), entity.getTimeOpened(), entity.getOpeningDuration(), partialTicks, 6, false, 1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
}
