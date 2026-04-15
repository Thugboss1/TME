// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import de.teamlapen.vampirism.client.model.ModelGhost;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.EntityGhost;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderGhost extends RenderLiving<EntityGhost>
{
    private static final ResourceLocation ghostTexture;
    
    public RenderGhost(final RenderManager renderManager) {
        super(renderManager, (ModelBase)new ModelGhost(), 0.3f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityGhost entity) {
        return RenderGhost.ghostTexture;
    }
    
    static {
        ghostTexture = new ResourceLocation("vampirism:textures/entity/ghost.png");
    }
}
