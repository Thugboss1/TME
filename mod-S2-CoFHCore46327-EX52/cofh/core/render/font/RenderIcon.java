// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.font;

import cofh.core.util.helpers.RenderHelper;
import org.lwjgl.opengl.GL11;
import cofh.core.render.FontRendererCore;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class RenderIcon implements ICustomCharRenderer
{
    public final char underlyingCharacter;
    private final TextureAtlasSprite icon;
    
    public RenderIcon(final char underlyingCharacter, final TextureAtlasSprite icon) {
        this.underlyingCharacter = underlyingCharacter;
        this.icon = icon;
    }
    
    @Override
    public float renderChar(final char letter, final boolean italicFlag, final float x, final float y, final FontRendererCore fontRenderer) {
        if (this.icon == null) {
            return 0.0f;
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.setBlockTextureSheet();
        final float u = this.icon.func_94209_e();
        final float v = this.icon.func_94206_g();
        final float w = this.icon.func_94212_f() - u;
        final float h = this.icon.func_94210_h() - v;
        final float rw = w / h * 8.02f;
        final float italicOffset = italicFlag ? 1.0f : 0.0f;
        GL11.glBegin(5);
        GL11.glTexCoord2f(u, v);
        GL11.glVertex3f(x + italicOffset, y, 0.0f);
        GL11.glTexCoord2f(u, v + h);
        GL11.glVertex3f(x - italicOffset, y + 7.99f, 0.0f);
        GL11.glTexCoord2f(u + w, v);
        GL11.glVertex3f(x + w / h * 7.99f + italicOffset, y, 0.0f);
        GL11.glTexCoord2f(u + w, v + h);
        GL11.glVertex3f(x + w / h * 7.99f - italicOffset, y + 7.99f, 0.0f);
        GL11.glEnd();
        fontRenderer.resetColor();
        return rw;
    }
    
    @Override
    public int getCharWidth(final char letter, final FontRendererCore fontRenderer) {
        if (this.icon == null) {
            return 0;
        }
        final float w = this.icon.func_94212_f() - this.icon.func_94209_e();
        final float h = this.icon.func_94210_h() - this.icon.func_94206_g();
        return (int)Math.ceil(w / h * 8.0f - 2.0E-4f);
    }
    
    public static void addRenderer(final char c, final TextureAtlasSprite icon, final FontRendererCore fontRenderer) {
        fontRenderer.renderOverrides.put(c, (Object)new RenderIcon(c, icon));
    }
}
