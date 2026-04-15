// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.ClsManager;
import org.lwjgl.opengl.KHRDebug;
import org.lwjgl.opengl.GLContext;
import net.minecraft.client.renderer.texture.TextureManager;
import com.google.common.collect.Maps;
import alexiil.mc.mod.load.baked.BakedConfig;
import org.lwjgl.opengl.SharedDrawable;
import net.minecraft.client.gui.FontRenderer;
import java.util.Map;
import net.minecraft.client.Minecraft;
import alexiil.mc.mod.load.baked.BakedFactory;
import alexiil.mc.mod.load.baked.BakedAction;
import alexiil.mc.mod.load.baked.BakedRenderingPart;
import alexiil.mc.mod.load.baked.BakedVariable;
import net.minecraft.util.ResourceLocation;

public class MinecraftDisplayerRenderer
{
    private static final ResourceLocation FONT_LOCATION;
    public final TextureAnimator animator;
    private final BakedVariable[] variables;
    private final BakedRenderingPart[] renderingParts;
    private final BakedAction[] actions;
    private final BakedFactory[] factories;
    private long lastTime;
    private Minecraft mc;
    private final Map<String, FontRenderer> fontRenderers;
    private final FontRendererSeparate _font_render_instance;
    public TextureManagerCLS textureManager;
    private boolean first;
    private SharedDrawable drawable;
    
    public MinecraftDisplayerRenderer(final BakedConfig config) {
        this.fontRenderers = Maps.newHashMap();
        this.first = true;
        this.animator = new TextureAnimator(config);
        this.mc = Minecraft.func_71410_x();
        this.textureManager = new TextureManagerCLS(this.mc.func_110442_L());
        this._font_render_instance = new FontRendererSeparate(this.mc.field_71474_y, MinecraftDisplayerRenderer.FONT_LOCATION, this.textureManager, false);
        this.mc.func_110436_a();
        this.textureManager.func_110549_a(this.mc.func_110442_L());
        this._font_render_instance.func_110549_a(this.mc.func_110442_L());
        this.variables = config.variables;
        this.renderingParts = config.renderingParts;
        this.actions = config.actions;
        this.factories = config.factories;
        this.lastTime = System.currentTimeMillis();
        config.preLoad(this);
    }
    
    public void render() {
        if (GLContext.getCapabilities().GL_KHR_debug) {
            KHRDebug.glPushDebugGroup(33354, 10, (CharSequence)"CLS_Render");
        }
        final ClsManager.Resolution resolution = ClsManager.RESOLUTION;
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, resolution.getWidth(), resolution.getHeight(), 0.0, -1.0, 1.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glDisable(2896);
        GL11.glDisable(2912);
        GL11.glDisable(6145);
        GL11.glEnable(3553);
        GL11.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glClear(16640);
        GL11.glEnable(6406);
        GL11.glAlphaFunc(516, 0.1f);
        GL11.glEnable(3042);
        GL14.glBlendFuncSeparate(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.animator.tick();
        for (final BakedVariable variable : this.variables) {
            variable.tick(this);
        }
        for (final BakedRenderingPart brp : this.renderingParts) {
            if (brp != null) {
                if (GLContext.getCapabilities().GL_KHR_debug) {
                    KHRDebug.glPushDebugGroup(33354, 10, (CharSequence)("" + brp.getOrigin()));
                }
                brp.tick(this);
                if (GLContext.getCapabilities().GL_KHR_debug) {
                    KHRDebug.glPopDebugGroup();
                }
            }
        }
        for (final BakedFactory bf : this.factories) {
            bf.tick(this);
        }
        for (final BakedAction ba : this.actions) {
            ba.tick(this);
        }
        GL11.glEnable(3042);
        GL14.glBlendFuncSeparate(770, 771, 0, 0);
        GL11.glEnable(6406);
        GL11.glAlphaFunc(516, 0.1f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (GLContext.getCapabilities().GL_KHR_debug) {
            KHRDebug.glPopDebugGroup();
        }
    }
    
    public FontRenderer fontRenderer(final String fontTexture) {
        if ("missingno".equals(fontTexture)) {
            return this._font_render_instance;
        }
        if (this.fontRenderers.containsKey(fontTexture)) {
            return this.fontRenderers.get(fontTexture);
        }
        final FontRenderer font = new FontRendererSeparate(this.mc.field_71474_y, new ResourceLocation(fontTexture), this.textureManager, false);
        font.func_110549_a(this.mc.func_110442_L());
        this.fontRenderers.put(fontTexture, font);
        return font;
    }
    
    public void close() {
        this._font_render_instance.destroy();
        this.animator.close();
        this.textureManager.deleteAll();
    }
    
    static {
        FONT_LOCATION = new ResourceLocation("textures/font/ascii.png");
    }
}
