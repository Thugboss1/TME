// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render;

public enum DrawOrientation
{
    LEFT_TO_RIGHT {
        @Override
        public void draw(final TextureRegion texture, final int x, final int y, final float fraction) {
            texture.drawPartial(x, y, 0.0f, 0.0f, fraction, 1.0f);
        }
    }, 
    BOTTOM_TO_TOP {
        @Override
        public void draw(final TextureRegion texture, final int x, final int y, final float fraction) {
            texture.drawPartial(x, y, 0.0f, 1.0f - fraction, 1.0f, 1.0f);
        }
    }, 
    RIGHT_TO_LEFT {
        @Override
        public void draw(final TextureRegion texture, final int x, final int y, final float fraction) {
            texture.drawPartial(x, y, 1.0f - fraction, 0.0f, 1.0f, 1.0f);
        }
    }, 
    TOP_TO_BOTTOM {
        @Override
        public void draw(final TextureRegion texture, final int x, final int y, final float fraction) {
            texture.drawPartial(x, y, 0.0f, 0.0f, 1.0f, fraction);
        }
    };
    
    public abstract void draw(final TextureRegion p0, final int p1, final int p2, final float p3);
}
