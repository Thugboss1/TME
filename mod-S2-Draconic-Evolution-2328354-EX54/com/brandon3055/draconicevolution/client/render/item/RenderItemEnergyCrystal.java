// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.vec.Transformation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.shader.ShaderProgram;
import codechicken.lib.render.CCModel;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemEnergyCrystal implements IItemRenderer
{
    private CCModel crystalFull;
    private CCModel crystalHalf;
    private CCModel crystalBase;
    private static ShaderProgram shaderProgram;
    private static float[] r;
    private static float[] g;
    private static float[] b;
    
    public RenderItemEnergyCrystal() {
        Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/crystal.obj"));
        this.crystalFull = CCModel.combine((Collection)map.values());
        map = OBJParser.parseModels(ResourceHelperDE.getResource("models/crystal_half.obj"));
        this.crystalHalf = map.get("Crystal");
        this.crystalBase = map.get("Base");
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public void renderItem(final ItemStack item, final ItemCameraTransforms.TransformType transformType) {
        final EnergyCrystal.CrystalType type = EnergyCrystal.CrystalType.fromMeta(item.func_77952_i());
        final int tier = EnergyCrystal.CrystalType.getTier(item.func_77952_i());
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        final CCRenderState ccrs = CCRenderState.instance();
        final Matrix4 mat = RenderUtils.getMatrix(new Vector3(0.5, (type == EnergyCrystal.CrystalType.CRYSTAL_IO) ? 0.0 : 0.5, 0.5), new Rotation(0.0, 0.0, 0.0, 0.0), 1.0);
        ResourceHelperDE.bindTexture("textures/models/crystal_purple_transparent.png");
        if (type == EnergyCrystal.CrystalType.CRYSTAL_IO) {
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalBase.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            mat.apply((Transformation)new Rotation((double)(ClientEventHandler.elapsedTicks / 400.0f), 0.0, 1.0, 0.0));
            ResourceHelperDE.bindTexture("textures/models/reactor_core.png");
            this.bindShader(0.0f, tier);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalHalf.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            this.releaseShader();
        }
        else {
            this.bindShader(0.0f, tier);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalFull.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            this.releaseShader();
        }
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public void bindShader(final float partialTicks, final int tier) {
        if (DEShaders.useShaders()) {
            if (RenderItemEnergyCrystal.shaderProgram == null) {
                (RenderItemEnergyCrystal.shaderProgram = new ShaderProgram()).attachShader(DEShaders.energyCrystal_V);
                RenderItemEnergyCrystal.shaderProgram.attachShader(DEShaders.energyCrystal_F);
            }
            RenderItemEnergyCrystal.shaderProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + partialTicks) / 50.0f);
                cache.glUniform1F("mipmap", 0.0f);
                cache.glUniform1I("type", tier);
                cache.glUniform2F("angle", 0.0f, 0.0f);
            });
        }
        else {
            ResourceHelperDE.bindTexture("textures/models/crystal_no_shader.png");
            GlStateManager.func_179124_c(RenderItemEnergyCrystal.r[tier], RenderItemEnergyCrystal.g[tier], RenderItemEnergyCrystal.b[tier]);
        }
    }
    
    private void releaseShader() {
        if (DEShaders.useShaders()) {
            RenderItemEnergyCrystal.shaderProgram.releaseShader();
        }
    }
    
    static {
        RenderItemEnergyCrystal.r = new float[] { 0.0f, 0.47f, 1.0f };
        RenderItemEnergyCrystal.g = new float[] { 0.2f, 0.0f, 0.4f };
        RenderItemEnergyCrystal.b = new float[] { 0.3f, 0.58f, 0.1f };
    }
}
