// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderWither;

public class RenderPinkWither extends RenderWither
{
    private static final ResourceLocation resource;
    
    public RenderPinkWither(final RenderManager manager) {
        super(manager);
    }
    
    @Nonnull
    protected ResourceLocation func_110775_a(final EntityWither entity) {
        return RenderPinkWither.resource;
    }
    
    static {
        resource = new ResourceLocation("botania:textures/model/wither_pink.png");
    }
}
