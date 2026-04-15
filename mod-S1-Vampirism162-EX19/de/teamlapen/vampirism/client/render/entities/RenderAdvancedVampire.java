// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.client.render.LayerAdvancedVampireEye;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.client.render.LayerPlayerFaceOverlay;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.vampire.EntityAdvancedVampire;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderAdvancedVampire extends RenderBiped<EntityAdvancedVampire>
{
    private final ResourceLocation texture;
    
    public RenderAdvancedVampire(final RenderManager renderManagerIn) {
        super(renderManagerIn, new ModelBiped(0.0f, 0.0f, 64, 64), 0.5f);
        this.texture = new ResourceLocation("vampirism", "textures/entity/advanced_vampire.png");
        if (!Configs.disable_advancedMobPlayerFaces) {
            this.func_177094_a((LayerRenderer)new LayerPlayerFaceOverlay((net.minecraft.client.renderer.entity.RenderBiped<EntityCreature>)this));
            this.func_177094_a((LayerRenderer)new LayerAdvancedVampireEye(this));
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityAdvancedVampire entity) {
        return this.texture;
    }
    
    protected void renderLivingLabel(final EntityAdvancedVampire entityIn, final String str, final double x, final double y, final double z, final int maxDistance) {
        super.func_147906_a((Entity)entityIn, str, x, y, z, maxDistance / 4);
    }
}
