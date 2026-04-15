// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.render;

import net.minecraft.client.renderer.entity.Render;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderManager;
import forestry.lepidopterology.entities.EntityButterfly;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderButterflyEntity extends RenderLiving<EntityButterfly>
{
    private final ModelButterfly butterflyModel;
    
    public RenderButterflyEntity(final RenderManager manager) {
        super(manager, (ModelBase)new ModelButterfly(), 0.25f);
        this.butterflyModel = (ModelButterfly)this.field_77045_g;
    }
    
    private void renderButterfly(final EntityButterfly entity, final double x, final double y, final double z, final float light, final float partialTickTime) {
        if (!entity.isRenderable()) {
            return;
        }
        this.butterflyModel.setScale(entity.getSize());
        super.func_76986_a((EntityLiving)entity, x, y, z, light, partialTickTime);
    }
    
    public void doRender(final EntityButterfly entity, final double x, final double y, final double z, final float entityYaw, final float partialTickTime) {
        this.renderButterfly(entity, x, y, z, entityYaw, partialTickTime);
    }
    
    protected ResourceLocation getEntityTexture(final EntityButterfly entity) {
        return entity.getTexture();
    }
    
    protected float handleRotationFloat(final EntityButterfly entity, final float partialTickTime) {
        return entity.getWingFlap(partialTickTime);
    }
    
    public static class Factory implements IRenderFactory<EntityButterfly>
    {
        public Render<? super EntityButterfly> createRenderFor(final RenderManager manager) {
            return (Render<? super EntityButterfly>)new RenderButterflyEntity(manager);
        }
    }
}
