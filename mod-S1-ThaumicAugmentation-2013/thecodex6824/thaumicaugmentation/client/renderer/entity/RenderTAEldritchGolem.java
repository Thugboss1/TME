// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import thaumcraft.client.renderers.models.entity.ModelEldritchGolem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGolem;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderTAEldritchGolem extends RenderLiving<EntityTAEldritchGolem>
{
    protected static ResourceLocation TEXTURE;
    
    public RenderTAEldritchGolem(final RenderManager manager, final ModelEldritchGolem golemModel, final float shadowSize) {
        super(manager, (ModelBase)golemModel, shadowSize);
    }
    
    protected void preRenderCallback(final EntityTAEldritchGolem entitylivingbaseIn, final float partialTickTime) {
        GlStateManager.func_179152_a(1.7f, 1.7f, 1.7f);
    }
    
    public void doRender(final EntityTAEldritchGolem entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179092_a(516, 0.003921569f);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179084_k();
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityTAEldritchGolem entity) {
        return RenderTAEldritchGolem.TEXTURE;
    }
    
    static {
        RenderTAEldritchGolem.TEXTURE = new ResourceLocation("thaumcraft", "textures/entity/eldritch_golem.png");
    }
}
