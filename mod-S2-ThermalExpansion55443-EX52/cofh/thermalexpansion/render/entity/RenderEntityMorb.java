// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.init.TEItems;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderManager;
import cofh.thermalexpansion.entity.projectile.EntityMorb;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityMorb extends Render<EntityMorb>
{
    public RenderEntityMorb(final RenderManager renderManager) {
        super(renderManager);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMorb entity) {
        return TextureMap.field_110575_b;
    }
    
    public void doRender(final EntityMorb morb, final double d0, final double d1, final double d2, final float f, final float f1) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(180.0f - this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        final int type = MathHelper.clamp(morb.getType(), 0, 1);
        final ItemStack stack = new ItemStack((Item)TEItems.itemMorb, 1, type);
        stack.func_77982_d(morb.getEntity());
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
}
