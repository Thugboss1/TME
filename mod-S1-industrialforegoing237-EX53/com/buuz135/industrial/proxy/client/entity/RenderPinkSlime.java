// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.entity;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.buuz135.industrial.entity.EntityPinkSlime;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderPinkSlime extends RenderLiving<EntityPinkSlime>
{
    public static final List<String> NAMES;
    private static final ResourceLocation PINK_SLIME_TEXTURES;
    private static final ResourceLocation PINK_SLIME_TEXTURES_RGB;
    
    public RenderPinkSlime(final RenderManager rendermanagerIn) {
        super(rendermanagerIn, (ModelBase)new ModelSlime(16), 0.25f);
        this.func_177094_a((LayerRenderer)new LayerPinkGel(this));
    }
    
    public void doRender(final EntityPinkSlime entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.field_76989_e = 0.25f * entity.func_70809_q();
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected void preRenderCallback(final EntityPinkSlime entitylivingbaseIn, final float partialTickTime) {
        final float f = 0.999f;
        GlStateManager.func_179152_a(0.999f, 0.999f, 0.999f);
        final float f2 = (float)entitylivingbaseIn.func_70809_q();
        final float f3 = (entitylivingbaseIn.field_70812_c + (entitylivingbaseIn.field_70811_b - entitylivingbaseIn.field_70812_c) * partialTickTime) / (f2 * 0.5f + 1.0f);
        final float f4 = 1.0f / (f3 + 1.0f);
        GlStateManager.func_179152_a(f4 * f2, 1.0f / f4 * f2, f4 * f2);
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityPinkSlime entity) {
        return (entity.func_145818_k_() && RenderPinkSlime.NAMES.contains(entity.func_145748_c_().func_150260_c().toLowerCase())) ? RenderPinkSlime.PINK_SLIME_TEXTURES_RGB : RenderPinkSlime.PINK_SLIME_TEXTURES;
    }
    
    static {
        NAMES = Arrays.asList("buuz135", "the_codedone");
        PINK_SLIME_TEXTURES = new ResourceLocation("industrialforegoing", "textures/entity/pink_slime.png");
        PINK_SLIME_TEXTURES_RGB = new ResourceLocation("industrialforegoing", "textures/entity/pink_slime_white.png");
    }
}
