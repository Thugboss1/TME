// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.config;

import java.util.Arrays;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.FontMetrics;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.util.Locale;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.awt.GraphicsEnvironment;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import noppes.npcs.util.LRUHashMap;
import java.util.ArrayList;
import java.awt.Graphics2D;
import java.util.Map;
import java.util.LinkedHashMap;
import java.awt.Font;
import java.util.List;

public class TrueTypeFont
{
    private static final int MaxWidth = 512;
    private static final List<Font> allFonts;
    private List<Font> usedFonts;
    private LinkedHashMap<String, GlyphCache> textcache;
    private Map<Character, Glyph> glyphcache;
    private List<TextureCache> textures;
    private Font font;
    private int lineHeight;
    private Graphics2D globalG;
    public float scale;
    private int specialChar;
    
    public TrueTypeFont(final Font font, final float scale) {
        this.usedFonts = new ArrayList<Font>();
        this.textcache = new LRUHashMap<String, GlyphCache>(100);
        this.glyphcache = new HashMap<Character, Glyph>();
        this.textures = new ArrayList<TextureCache>();
        this.lineHeight = 1;
        this.globalG = (Graphics2D)new BufferedImage(1, 1, 2).getGraphics();
        this.scale = 1.0f;
        this.specialChar = 167;
        this.font = font;
        this.scale = scale;
        this.globalG.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        this.lineHeight = this.globalG.getFontMetrics(font).getHeight();
    }
    
    public TrueTypeFont(final ResourceLocation resource, final int fontSize, final float scale) throws IOException, FontFormatException {
        this.usedFonts = new ArrayList<Font>();
        this.textcache = new LRUHashMap<String, GlyphCache>(100);
        this.glyphcache = new HashMap<Character, Glyph>();
        this.textures = new ArrayList<TextureCache>();
        this.lineHeight = 1;
        this.globalG = (Graphics2D)new BufferedImage(1, 1, 2).getGraphics();
        this.scale = 1.0f;
        this.specialChar = 167;
        final InputStream stream = Minecraft.func_71410_x().func_110442_L().func_110536_a(resource).func_110527_b();
        final GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        final Font font = Font.createFont(0, stream);
        ge.registerFont(font);
        this.font = font.deriveFont(0, (float)fontSize);
        this.scale = scale;
        this.globalG.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        this.lineHeight = this.globalG.getFontMetrics(font).getHeight();
    }
    
    public void setSpecial(final char c) {
        this.specialChar = c;
    }
    
    public void draw(final String text, final float x, final float y, final int color) {
        final GlyphCache cache = this.getOrCreateCache(text);
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(x, y, 0.0f);
        GlStateManager.func_179152_a(this.scale, this.scale, 1.0f);
        float i = 0.0f;
        for (final Glyph gl : cache.glyphs) {
            if (gl.type != GlyphType.NORMAL) {
                if (gl.type == GlyphType.RESET) {
                    GlStateManager.func_179131_c(r, g, b, 1.0f);
                }
                else {
                    if (gl.type != GlyphType.COLOR) {
                        continue;
                    }
                    GlStateManager.func_179131_c((gl.color >> 16 & 0xFF) / 255.0f, (gl.color >> 8 & 0xFF) / 255.0f, (gl.color & 0xFF) / 255.0f, 1.0f);
                }
            }
            else {
                GlStateManager.func_179144_i(gl.texture);
                this.drawTexturedModalRect(i, 0.0f, gl.x * this.textureScale(), gl.y * this.textureScale(), gl.width * this.textureScale(), gl.height * this.textureScale());
                i += gl.width * this.textureScale();
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private GlyphCache getOrCreateCache(final String text) {
        GlyphCache cache = this.textcache.get(text);
        if (cache != null) {
            return cache;
        }
        cache = new GlyphCache();
        for (int i = 0; i < text.length(); ++i) {
            final char c = text.charAt(i);
            if (c == this.specialChar && i + 1 < text.length()) {
                final char next = text.toLowerCase(Locale.ENGLISH).charAt(i + 1);
                final int index = "0123456789abcdefklmnor".indexOf(next);
                if (index >= 0) {
                    final Glyph g = new Glyph();
                    if (index < 16) {
                        g.type = GlyphType.COLOR;
                        g.color = Minecraft.func_71410_x().field_71466_p.func_175064_b(next);
                    }
                    else if (index == 16) {
                        g.type = GlyphType.RANDOM;
                    }
                    else if (index == 17) {
                        g.type = GlyphType.BOLD;
                    }
                    else if (index == 18) {
                        g.type = GlyphType.STRIKETHROUGH;
                    }
                    else if (index == 19) {
                        g.type = GlyphType.UNDERLINE;
                    }
                    else if (index == 20) {
                        g.type = GlyphType.ITALIC;
                    }
                    else {
                        g.type = GlyphType.RESET;
                    }
                    cache.glyphs.add(g);
                    ++i;
                    continue;
                }
            }
            final Glyph g2 = this.getOrCreateGlyph(c);
            cache.glyphs.add(g2);
            final GlyphCache glyphCache = cache;
            glyphCache.width += g2.width;
            cache.height = Math.max(cache.height, g2.height);
        }
        this.textcache.put(text, cache);
        return cache;
    }
    
    private Glyph getOrCreateGlyph(final char c) {
        Glyph g = this.glyphcache.get(c);
        if (g != null) {
            return g;
        }
        TextureCache cache = this.getCurrentTexture();
        final Font font = this.getFontForChar(c);
        final FontMetrics metrics = this.globalG.getFontMetrics(font);
        g = new Glyph();
        g.width = Math.max(metrics.charWidth(c), 1);
        g.height = Math.max(metrics.getHeight(), 1);
        if (cache.x + g.width >= 512) {
            cache.x = 0;
            final TextureCache textureCache = cache;
            textureCache.y += this.lineHeight + 1;
            if (cache.y >= 512) {
                cache.full = true;
                cache = this.getCurrentTexture();
            }
        }
        g.x = cache.x;
        g.y = cache.y;
        final TextureCache textureCache2 = cache;
        textureCache2.x += g.width + 3;
        this.lineHeight = Math.max(this.lineHeight, g.height);
        cache.g.setFont(font);
        cache.g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        cache.g.drawString(c + "", g.x, g.y + metrics.getAscent());
        g.texture = cache.textureId;
        TextureUtil.func_110987_a(cache.textureId, cache.bufferedImage);
        this.glyphcache.put(c, g);
        return g;
    }
    
    private TextureCache getCurrentTexture() {
        TextureCache cache = null;
        for (final TextureCache t : this.textures) {
            if (!t.full) {
                cache = t;
                break;
            }
        }
        if (cache == null) {
            this.textures.add(cache = new TextureCache());
        }
        return cache;
    }
    
    public void drawCentered(final String text, final float x, final float y, final int color) {
        this.draw(text, x - this.width(text) / 2.0f, y, color);
    }
    
    private Font getFontForChar(final char c) {
        if (this.font.canDisplay(c)) {
            return this.font;
        }
        for (final Font f : this.usedFonts) {
            if (f.canDisplay(c)) {
                return f;
            }
        }
        final Font fa = new Font("Arial Unicode MS", 0, this.font.getSize());
        if (fa.canDisplay(c)) {
            return fa;
        }
        for (Font f2 : TrueTypeFont.allFonts) {
            if (f2.canDisplay(c)) {
                this.usedFonts.add(f2 = f2.deriveFont(0, (float)this.font.getSize()));
                return f2;
            }
        }
        return this.font;
    }
    
    public void drawTexturedModalRect(final float x, final float y, final float textureX, final float textureY, final float width, final float height) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final int zLevel = 0;
        final BufferBuilder tessellator = Tessellator.func_178181_a().func_178180_c();
        tessellator.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_78914_f();
        tessellator.func_181662_b((double)x, (double)(y + height), (double)zLevel).func_187315_a((double)(textureX * f), (double)((textureY + height) * f2)).func_181675_d();
        tessellator.func_181662_b((double)(x + width), (double)(y + height), (double)zLevel).func_187315_a((double)((textureX + width) * f), (double)((textureY + height) * f2)).func_181675_d();
        tessellator.func_181662_b((double)(x + width), (double)y, (double)zLevel).func_187315_a((double)((textureX + width) * f), (double)(textureY * f2)).func_181675_d();
        tessellator.func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a((double)(textureX * f), (double)(textureY * f2)).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public int width(final String text) {
        final GlyphCache cache = this.getOrCreateCache(text);
        return (int)(cache.width * this.scale * this.textureScale());
    }
    
    public int height(final String text) {
        if (text == null || text.trim().isEmpty()) {
            return (int)(this.lineHeight * this.scale * this.textureScale());
        }
        final GlyphCache cache = this.getOrCreateCache(text);
        return Math.max(1, (int)(cache.height * this.scale * this.textureScale()));
    }
    
    private float textureScale() {
        return 0.5f;
    }
    
    public void dispose() {
        for (final TextureCache cache : this.textures) {
            GlStateManager.func_179150_h(cache.textureId);
        }
        this.textcache.clear();
    }
    
    public String getFontName() {
        return this.font.getFontName();
    }
    
    static {
        allFonts = Arrays.asList(GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts());
    }
    
    enum GlyphType
    {
        NORMAL, 
        COLOR, 
        RANDOM, 
        BOLD, 
        STRIKETHROUGH, 
        UNDERLINE, 
        ITALIC, 
        RESET, 
        OTHER;
    }
    
    class TextureCache
    {
        int x;
        int y;
        int textureId;
        BufferedImage bufferedImage;
        Graphics2D g;
        boolean full;
        
        TextureCache() {
            this.textureId = GlStateManager.func_179146_y();
            this.bufferedImage = new BufferedImage(512, 512, 2);
            this.g = (Graphics2D)this.bufferedImage.getGraphics();
        }
    }
    
    class Glyph
    {
        GlyphType type;
        int color;
        int x;
        int y;
        int height;
        int width;
        int texture;
        
        Glyph() {
            this.type = GlyphType.NORMAL;
            this.color = -1;
        }
    }
    
    class GlyphCache
    {
        public int width;
        public int height;
        List<Glyph> glyphs;
        
        GlyphCache() {
            this.glyphs = new ArrayList<Glyph>();
        }
    }
}
