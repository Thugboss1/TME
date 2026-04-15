// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.EntityCrossbowArrow;
import net.minecraft.client.renderer.entity.RenderArrow;

@SideOnly(Side.CLIENT)
public class RenderCrossbowArrow extends RenderArrow<EntityCrossbowArrow>
{
    private static final ResourceLocation RES_ARROW;
    
    public RenderCrossbowArrow(final RenderManager renderManagerIn) {
        super(renderManagerIn);
    }
    
    protected ResourceLocation getEntityTexture(final EntityCrossbowArrow entity) {
        return RenderCrossbowArrow.RES_ARROW;
    }
    
    static {
        RES_ARROW = new ResourceLocation("textures/entity/projectiles/arrow.png");
    }
}
