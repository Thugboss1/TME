// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.model.ModelBiped;
import de.teamlapen.vampirism.client.model.ModelBasicHunter;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.hunter.EntityBasicHunter;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderBasicHunter extends RenderBiped<EntityBasicHunter>
{
    private final ResourceLocation texture;
    private final ResourceLocation[] textures;
    private final ResourceLocation textureExtra;
    
    public RenderBasicHunter(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBiped)new ModelBasicHunter(), 0.5f);
        this.texture = new ResourceLocation("vampirism", "textures/entity/vampire_hunter_base1.png");
        this.textures = new ResourceLocation[] { new ResourceLocation("vampirism", "textures/entity/vampire_hunter_base2.png"), new ResourceLocation("vampirism", "textures/entity/vampire_hunter_base3.png"), new ResourceLocation("vampirism", "textures/entity/vampire_hunter_base4.png"), new ResourceLocation("vampirism", "textures/entity/vampire_hunter_base5.png") };
        this.textureExtra = new ResourceLocation("vampirism", "textures/entity/vampire_hunter_extra.png");
    }
    
    public void doRender(final EntityBasicHunter entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBasicHunter entity) {
        final int level = entity.getLevel();
        if (level > 0) {
            return this.texture;
        }
        return this.textures[entity.func_145782_y() % this.textures.length];
    }
    
    protected void renderModel(final EntityBasicHunter entitylivingbaseIn, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float partTicks) {
        final int level = entitylivingbaseIn.getLevel();
        final int type = entitylivingbaseIn.func_145782_y() % this.textures.length;
        if (level == 0) {
            ((ModelBasicHunter)this.field_77045_g).setSkipCloakOnce();
        }
        super.func_77036_a((EntityLivingBase)entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, partTicks);
        this.func_110776_a(this.textureExtra);
        ((ModelBasicHunter)this.field_77045_g).renderHat(partTicks, (level == 0) ? type : -1);
        ((ModelBasicHunter)this.field_77045_g).renderWeapons(partTicks, level < 2 || entitylivingbaseIn.isCrossbowInMainhand());
    }
}
