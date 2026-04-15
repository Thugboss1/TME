// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.MinecraftForgeClient;
import codechicken.lib.vec.uv.IconTransformation;
import com.brandon3055.draconicevolution.client.DETextureCache;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.texture.TextureUtils;
import codechicken.lib.render.CCRenderState;
import java.util.Map;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Scale;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyPylon;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileEnergyPylon extends TESRBase<TileEnergyPylon>
{
    private static CCModel model;
    
    public RenderTileEnergyPylon() {
        final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/pylon_sphere.obj"));
        (RenderTileEnergyPylon.model = CCModel.combine((Collection)map.values())).apply((Transformation)new Scale(0.35, 0.35, 0.35));
        RenderTileEnergyPylon.model.computeNormals();
    }
    
    public void render(final TileEnergyPylon te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        if (!te.structureValid.value) {
            return;
        }
        final CCRenderState ccrs = CCRenderState.instance();
        TextureUtils.bindBlockTexture();
        GlStateManager.func_179094_E();
        final Vector3 translateVector = new Vector3(x + 0.5, y + (te.sphereOnTop.value ? 1.5 : -0.5), z + 0.5);
        translateVector.translation().glApply();
        final IconTransformation iconTransform = new IconTransformation(DETextureCache.getDETexture("models/pylon_sphere_texture"));
        this.setLighting(200.0f);
        if (MinecraftForgeClient.getRenderPass() == 0) {
            GlStateManager.func_179129_p();
            ccrs.startDrawing(4, DefaultVertexFormats.field_181710_j);
            final Rotation rotY = new Rotation((ClientEventHandler.elapsedTicks + partialTicks) * 2.0f * 0.017453292519943, new Vector3(0.0, 1.0, 0.5).normalize());
            RenderTileEnergyPylon.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)iconTransform, (IVertexOperation)rotY });
            ccrs.draw();
            GlStateManager.func_179089_o();
        }
        else {
            float f = (ClientEventHandler.elapsedTicks + partialTicks) % 30.0f / 30.0f;
            if (te.isOutputMode.value) {
                f = 1.0f - f;
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_179092_a(516, 0.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f - f);
            GlStateManager.func_179147_l();
            ccrs.startDrawing(4, DefaultVertexFormats.field_181710_j);
            RenderTileEnergyPylon.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)iconTransform, (IVertexOperation)new Scale((double)(1.0f + f), (double)(1.0f + f), (double)(1.0f + f)) });
            ccrs.draw();
            GlStateManager.func_179092_a(516, 0.1f);
            GlStateManager.func_179084_k();
        }
        GlStateManager.func_179121_F();
    }
}
