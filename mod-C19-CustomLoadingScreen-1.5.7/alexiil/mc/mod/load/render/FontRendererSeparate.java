// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Iterator;
import net.minecraft.client.resources.SimpleResource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import org.lwjgl.opengl.GL11;
import java.util.function.Function;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import alexiil.mc.mod.load.CLSLog;
import net.minecraft.client.renderer.texture.TextureUtil;
import alexiil.mc.mod.load.json.ConfigManager;
import java.util.HashMap;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.awt.image.BufferedImage;
import net.minecraft.client.gui.FontRenderer;

public class FontRendererSeparate extends FontRenderer
{
    private static final BufferedImage EMPTY_IMAGE;
    private final Map<ResourceLocation, BufferedImage> textureData;
    private final Map<ResourceLocation, Integer> textureLocations;
    private boolean __cls__replaced__underline;
    private boolean __cls__replaced__strikethrough;
    
    public FontRendererSeparate(final GameSettings settings, final ResourceLocation location, final TextureManager textureManagerIn, final boolean unicode) {
        super(settings, location, textureManagerIn, unicode);
        this.textureData = new HashMap<ResourceLocation, BufferedImage>();
        this.textureLocations = new HashMap<ResourceLocation, Integer>();
        this.loadTex(location);
        for (int i = 0; i < 256; ++i) {
            if (i != 8) {
                if (216 > i || i > 248) {
                    this.loadTex(new ResourceLocation(String.format("textures/font/unicode_page_%02x.png", i)));
                }
            }
        }
    }
    
    private BufferedImage loadTex(final ResourceLocation location) {
        try (final InputStream stream = ConfigManager.getInputStream(location)) {
            final BufferedImage img = TextureUtil.func_177053_a(stream);
            if (img == null) {
                CLSLog.warn("Failed to read a texture from " + location + " - " + stream);
                return FontRendererSeparate.EMPTY_IMAGE;
            }
            this.textureData.put(location, img);
            return img;
        }
        catch (final FileNotFoundException e) {
            CLSLog.warn("loadTex(" + location + ") : " + e);
            return FontRendererSeparate.EMPTY_IMAGE;
        }
        catch (final IOException e2) {
            CLSLog.warn("loadTex(" + location + ") : " + e2);
            return FontRendererSeparate.EMPTY_IMAGE;
        }
    }
    
    protected void bindTexture(final ResourceLocation location) {
        if (this.textureLocations == null) {
            return;
        }
        Integer value = this.textureLocations.get(location);
        if (value == null) {
            final BufferedImage img = this.textureData.computeIfAbsent(location, this::loadTex);
            if (img == null || img == FontRendererSeparate.EMPTY_IMAGE) {
                CLSLog.warn("Non-cached texture: '" + location + "'");
                return;
            }
            final int next = GL11.glGenTextures();
            TextureUtil.func_110987_a(next, img);
            this.textureLocations.put(location, next);
            value = next;
        }
        GL11.glBindTexture(3553, (int)value);
    }
    
    protected IResource getResource(final ResourceLocation location) throws IOException {
        if ("config".equals(location.func_110624_b())) {
            final InputStream stream = ConfigManager.getInputStream(location);
            InputStream metaStream = null;
            try {
                metaStream = ConfigManager.getInputStream(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + ".mcmeta"));
            }
            catch (final IOException ex) {}
            return (IResource)new SimpleResource("cls config", location, stream, metaStream, Minecraft.func_71410_x().func_110438_M().field_110621_c);
        }
        return super.getResource(location);
    }
    
    public void destroy() {
        for (final Integer value : this.textureLocations.values()) {
            GL11.glDeleteTextures((int)value);
        }
        this.textureLocations.clear();
    }
    
    protected void setColor(final float r, final float g, final float b, final float a) {
        GL11.glColor4f(r, g, b, a);
    }
    
    protected void enableAlpha() {
        GL11.glEnable(6406);
    }
    
    protected void doDraw(final float width) {
        if (this.__cls__replaced__strikethrough || this.__cls__replaced__underline) {
            final Tessellator tess = Tessellator.func_178181_a();
            final BufferBuilder bb = tess.func_178180_c();
            GL11.glDisable(3553);
            bb.func_181668_a(7, DefaultVertexFormats.field_181705_e);
            if (this.__cls__replaced__strikethrough) {
                final int halfHeight = this.field_78288_b / 2;
                bb.func_181662_b((double)this.field_78295_j, (double)(this.field_78296_k + halfHeight), 0.0).func_181675_d();
                bb.func_181662_b((double)(this.field_78295_j + width), (double)(this.field_78296_k + halfHeight), 0.0).func_181675_d();
                bb.func_181662_b((double)(this.field_78295_j + width), (double)(this.field_78296_k + halfHeight - 1.0f), 0.0).func_181675_d();
                bb.func_181662_b((double)this.field_78295_j, (double)(this.field_78296_k + halfHeight - 1.0f), 0.0).func_181675_d();
            }
            if (this.__cls__replaced__underline) {
                bb.func_181662_b((double)(this.field_78295_j - 1.0f), (double)(this.field_78296_k + this.field_78288_b), 0.0).func_181675_d();
                bb.func_181662_b((double)(this.field_78295_j + width), (double)(this.field_78296_k + this.field_78288_b), 0.0).func_181675_d();
                bb.func_181662_b((double)(this.field_78295_j + width), (double)(this.field_78296_k + this.field_78288_b - 1.0f), 0.0).func_181675_d();
                bb.func_181662_b((double)(this.field_78295_j - 1.0f), (double)(this.field_78296_k + this.field_78288_b - 1.0f), 0.0).func_181675_d();
            }
            tess.func_78381_a();
            GL11.glEnable(3553);
        }
        this.field_78295_j += width;
    }
    
    static {
        EMPTY_IMAGE = new BufferedImage(1, 1, 5);
    }
}
