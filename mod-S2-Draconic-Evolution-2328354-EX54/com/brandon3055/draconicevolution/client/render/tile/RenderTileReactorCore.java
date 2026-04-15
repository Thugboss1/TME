// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import codechicken.lib.vec.Matrix4;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import net.minecraftforge.client.MinecraftForgeClient;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import com.brandon3055.brandonscore.utils.HolidayHelper;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.shader.ShaderProgram;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileReactorCore extends TESRBase<TileReactorCore>
{
    private static CCModel model;
    private static CCModel model_no_shade;
    private static ShaderProgram reactorProgram;
    private static ShaderProgram shieldProgram;
    
    public RenderTileReactorCore() {
        if (RenderTileReactorCore.model == null) {
            Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/block/obj_models/reactor_core.obj"));
            RenderTileReactorCore.model = CCModel.combine((Collection)map.values());
            map = OBJParser.parseModels(ResourceHelperDE.getResource("models/reactor_core_model.obj"));
            RenderTileReactorCore.model_no_shade = CCModel.combine((Collection)map.values());
        }
    }
    
    public void render(final TileReactorCore te, double x, double y, double z, final float partialTicks, final int destroyStage, final float a) {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179140_f();
        if (HolidayHelper.isAprilFools()) {
            final Frustum frustum = new Frustum();
            final Minecraft mc = Minecraft.func_71410_x();
            final Entity entity = mc.func_175606_aa();
            final double d0 = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * mc.func_184121_ak();
            final double d2 = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * mc.func_184121_ak();
            final double d3 = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * mc.func_184121_ak();
            frustum.func_78547_a(d0, d2, d3);
            te.inView = frustum.func_78546_a(new AxisAlignedBB((te.roller == null) ? te.func_174877_v() : te.roller.pos.getPos()).func_72314_b(3.0, 3.0, 3.0));
            if (te.roller != null) {
                final Vec3D pos = te.roller.pos;
                final Vec3D lastPos = te.roller.lastPos;
                final Vec3D tePos = Vec3D.getCenter((TileEntity)te);
                final double xOffset = pos.x - tePos.x + (pos.x - lastPos.x) * partialTicks;
                final double yOffset = pos.y - tePos.y + (pos.y - lastPos.y) * partialTicks;
                final double zOffset = pos.z - tePos.z + (pos.z - lastPos.z) * partialTicks;
                x += xOffset;
                y += yOffset;
                z += zOffset;
                final float travel = (float)Utils.getDistanceAtoB((double)te.func_174877_v().func_177958_n(), (double)te.func_174877_v().func_177952_p(), pos.x, pos.z);
                GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
                GlStateManager.func_179114_b(travel * (360.0f / (float)(te.getCoreDiameter() * 3.141592653589793)), (float)Math.sin(te.roller.direction), 0.0f, (float)Math.cos(te.roller.direction) * -1.0f);
                GlStateManager.func_179137_b(-(x + 0.5), -(y + 0.5), -(z + 0.5));
            }
        }
        this.setLighting(200.0f);
        final double diameter = te.getCoreDiameter();
        final float t = (float)(te.temperature.value / 10000.0);
        final float intensity = (t <= 0.2) ? ((float)Utils.map((double)t, 0.0, 0.2, 0.0, 0.3)) : ((t <= 0.8) ? ((float)Utils.map((double)t, 0.2, 0.8, 0.3, 1.0)) : ((float)Utils.map((double)t, 0.8, 1.0, 1.0, 1.3)));
        final float shieldPower = (float)((te.maxShieldCharge.value > 0.0) ? (te.shieldCharge.value / te.maxShieldCharge.value) : 0.0);
        if (MinecraftForgeClient.getRenderPass() == 0) {
            final float animation = (te.coreAnimation + partialTicks * (float)te.shaderAnimationState.value) / 20.0f;
            renderCore(x, y, z, partialTicks, intensity, animation, diameter, DEShaders.useShaders());
        }
        else if (te.shieldAnimationState > 0.0f) {
            final float animation = (te.shieldAnimation + partialTicks * te.shieldAnimationState) / 20.0f;
            float power = 0.7f * shieldPower - (1.0f - te.shieldAnimationState);
            if (te.reactorState.value == TileReactorCore.ReactorState.BEYOND_HOPE) {
                power = 0.05f;
            }
            renderShield(x, y, z, partialTicks, power, animation, diameter, DEShaders.useShaders());
        }
        this.resetLighting();
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    public void renderItem() {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179140_f();
        this.setLighting(200.0f);
        final float scale = 1.3f;
        final float animation = 0.0f;
        final float intensity = 0.0f;
        renderCore(0.0, 0.0, 0.0, 0.0f, intensity, animation, scale, DEShaders.useShaders());
        this.resetLighting();
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    public static void renderGUI(final TileReactorCore te, final int x, final int y) {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        final double diameter = 100.0;
        final float t = (float)(te.temperature.value / 10000.0);
        final float intensity = (t <= 0.2) ? ((float)Utils.map((double)t, 0.0, 0.2, 0.0, 0.3)) : ((t <= 0.8) ? ((float)Utils.map((double)t, 0.2, 0.8, 0.3, 1.0)) : ((float)Utils.map((double)t, 0.8, 1.0, 1.0, 1.3)));
        final float animation = (te.coreAnimation + 0.0f * (float)te.shaderAnimationState.value) / 20.0f;
        final float shieldPower = (float)((te.maxShieldCharge.value > 0.0) ? (te.shieldCharge.value / te.maxShieldCharge.value) : 0.0);
        renderCore(x - 0.5, y, 100.0, 0.0f, intensity, animation, diameter, DEShaders.useShaders());
        renderShield(x - 0.5, y, 100.0, 0.0f, 0.7f * shieldPower - (float)(1.0 - te.shaderAnimationState.value), animation, diameter, DEShaders.useShaders());
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    private static void renderCore(final double x, final double y, final double z, final float partialTicks, final float intensity, final float animation, final double diameter, final boolean useShader) {
        ResourceHelperDE.bindTexture("textures/models/reactor_core.png");
        if (useShader) {
            if (RenderTileReactorCore.reactorProgram == null) {
                (RenderTileReactorCore.reactorProgram = new ShaderProgram()).attachShader(DEShaders.reactor);
            }
            RenderTileReactorCore.reactorProgram.useShader(cache -> {
                cache.glUniform1F("time", animation);
                cache.glUniform1F("intensity", intensity);
            });
        }
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
        final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 0.5, z + 0.5), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0), diameter);
        RenderTileReactorCore.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
        ccrs.draw();
        if (useShader) {
            RenderTileReactorCore.reactorProgram.releaseShader();
        }
    }
    
    private static void renderShield(final double x, final double y, final double z, final float partialTicks, final float power, final float animation, final double diameter, final boolean useShader) {
        ResourceHelperDE.bindTexture("textures/models/reactor_shield.png");
        if (useShader) {
            if (RenderTileReactorCore.shieldProgram == null) {
                (RenderTileReactorCore.shieldProgram = new ShaderProgram()).attachShader(DEShaders.reactorShield);
            }
            RenderTileReactorCore.shieldProgram.useShader(cache -> {
                cache.glUniform1F("time", animation);
                cache.glUniform1F("intensity", power);
            });
        }
        else {
            final float ff = 0.5f;
            final float r = (ff < 0.5f) ? (1.0f - ff * 2.0f) : 0.0f;
            final float g = (ff > 0.5f) ? ((ff - 0.5f) * 2.0f) : 0.0f;
            final float b = ff * 2.0f;
            final float a = (ff < 0.1f) ? (ff * 10.0f) : 1.0f;
            GlStateManager.func_179131_c(r, g, b, a);
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_179092_a(516, 0.0f);
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
        if (useShader) {
            final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 0.5, z + 0.5), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0), diameter * 1.05);
            RenderTileReactorCore.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
        }
        else {
            final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 0.5, z + 0.5), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 400.0f), 0.0, 1.0, 0.0), diameter * -0.525);
            RenderTileReactorCore.model_no_shade.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
        }
        ccrs.draw();
        GlStateManager.func_179092_a(516, 0.1f);
        if (useShader) {
            RenderTileReactorCore.shieldProgram.releaseShader();
        }
    }
    
    public boolean isGlobalRenderer(final TileReactorCore te) {
        return true;
    }
    
    static {
        RenderTileReactorCore.model = null;
    }
}
