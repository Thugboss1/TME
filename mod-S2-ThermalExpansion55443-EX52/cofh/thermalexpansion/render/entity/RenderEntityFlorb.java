// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render.entity;

import net.minecraft.entity.Entity;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import cofh.thermalexpansion.item.ItemFlorb;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderManager;
import cofh.thermalexpansion.entity.projectile.EntityFlorb;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityFlorb extends Render<EntityFlorb>
{
    public RenderEntityFlorb(final RenderManager renderManager) {
        super(renderManager);
    }
    
    protected ResourceLocation getEntityTexture(final EntityFlorb entity) {
        return TextureMap.field_110575_b;
    }
    
    public void doRender(final EntityFlorb florb, final double d0, final double d1, final double d2, final float f, final float f1) {
        if (florb.getFluid() == null) {
            return;
        }
        final Fluid fluid = florb.getFluid();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(180.0f - this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        Minecraft.func_71410_x().func_175599_af().func_181564_a(ItemFlorb.getFlorb(fluid), ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
}
