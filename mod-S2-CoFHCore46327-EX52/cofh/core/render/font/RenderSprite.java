// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.font;

import org.lwjgl.opengl.GL11;
import cofh.core.render.FontRendererCore;
import net.minecraft.util.ResourceLocation;

public class RenderSprite implements ICustomCharRenderer
{
    public final char underlyingCharacter;
    private final ResourceLocation textureSheet;
    private final float u;
    private final float v;
    private final float w;
    private final float h;
    private final float sw;
    private final float rw;
    private final int bw;
    
    public RenderSprite(final char underlyingCharacter, final ResourceLocation textureSheet, final float u, final float v, final float w, final float h) {
        this.underlyingCharacter = underlyingCharacter;
        this.textureSheet = textureSheet;
        this.u = u;
        this.v = v;
        this.w = w;
        this.h = h;
        this.sw = w / h * 7.99f;
        this.rw = w / h * 8.02f;
        this.bw = (int)Math.ceil(w / h * 8.0f - 2.0E-4f);
    }
    
    @Override
    public float renderChar(final char letter, final boolean italicFlag, final float x, final float y, final FontRendererCore fontRenderer) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        fontRenderer.bindTexture(this.textureSheet);
        final float italicOffset = italicFlag ? 1.0f : 0.0f;
        GL11.glBegin(5);
        GL11.glTexCoord2f(this.u / 256.0f, this.v / 256.0f);
        GL11.glVertex3f(x + italicOffset, y, 0.0f);
        GL11.glTexCoord2f(this.u / 256.0f, (this.v + this.h) / 256.0f);
        GL11.glVertex3f(x - italicOffset, y + 7.99f, 0.0f);
        GL11.glTexCoord2f((this.u + this.w) / 256.0f, this.v / 256.0f);
        GL11.glVertex3f(x + this.sw + italicOffset, y, 0.0f);
        GL11.glTexCoord2f((this.u + this.w) / 256.0f, (this.v + this.h) / 256.0f);
        GL11.glVertex3f(x + this.sw - italicOffset, y + 7.99f, 0.0f);
        GL11.glEnd();
        fontRenderer.resetColor();
        return this.rw;
    }
    
    @Override
    public int getCharWidth(final char letter, final FontRendererCore fontRenderer) {
        return this.bw;
    }
    
    public static char addRenderer(final char c, final ResourceLocation texture, final int u, final int v, final int w, final int h, final FontRendererCore fontRenderer) {
        final RenderSprite renderSprite = new RenderSprite(c, texture, (float)u, (float)v, (float)w, (float)h);
        fontRenderer.renderOverrides.put(c, (Object)renderSprite);
        return c;
    }
}
