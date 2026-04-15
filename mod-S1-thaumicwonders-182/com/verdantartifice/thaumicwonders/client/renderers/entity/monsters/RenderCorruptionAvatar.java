// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.entity.monsters;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.entities.monsters.EntityCorruptionAvatar;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderCorruptionAvatar extends RenderBiped<EntityCorruptionAvatar>
{
    protected static final ResourceLocation SKIN;
    
    public RenderCorruptionAvatar(final RenderManager manager) {
        super(manager, new ModelBiped(), 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityCorruptionAvatar entity) {
        return RenderCorruptionAvatar.SKIN;
    }
    
    protected void preRenderCallback(final EntityCorruptionAvatar entitylivingbaseIn, final float partialTickTime) {
        super.func_77041_b((EntityLivingBase)entitylivingbaseIn, partialTickTime);
        GL11.glScalef(1.15f, 1.15f, 1.15f);
    }
    
    static {
        SKIN = new ResourceLocation("thaumicwonders", "textures/entities/monsters/corruption_avatar.png");
    }
}
