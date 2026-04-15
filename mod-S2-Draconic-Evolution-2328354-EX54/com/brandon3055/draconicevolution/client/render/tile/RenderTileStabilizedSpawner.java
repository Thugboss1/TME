// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.blocks.tileentity.StabilizedSpawnerLogic;
import java.util.List;
import com.brandon3055.brandonscore.utils.ModelUtils;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileStabilizedSpawner extends TESRBase<TileStabilizedSpawner>
{
    private static ItemStack[] CORE_RENDER_ITEMS;
    
    public void render(final TileStabilizedSpawner te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final StabilizedSpawnerLogic mobSpawnerLogic = te.spawnerLogic;
        final Entity entity = mobSpawnerLogic.func_184994_d();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y, (float)z + 0.5f);
        if (entity != null) {
            GlStateManager.func_179094_E();
            float f = 0.53125f;
            final float f2 = Math.max(entity.field_70130_N, entity.field_70131_O);
            if (f2 > 1.0) {
                f /= f2;
            }
            final float rotation = (float)(mobSpawnerLogic.func_177223_e() + (mobSpawnerLogic.func_177222_d() - mobSpawnerLogic.func_177223_e()) * partialTicks) * 10.0f;
            GlStateManager.func_179109_b(0.0f, 0.4f, 0.0f);
            GlStateManager.func_179114_b(rotation, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -0.2f, 0.0f);
            GlStateManager.func_179114_b(-30.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(f, f, f);
            entity.func_70012_b(x, y, z, 0.0f, 0.0f);
            Minecraft.func_71410_x().func_175598_ae().func_188391_a(entity, 0.0, 0.0, 0.0, 0.0f, partialTicks, false);
            GlStateManager.func_179121_F();
        }
        final ItemStack stack = RenderTileStabilizedSpawner.CORE_RENDER_ITEMS[te.spawnerTier.value.ordinal()];
        final IBakedModel bakedModel = getStackModel(stack);
        final List<BakedQuad> quads = bakedModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L);
        GlStateManager.func_179137_b(-0.25, 1.225, -0.25);
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        TextureUtils.bindBlockTexture();
        ModelUtils.renderQuads((List)quads);
        this.setLighting(200.0f);
        renderEffect(quads);
        this.resetLighting();
        GlStateManager.func_179137_b(0.0, 0.0, 1.9);
        ModelUtils.renderQuads((List)quads);
        this.setLighting(200.0f);
        renderEffect(quads);
        this.resetLighting();
        GlStateManager.func_179121_F();
    }
    
    public static void renderEffect(final List<BakedQuad> quads) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179143_c(514);
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_COLOR, GlStateManager.DestFactor.ONE);
        ResourceHelperDE.bindTexture(ResourceHelperDE.getResourceRAW("textures/misc/enchanted_item_glint.png"));
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f = Minecraft.func_71386_F() % 3000L / 3000.0f / 8.0f;
        GlStateManager.func_179109_b(f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-50.0f, 0.0f, 0.0f, 1.0f);
        ModelUtils.renderQuadsARGB((List)quads, -5337056);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f2 = Minecraft.func_71386_F() % 4873L / 4873.0f / 8.0f;
        GlStateManager.func_179109_b(-f2, 0.0f, 0.0f);
        GlStateManager.func_179114_b(10.0f, 0.0f, 0.0f, 1.0f);
        ModelUtils.renderQuadsARGB((List)quads, -5337056);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179145_e();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(true);
        TextureUtils.bindBlockTexture();
        GlStateManager.func_179084_k();
    }
    
    static {
        RenderTileStabilizedSpawner.CORE_RENDER_ITEMS = new ItemStack[] { new ItemStack((Item)DEFeatures.draconicCore), new ItemStack((Item)DEFeatures.wyvernCore), new ItemStack((Item)DEFeatures.awakenedCore), new ItemStack((Item)DEFeatures.chaoticCore) };
    }
}
