// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import net.minecraft.client.model.ModelBiped;
import de.teamlapen.vampirism.client.model.ModelBipedShrinkable;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.minions.vampire.EntityVampireMinionBase;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderVampireMinion extends RenderBiped<EntityVampireMinionBase>
{
    private static final ResourceLocation texture;
    
    public RenderVampireMinion(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBiped)new ModelBipedShrinkable(0.0f, 0.0f, 64, 64), 0.35f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityVampireMinionBase entity) {
        final IMinionLord lord = entity.getLord();
        return RenderVampireMinion.texture;
    }
    
    protected ResourceLocation getVampireTexture(final int id) {
        return RenderBasicVampire.getVampireTexture(id);
    }
    
    protected void renderModel(final EntityVampireMinionBase entity, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        float size = 0.0f;
        if (entity.getOldVampireTexture() != -1) {
            size = 1.0f - Math.min(entity.field_70173_aa / 50.0f, 1.0f);
        }
        ((ModelBipedShrinkable)this.field_77045_g).setSize(size);
        if (entity.func_82150_aj() || entity.getOldVampireTexture() == -1) {
            super.func_77036_a((EntityLivingBase)entity, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        }
        else {
            this.func_180548_c((Entity)entity);
            this.field_77045_g.func_78088_a((Entity)entity, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, size);
            this.func_110776_a(this.getVampireTexture(entity.getOldVampireTexture()));
            this.field_77045_g.func_78088_a((Entity)entity, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
            GlStateManager.func_179084_k();
        }
    }
    
    static {
        texture = new ResourceLocation("vampirism", "textures/entity/advanced_vampire.png");
    }
}
