// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import com.meteor.extrabotany.common.entity.EntityBottledStar;
import net.minecraft.client.renderer.entity.Render;

public class RenderBottledStar extends Render<EntityBottledStar>
{
    public RenderBottledStar(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntityBottledStar weapon, final double x, final double y, final double z, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        GlStateManager.func_179103_j(7425);
        ShaderHelper.useShader(ShaderHelper.halo);
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        GlStateManager.func_179114_b(weapon.field_70173_aa * 6.0f, 0.0f, 1.0f, 0.0f);
        Minecraft.func_71410_x().func_175599_af().func_181564_a(new ItemStack(ModItems.bottledstar), ItemCameraTransforms.TransformType.GROUND);
        ShaderHelper.releaseShader();
        GlStateManager.func_179145_e();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntityBottledStar entity) {
        return TextureMap.field_110575_b;
    }
}
