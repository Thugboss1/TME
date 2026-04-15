// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.model.ModelBiped;
import de.teamlapen.vampirism.client.model.ModelVampireBaron;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBaron;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderVampireBaron extends RenderBiped<EntityVampireBaron>
{
    private static final ResourceLocation texture;
    
    public RenderVampireBaron(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBiped)new ModelVampireBaron(), 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityVampireBaron p_110775_1_) {
        return RenderVampireBaron.texture;
    }
    
    static {
        texture = new ResourceLocation("vampirism:textures/entity/vampire_baron.png");
    }
}
