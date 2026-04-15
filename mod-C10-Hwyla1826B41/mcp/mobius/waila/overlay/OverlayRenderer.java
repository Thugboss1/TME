// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import org.lwjgl.opengl.GL11;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.api.event.WailaRenderEvent;
import mcp.mobius.waila.api.impl.DataAccessorCommon;
import net.minecraft.client.renderer.RenderHelper;
import mcp.mobius.waila.config.OverlayConfig;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import mcp.mobius.waila.api.impl.ConfigHandler;

public class OverlayRenderer
{
    protected static boolean hasLight;
    protected static boolean hasDepthTest;
    protected static boolean hasLight0;
    protected static boolean hasLight1;
    protected static boolean hasRescaleNormal;
    protected static boolean hasColorMaterial;
    protected static boolean depthMask;
    protected static int depthFunc;
    
    public static void renderOverlay() {
        if (WailaTickHandler.instance().tooltip == null) {
            return;
        }
        if (!ConfigHandler.instance().showTooltip()) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71462_r != null || mc.field_71441_e == null) {
            return;
        }
        if (ConfigHandler.instance().hideFromList() && mc.field_71474_y.field_74321_H.func_151470_d() && !mc.func_71387_A()) {
            return;
        }
        if (!Minecraft.func_71382_s()) {
            return;
        }
        if (mc.field_71474_y.field_74330_P && ConfigHandler.instance().hideFromDebug()) {
            return;
        }
        if (RayTracing.instance().getTarget() == null) {
            return;
        }
        if (RayTracing.instance().getTarget().field_72313_a == RayTraceResult.Type.BLOCK && !RayTracing.instance().getTargetStack().func_190926_b()) {
            renderOverlay(WailaTickHandler.instance().tooltip);
        }
        if (RayTracing.instance().getTarget().field_72313_a == RayTraceResult.Type.ENTITY && ConfigHandler.instance().getConfig("general.showents")) {
            renderOverlay(WailaTickHandler.instance().tooltip);
        }
    }
    
    public static void renderOverlay(final Tooltip tooltip) {
        Minecraft.func_71410_x().field_71424_I.func_76320_a("Waila Overlay");
        GlStateManager.func_179094_E();
        saveGLState();
        GlStateManager.func_179152_a(OverlayConfig.scale, OverlayConfig.scale, 1.0f);
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        final WailaRenderEvent.Pre event = new WailaRenderEvent.Pre(DataAccessorCommon.instance, tooltip.x, tooltip.y, tooltip.w, tooltip.h);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            loadGLState();
            GlStateManager.func_179126_j();
            GlStateManager.func_179121_F();
            return;
        }
        drawTooltipBox(event.getX(), event.getY(), event.getWidth(), event.getHeight(), OverlayConfig.bgcolor, OverlayConfig.gradient1, OverlayConfig.gradient2);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        tooltip.draw();
        GlStateManager.func_179084_k();
        tooltip.draw2nd();
        if (tooltip.hasIcon()) {
            RenderHelper.func_74520_c();
        }
        GlStateManager.func_179091_B();
        if (tooltip.hasIcon() && !tooltip.stack.func_190926_b()) {
            DisplayUtil.renderStack(event.getX() + 5, event.getY() + event.getHeight() / 2 - 8, tooltip.stack);
        }
        MinecraftForge.EVENT_BUS.post((Event)new WailaRenderEvent.Post(event.getX(), event.getY(), event.getWidth(), event.getHeight()));
        loadGLState();
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
        Minecraft.func_71410_x().field_71424_I.func_76319_b();
    }
    
    public static void saveGLState() {
        OverlayRenderer.hasLight = GL11.glGetBoolean(2896);
        OverlayRenderer.hasLight0 = GL11.glGetBoolean(16384);
        OverlayRenderer.hasLight1 = GL11.glGetBoolean(16385);
        OverlayRenderer.hasDepthTest = GL11.glGetBoolean(2929);
        OverlayRenderer.hasRescaleNormal = GL11.glGetBoolean(32826);
        OverlayRenderer.hasColorMaterial = GL11.glGetBoolean(2903);
        OverlayRenderer.depthFunc = GL11.glGetInteger(2932);
        OverlayRenderer.depthMask = GL11.glGetBoolean(2930);
        GL11.glPushAttrib(1);
    }
    
    public static void loadGLState() {
        GlStateManager.func_179132_a(OverlayRenderer.depthMask);
        GlStateManager.func_179143_c(OverlayRenderer.depthFunc);
        if (OverlayRenderer.hasLight) {
            GlStateManager.func_179145_e();
        }
        else {
            GlStateManager.func_179140_f();
        }
        if (OverlayRenderer.hasLight0) {
            GlStateManager.func_179085_a(0);
        }
        else {
            GlStateManager.func_179122_b(0);
        }
        if (OverlayRenderer.hasLight1) {
            GlStateManager.func_179085_a(1);
        }
        else {
            GlStateManager.func_179122_b(1);
        }
        if (OverlayRenderer.hasDepthTest) {
            GlStateManager.func_179126_j();
        }
        else {
            GlStateManager.func_179097_i();
        }
        if (OverlayRenderer.hasRescaleNormal) {
            GlStateManager.func_179091_B();
        }
        else {
            GlStateManager.func_179101_C();
        }
        if (OverlayRenderer.hasColorMaterial) {
            GlStateManager.func_179142_g();
        }
        else {
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179099_b();
    }
    
    public static void drawTooltipBox(final int x, final int y, final int w, final int h, final int bg, final int grad1, final int grad2) {
        DisplayUtil.drawGradientRect(x + 1, y, w - 1, 1, bg, bg);
        DisplayUtil.drawGradientRect(x + 1, y + h, w - 1, 1, bg, bg);
        DisplayUtil.drawGradientRect(x + 1, y + 1, w - 1, h - 1, bg, bg);
        DisplayUtil.drawGradientRect(x, y + 1, 1, h - 1, bg, bg);
        DisplayUtil.drawGradientRect(x + w, y + 1, 1, h - 1, bg, bg);
        DisplayUtil.drawGradientRect(x + 1, y + 2, 1, h - 3, grad1, grad2);
        DisplayUtil.drawGradientRect(x + w - 1, y + 2, 1, h - 3, grad1, grad2);
        DisplayUtil.drawGradientRect(x + 1, y + 1, w - 1, 1, grad1, grad1);
        DisplayUtil.drawGradientRect(x + 1, y + h - 1, w - 1, 1, grad2, grad2);
    }
}
