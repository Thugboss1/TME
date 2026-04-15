// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.model.ModelBiped;
import de.teamlapen.vampirism.client.model.ModelBasicHunter;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainerDummy;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderHunterTrainerDummy extends RenderBiped<EntityHunterTrainerDummy>
{
    private final ResourceLocation texture;
    private final ResourceLocation textureExtra;
    
    public RenderHunterTrainerDummy(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBiped)new ModelBasicHunter(), 0.5f);
        this.texture = new ResourceLocation("vampirism", "textures/entity/vampire_hunter_base1.png");
        this.textureExtra = new ResourceLocation("vampirism", "textures/entity/vampire_hunter_extra.png");
    }
    
    public void doRender(final EntityHunterTrainerDummy entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityHunterTrainerDummy entity) {
        return this.texture;
    }
    
    protected void renderLivingLabel(final EntityHunterTrainerDummy entityIn, final String str, final double x, final double y, final double z, final int maxDistance) {
        super.func_147906_a((Entity)entityIn, str, x, y, z, maxDistance / 4);
    }
    
    protected void renderModel(final EntityHunterTrainerDummy entitylivingbaseIn, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float partTicks) {
        super.func_77036_a((EntityLivingBase)entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, partTicks);
        this.func_110776_a(this.textureExtra);
    }
}
