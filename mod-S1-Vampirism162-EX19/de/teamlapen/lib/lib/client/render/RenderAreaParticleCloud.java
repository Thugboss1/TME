// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.entity.BasicEntityAreaParticleCloud;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderAreaParticleCloud extends Render<BasicEntityAreaParticleCloud>
{
    public RenderAreaParticleCloud(final RenderManager renderManager) {
        super(renderManager);
    }
    
    protected ResourceLocation getEntityTexture(@Nonnull final BasicEntityAreaParticleCloud entity) {
        return null;
    }
}
