// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelBiped;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import de.teamlapen.vampirism.client.render.LayerGlowingEyes;
import net.minecraft.client.model.ModelBase;
import de.teamlapen.vampirism.client.model.ModelBipedCloaked;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.entity.special.EntityDraculaHalloween;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderSpecialDraculaHalloween extends RenderLiving<EntityDraculaHalloween>
{
    private final ResourceLocation texture;
    
    public RenderSpecialDraculaHalloween(final RenderManager rendermanagerIn) {
        super(rendermanagerIn, (ModelBase)new ModelBipedCloaked(0.0f, 0.0f, 128, 64), 0.3f);
        this.texture = new ResourceLocation("vampirism", "textures/entity/dracula.png");
        this.func_177094_a((LayerRenderer)new LayerGlowingEyes((RenderLivingBase)this, new ResourceLocation("vampirism", "textures/entity/dracula_eyes.png")).setBrightness(160.0f));
    }
    
    public void doRender(final EntityDraculaHalloween entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityDraculaHalloween entity) {
        return this.texture;
    }
    
    protected void renderModel(final EntityDraculaHalloween entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor) {
        if (entitylivingbaseIn.isParticle()) {
            final ModelBiped model = (ModelBiped)this.func_177087_b();
            model.func_178719_a(false);
            model.field_78116_c.field_78806_j = true;
            super.func_77036_a((EntityLivingBase)entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
            model.func_178719_a(true);
        }
        else {
            super.func_77036_a((EntityLivingBase)entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
        }
    }
}
