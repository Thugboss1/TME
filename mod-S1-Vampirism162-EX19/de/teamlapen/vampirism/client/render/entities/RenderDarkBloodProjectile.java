// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.EntityDarkBloodProjectile;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderDarkBloodProjectile extends Render<EntityDarkBloodProjectile>
{
    public RenderDarkBloodProjectile(final RenderManager renderManagerIn) {
        super(renderManagerIn);
    }
    
    protected ResourceLocation getEntityTexture(final EntityDarkBloodProjectile entity) {
        return null;
    }
}
