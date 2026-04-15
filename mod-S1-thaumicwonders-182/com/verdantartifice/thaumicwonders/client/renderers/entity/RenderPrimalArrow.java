// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.entities.EntityPrimalArrow;
import net.minecraft.client.renderer.entity.RenderArrow;

@SideOnly(Side.CLIENT)
public class RenderPrimalArrow extends RenderArrow<EntityPrimalArrow>
{
    private static final ResourceLocation RES_AIR;
    private static final ResourceLocation RES_EARTH;
    private static final ResourceLocation RES_FIRE;
    private static final ResourceLocation RES_WATER;
    private static final ResourceLocation RES_ORDER;
    private static final ResourceLocation RES_ENTROPY;
    
    public RenderPrimalArrow(final RenderManager renderManagerIn) {
        super(renderManagerIn);
    }
    
    protected ResourceLocation getEntityTexture(final EntityPrimalArrow entity) {
        switch (entity.getArrowType()) {
            case 5: {
                return RenderPrimalArrow.RES_ENTROPY;
            }
            case 4: {
                return RenderPrimalArrow.RES_ORDER;
            }
            case 3: {
                return RenderPrimalArrow.RES_WATER;
            }
            case 2: {
                return RenderPrimalArrow.RES_FIRE;
            }
            case 1: {
                return RenderPrimalArrow.RES_EARTH;
            }
            default: {
                return RenderPrimalArrow.RES_AIR;
            }
        }
    }
    
    static {
        RES_AIR = new ResourceLocation("thaumicwonders", "textures/entities/primal_arrow_air.png");
        RES_EARTH = new ResourceLocation("thaumicwonders", "textures/entities/primal_arrow_earth.png");
        RES_FIRE = new ResourceLocation("thaumicwonders", "textures/entities/primal_arrow_fire.png");
        RES_WATER = new ResourceLocation("thaumicwonders", "textures/entities/primal_arrow_water.png");
        RES_ORDER = new ResourceLocation("thaumicwonders", "textures/entities/primal_arrow_order.png");
        RES_ENTROPY = new ResourceLocation("thaumicwonders", "textures/entities/primal_arrow_entropy.png");
    }
}
