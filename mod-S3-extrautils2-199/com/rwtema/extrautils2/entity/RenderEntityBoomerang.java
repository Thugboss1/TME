// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import java.util.Optional;
import net.minecraftforge.client.model.ItemLayerModel;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraftforge.common.model.TRSRTransformation;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import com.rwtema.extrautils2.backend.model.CachedRenderers;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.model.IClientClearCache;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityBoomerang extends Render<EntityBoomerang> implements IClientClearCache
{
    TextureAtlasSprite sprite;
    List<BakedQuad> model;
    
    public RenderEntityBoomerang(final RenderManager renderManager) {
        super(renderManager);
        CachedRenderers.register(this);
    }
    
    public static void renderModel(final List<BakedQuad> bakedQuads) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer worldrenderer = CompatClientHelper.wrap(tessellator.func_178180_c());
        worldrenderer.begin(7, DefaultVertexFormats.field_176599_b);
        for (final BakedQuad bakedquad : bakedQuads) {
            LightUtil.renderQuadColor(CompatClientHelper.unwrap(worldrenderer), bakedquad, -1);
        }
        tessellator.func_78381_a();
    }
    
    public void doRender(@Nonnull final EntityBoomerang entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        if (this.sprite == null) {
            this.sprite = (TextureAtlasSprite)Textures.sprites.get((Object)"boomerang");
            if (this.sprite == null) {
                this.sprite = Textures.MISSING_SPRITE;
            }
            this.model = (List<BakedQuad>)ItemLayerModel.getQuadsForSprite(-1, this.sprite, DefaultVertexFormats.field_176599_b, (Optional)CompatHelper112.optionalOf(TRSRTransformation.identity()));
        }
        boolean flag = false;
        if (this.func_180548_c((Entity)entity)) {
            this.field_76990_c.field_78724_e.func_110581_b(this.getEntityTexture(entity)).func_174936_b(false, false);
            flag = true;
        }
        GlStateManager.func_179091_B();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179109_b(0.0f, 0.125f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks + 90.0f, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 0.0f, 0.0f, -1.0f);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(90.0f, 1.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f + MCTimer.renderTimer * 16.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        renderModel(this.model);
        GlStateManager.func_179121_F();
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        this.func_180548_c((Entity)entity);
        if (flag) {
            this.field_76990_c.field_78724_e.func_110581_b(this.getEntityTexture(entity)).func_174935_a();
        }
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntityBoomerang entity) {
        return TextureMap.field_110575_b;
    }
    
    public void clientClear() {
        this.sprite = null;
        this.model = null;
    }
}
