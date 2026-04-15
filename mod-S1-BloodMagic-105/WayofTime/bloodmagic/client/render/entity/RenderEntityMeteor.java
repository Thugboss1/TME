// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.client.render.model.ModelMeteor;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.entity.projectile.EntityMeteor;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityMeteor extends Render<EntityMeteor>
{
    private static final ResourceLocation TEXTURE;
    private static final float SCALE = 1.0f;
    public ModelBase model;
    
    public RenderEntityMeteor(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.model = new ModelMeteor();
    }
    
    public void doRender(final EntityMeteor entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
        this.func_110776_a(RenderEntityMeteor.TEXTURE);
        this.model.func_78088_a((Entity)entity, 0.0f, (float)x, (float)y, (float)z, entityYaw, partialTicks);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMeteor entity) {
        return RenderEntityMeteor.TEXTURE;
    }
    
    static {
        TEXTURE = new ResourceLocation("bloodmagic", "textures/models/Meteor.png");
    }
}
