// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.entity.EntityEssentiaShot;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityEssentiaShot extends Render<EntityEssentiaShot>
{
    public static final ResourceLocation ESSENTIA_DROP;
    
    public RenderEntityEssentiaShot(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityEssentiaShot entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityEssentiaShot entity) {
        return RenderEntityEssentiaShot.ESSENTIA_DROP;
    }
    
    static {
        ESSENTIA_DROP = new ResourceLocation("thaumadditions", "textures/misc/essentia_drop.png");
    }
}
