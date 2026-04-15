// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderArrow;

public class RenderArrowCore extends RenderArrow
{
    ResourceLocation res;
    
    public RenderArrowCore(final RenderManager renderManagerIn, final ResourceLocation res) {
        super(renderManagerIn);
        this.res = res;
    }
    
    protected ResourceLocation func_110775_a(final Entity entity) {
        return this.res;
    }
}
