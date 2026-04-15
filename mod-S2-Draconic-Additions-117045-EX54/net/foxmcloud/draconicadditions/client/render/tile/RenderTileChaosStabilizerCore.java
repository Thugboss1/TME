// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import net.minecraftforge.client.MinecraftForgeClient;
import com.brandon3055.brandonscore.utils.Utils;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.shader.ShaderProgram;
import codechicken.lib.render.CCModel;
import net.foxmcloud.draconicadditions.blocks.chaosritual.tileentity.TileChaosStabilizerCore;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileChaosStabilizerCore extends TESRBase<TileChaosStabilizerCore>
{
    private static CCModel model;
    private static CCModel model_no_shade;
    private static ShaderProgram reactorProgram;
    
    public RenderTileChaosStabilizerCore() {
        if (RenderTileChaosStabilizerCore.model == null) {
            Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/block/obj_models/reactor_core.obj"));
            RenderTileChaosStabilizerCore.model = CCModel.combine((Collection)map.values());
            map = OBJParser.parseModels(ResourceHelperDE.getResource("models/reactor_core_model.obj"));
            RenderTileChaosStabilizerCore.model_no_shade = CCModel.combine((Collection)map.values());
        }
    }
    
    public void render(final TileChaosStabilizerCore te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179140_f();
        this.setLighting(100.0f);
        final double diameter = te.getCoreDiameter();
        final double t = te.getCoreIntensity();
        final double intensity = (t <= 0.2) ? Utils.map(t, 0.0, 0.2, 0.0, 0.3) : ((t <= 0.8) ? Utils.map(t, 0.2, 0.8, 0.3, 1.0) : Utils.map(t, 0.8, 1.0, 1.0, 1.3));
        if (MinecraftForgeClient.getRenderPass() == 0) {
            final float animation = partialTicks / 10.0f;
            renderCore(x, y, z, partialTicks, (float)intensity, animation, diameter, DEShaders.useShaders());
        }
        this.resetLighting();
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    public void renderItem() {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179140_f();
        this.setLighting(100.0f);
        final float scale = 1.3f;
        final float animation = 0.0f;
        final float intensity = 0.25f;
        renderCore(0.0, 0.0, 0.0, 0.0f, intensity, animation, scale, DEShaders.useShaders());
        this.resetLighting();
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    private static void renderCore(final double x, final double y, final double z, final float partialTicks, final float intensity, final float animation, final double diameter, final boolean useShader) {
        ResourceHelperDE.bindTexture("textures/models/reactor_core.png");
        if (useShader) {
            if (RenderTileChaosStabilizerCore.reactorProgram == null) {
                (RenderTileChaosStabilizerCore.reactorProgram = new ShaderProgram()).attachShader(DEShaders.reactor);
            }
            RenderTileChaosStabilizerCore.reactorProgram.useShader(cache -> {
                cache.glUniform1F("time", animation);
                cache.glUniform1F("intensity", intensity);
            });
        }
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
        final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 0.5, z + 0.5), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0), diameter);
        RenderTileChaosStabilizerCore.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
        ccrs.draw();
        if (useShader) {
            RenderTileChaosStabilizerCore.reactorProgram.releaseShader();
        }
    }
    
    public boolean isGlobalRenderer(final TileChaosStabilizerCore te) {
        return true;
    }
    
    static {
        RenderTileChaosStabilizerCore.model = null;
    }
}
