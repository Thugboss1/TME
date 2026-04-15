// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import org.lwjgl.util.Dimension;
import net.minecraft.client.renderer.GlStateManager;

public abstract class Icon
{
    public static Icon texture(final Texture texture) {
        return sprite(texture, Sprite.full());
    }
    
    public static Icon sprite(final Texture texture, final Sprite sprite) {
        return new Icon() {
            @Override
            public void draw(final int x, final int y, final int width, final int height) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                texture.bind();
                RenderUtils.drawTexturedRect((float)x, (float)y, (float)width, (float)height, sprite.getMinU(), sprite.getMinV(), sprite.getMaxU(), sprite.getMaxV());
            }
        };
    }
    
    public static Icon stretched(final Texture texture, final Sprite sprite, final Dimension dim, final Insets insets) {
        return new Icon() {
            @Override
            public void draw(final int x, final int y, final int width, final int height) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                texture.bind();
                RenderUtils.drawTexturedStretchedRect((float)x, (float)y, (float)width, (float)height, sprite, dim, insets);
            }
        };
    }
    
    public abstract void draw(final int p0, final int p1, final int p2, final int p3);
}
