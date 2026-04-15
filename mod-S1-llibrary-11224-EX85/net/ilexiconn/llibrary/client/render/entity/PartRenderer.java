// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.render.entity;

import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.server.entity.multipart.PartEntity;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class PartRenderer extends Render<PartEntity>
{
    protected PartRenderer(final RenderManager renderManager) {
        super(renderManager);
    }
    
    protected ResourceLocation getEntityTexture(final PartEntity entity) {
        return null;
    }
    
    public static class Factory implements IRenderFactory<PartEntity>
    {
        public Render<? super PartEntity> createRenderFor(final RenderManager manager) {
            return new PartRenderer(manager);
        }
    }
}
