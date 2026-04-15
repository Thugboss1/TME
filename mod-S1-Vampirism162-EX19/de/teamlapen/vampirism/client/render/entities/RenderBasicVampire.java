// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.vampire.EntityBasicVampire;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderBasicVampire extends RenderBiped<EntityBasicVampire>
{
    private static final ResourceLocation[] textures;
    
    public static ResourceLocation getVampireTexture(final int entityId) {
        return RenderBasicVampire.textures[entityId % RenderBasicVampire.textures.length];
    }
    
    public RenderBasicVampire(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBiped)new ModelPlayer(0.0f, false), 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBasicVampire entity) {
        return getVampireTexture(entity.func_145782_y());
    }
    
    static {
        textures = new ResourceLocation[] { new ResourceLocation("vampirism", "textures/entity/vampire1.png"), new ResourceLocation("vampirism", "textures/entity/vampire2.png"), new ResourceLocation("vampirism", "textures/entity/vampire3.png"), new ResourceLocation("vampirism", "textures/entity/vampire4.png"), new ResourceLocation("vampirism", "textures/entity/vampire5.png"), new ResourceLocation("vampirism", "textures/entity/vampire6.png"), new ResourceLocation("vampirism", "textures/entity/vampire7.png"), new ResourceLocation("vampirism", "textures/entity/vampire8.png"), new ResourceLocation("vampirism", "textures/entity/vampire9.png"), new ResourceLocation("vampirism", "textures/entity/vampire10.png"), new ResourceLocation("vampirism", "textures/entity/vampire11.png"), new ResourceLocation("vampirism", "textures/entity/vampire12.png"), new ResourceLocation("vampirism", "textures/entity/vampire13.png"), new ResourceLocation("vampirism", "textures/entity/vampire14.png"), new ResourceLocation("vampirism", "textures/entity/vampire15.png"), new ResourceLocation("vampirism", "textures/entity/vampire16.png"), new ResourceLocation("vampirism", "textures/entity/vampire17.png") };
    }
}
