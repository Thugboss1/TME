// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.lib.Vec3D;
import codechicken.lib.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.vec.Scale;
import net.minecraft.util.EnumFacing;
import codechicken.lib.vec.Matrix4;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.vec.Transformation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCRenderState;
import net.minecraftforge.client.MinecraftForgeClient;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalDirectIO;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.shader.ShaderProgram;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileEnergyCrystal extends TESRBase<TileCrystalBase>
{
    private CCModel crystalFull;
    private CCModel crystalHalf;
    private CCModel crystalBase;
    private static ShaderProgram shaderProgram;
    private static float[] r;
    private static float[] g;
    private static float[] b;
    
    public RenderTileEnergyCrystal() {
        Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/crystal.obj"));
        this.crystalFull = CCModel.combine((Collection)map.values());
        map = OBJParser.parseModels(ResourceHelperDE.getResource("models/crystal_half.obj"));
        this.crystalHalf = map.get("Crystal");
        this.crystalBase = map.get("Base");
    }
    
    public void render(final TileCrystalBase te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        te.getFxHandler().renderCooldown = 5;
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179140_f();
        this.setLighting(200.0f);
        if (te instanceof TileCrystalDirectIO) {
            this.renderHalfCrystal((TileCrystalDirectIO)te, x, y, z, partialTicks, destroyStage, te.getTier());
        }
        else {
            this.renderCrystal(te, x, y, z, partialTicks, destroyStage, te.getTier());
        }
        this.resetLighting();
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    public void renderCrystal(final TileCrystalBase te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final int tier) {
        final boolean trans = MinecraftForgeClient.getRenderPass() == 1;
        final CCRenderState ccrs = CCRenderState.instance();
        final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 0.5, z + 0.5), new Rotation(3.1415926535897403, 1.0, 0.0, 0.0), -0.5);
        mat.apply((Transformation)new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0));
        if (destroyStage >= 0) {
            this.func_147499_a(RenderTileEnergyCrystal.field_178460_a[destroyStage]);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalFull.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            return;
        }
        if (!trans) {
            this.bindShader(te, x, y, z, partialTicks, tier);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalFull.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            this.releaseShader();
        }
        else if (!DEShaders.useShaders() || !DEConfig.useCrystalShaders) {
            ResourceHelperDE.bindTexture("textures/models/crystal_purple_transparent.png");
            GlStateManager.func_179147_l();
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalFull.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
        }
    }
    
    public void renderHalfCrystal(final TileCrystalDirectIO te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final int tier) {
        final boolean trans = MinecraftForgeClient.getRenderPass() == 1;
        ResourceHelperDE.bindTexture("textures/models/crystal_purple_transparent.png");
        final CCRenderState ccrs = CCRenderState.instance();
        final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 1.0, z + 0.5), new Rotation(0.0, 0.0, 0.0, 0.0), -0.5);
        mat.apply(Rotation.sideOrientation(((EnumFacing)te.facing.value).func_176734_d().func_176745_a(), 0).at(new Vector3(0.0, 1.0, 0.0)));
        if (destroyStage >= 0) {
            this.func_147499_a(RenderTileEnergyCrystal.field_178460_a[destroyStage]);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalBase.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            mat.apply((Transformation)new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0));
            this.crystalHalf.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            return;
        }
        if (!trans) {
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalBase.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            mat.apply((Transformation)new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0));
            ResourceHelperDE.bindTexture("textures/models/reactor_core.png");
            this.bindShader(te, x, y, z, partialTicks, tier);
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalHalf.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            this.releaseShader();
        }
        else if (!DEShaders.useShaders() || !DEConfig.useCrystalShaders) {
            GlStateManager.func_179147_l();
            mat.apply((Transformation)new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0)).apply((Transformation)new Scale(1.001));
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            this.crystalHalf.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
        }
    }
    
    public void bindShader(final TileCrystalBase te, final double x, final double y, final double z, final float partialTicks, final int tier) {
        final BlockPos pos = (te == null) ? new BlockPos(0, 0, 0) : te.func_174877_v();
        final double mm = MathHelper.clip((x * x + y * y + z * z - 5.0) / 512.0, 0.0, 1.0);
        if (DEShaders.useShaders() && DEConfig.useCrystalShaders && mm < 1.0) {
            final float xrot = (float)Math.atan2(x + 0.5, z + 0.5);
            final float dist = (float)Utils.getDistanceAtoB(Vec3D.getCenter(pos).x, Vec3D.getCenter(pos).z, Minecraft.func_71410_x().field_71439_g.field_70165_t, Minecraft.func_71410_x().field_71439_g.field_70161_v);
            final float yrot = (float)net.minecraft.util.math.MathHelper.func_181159_b((double)dist, y + 0.5);
            if (RenderTileEnergyCrystal.shaderProgram == null) {
                (RenderTileEnergyCrystal.shaderProgram = new ShaderProgram()).attachShader(DEShaders.energyCrystal_V);
                RenderTileEnergyCrystal.shaderProgram.attachShader(DEShaders.energyCrystal_F);
            }
            RenderTileEnergyCrystal.shaderProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + partialTicks) / 50.0f);
                cache.glUniform1F("mipmap", (float)mm);
                cache.glUniform1I("type", tier);
                cache.glUniform2F("angle", xrot / -3.125f, yrot / 3.125f);
            });
        }
        else {
            ResourceHelperDE.bindTexture("textures/models/crystal_no_shader.png");
            GlStateManager.func_179140_f();
            GlStateManager.func_179131_c(RenderTileEnergyCrystal.r[tier], RenderTileEnergyCrystal.g[tier], RenderTileEnergyCrystal.b[tier], 0.5f);
        }
    }
    
    private void releaseShader() {
        if (DEShaders.useShaders() && DEConfig.useCrystalShaders && RenderTileEnergyCrystal.shaderProgram != null) {
            RenderTileEnergyCrystal.shaderProgram.releaseShader();
        }
    }
    
    static {
        RenderTileEnergyCrystal.r = new float[] { 0.0f, 0.55f, 1.0f };
        RenderTileEnergyCrystal.g = new float[] { 0.35f, 0.3f, 0.572f };
        RenderTileEnergyCrystal.b = new float[] { 0.65f, 0.9f, 0.172f };
    }
}
