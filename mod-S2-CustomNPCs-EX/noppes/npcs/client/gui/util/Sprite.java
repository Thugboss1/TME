// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

public class Sprite
{
    private static final Sprite TEXTURE;
    private final float minU;
    private final float minV;
    private final float maxU;
    private final float maxV;
    
    public static Sprite full() {
        return Sprite.TEXTURE;
    }
    
    public static Sprite region(final int textureWidth, final int textureHeight, final int x, final int y, final int width, final int height) {
        return of(x / (float)textureWidth, y / (float)textureHeight, (x + width) / (float)textureWidth, (y + height) / (float)textureHeight);
    }
    
    public static Sprite of(final float minU, final float minV, final float maxU, final float maxV) {
        if (minU == 0.0f && minV == 0.0f && maxU == 1.0f && maxV == 1.0f) {
            return full();
        }
        return new Sprite(minU, minV, maxU, maxV);
    }
    
    private Sprite(final float minU, final float minV, final float maxU, final float maxV) {
        this.minU = minU;
        this.minV = minV;
        this.maxU = maxU;
        this.maxV = maxV;
    }
    
    public float getMinU() {
        return this.minU;
    }
    
    public float getMinV() {
        return this.minV;
    }
    
    public float getMaxU() {
        return this.maxU;
    }
    
    public float getMaxV() {
        return this.maxV;
    }
    
    public float getInterpolatedU(final float partial) {
        return RenderUtils.getInterpolated(this.getMinU(), this.getMaxU(), partial);
    }
    
    public float getInterpolatedV(final float partial) {
        return RenderUtils.getInterpolated(this.getMinV(), this.getMaxV(), partial);
    }
    
    static {
        TEXTURE = new Sprite(0.0f, 0.0f, 1.0f, 1.0f);
    }
}
