// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.utils.ModelUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.function.Function;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.util.TransformUtils;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraftforge.client.model.obj.OBJLoader;
import com.brandon3055.brandonscore.lib.FullAtlasSprite;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.brandon3055.draconicevolution.entity.EntityCustomArrow;
import net.minecraft.client.renderer.entity.Render;

public class RenderCustomArrow extends Render<EntityCustomArrow>
{
    private IBakedModel arrowModel;
    private TextureAtlasSprite fullSprite;
    
    public RenderCustomArrow(final RenderManager renderManager) {
        super(renderManager);
        this.arrowModel = null;
        this.fullSprite = (TextureAtlasSprite)new FullAtlasSprite();
    }
    
    public void doRender(final EntityCustomArrow entityArrow, final double x, final double y, final double z, final float f1, final float f2) {
        if (this.arrowModel == null) {
            try {
                this.arrowModel = OBJLoader.INSTANCE.loadModel(ResourceHelperDE.getResource("models/item/tools/arrow_common.obj")).bake((IModelState)TransformUtils.DEFAULT_ITEM, DefaultVertexFormats.field_176599_b, (Function)TextureUtils.bakedTextureGetter);
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179114_b(entityArrow.field_70126_B + (entityArrow.field_70177_z - entityArrow.field_70126_B) * f2 - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entityArrow.field_70127_C + (entityArrow.field_70125_A - entityArrow.field_70127_C) * f2, 0.0f, 0.0f, 1.0f);
        final float f3 = 0.3f;
        final float f4 = entityArrow.field_70249_b - f2;
        if (f4 > 0.0f) {
            final float f5 = -MathHelper.func_76126_a(f4 * 3.0f) * f4;
            GlStateManager.func_179114_b(f5, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179152_a(f3, f3, f3);
        GlStateManager.func_179147_l();
        GlStateManager.func_179091_B();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, 0.6f);
        if (entityArrow.bowProperties != null && entityArrow.bowProperties.energyBolt) {
            this.func_180548_c((Entity)entityArrow);
            ModelUtils.renderQuads(this.arrowModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
            GlStateManager.func_179137_b(0.0, -0.05, 0.0);
            GlStateManager.func_179139_a(1.1, 1.1, 1.02);
            GlStateManager.func_179139_a(1.1, 1.1, 1.02);
            ModelUtils.renderQuadsARGB(this.arrowModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L), 1727987712);
        }
        else {
            TextureUtils.bindBlockTexture();
            ModelUtils.renderQuads(this.arrowModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntityCustomArrow arrow) {
        return arrow.bowProperties.energyBolt ? ResourceHelperDE.getResource("textures/models/reactor_core.png") : ResourceHelperDE.getResource("items/tools/obj/arrow_common");
    }
}
