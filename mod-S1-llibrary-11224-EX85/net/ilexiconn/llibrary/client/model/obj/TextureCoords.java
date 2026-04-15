// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.obj;

import java.util.Locale;
import org.lwjgl.util.vector.Vector2f;

public class TextureCoords
{
    private Vector2f uvCoords;
    private int index;
    
    public TextureCoords(final float u, final float v) {
        this(new Vector2f(u, v));
    }
    
    public TextureCoords(final Vector2f uvCoords) {
        this.uvCoords = uvCoords;
    }
    
    public void register(final OBJModel model) {
        this.index = model.getUVIndex();
    }
    
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public String toString() {
        return "vt " + String.format(Locale.US, "%.6f", this.uvCoords.x) + " " + String.format(Locale.US, "%.6f", this.uvCoords.y);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof TextureCoords) {
            final TextureCoords uv = (TextureCoords)obj;
            return uv.uvCoords.x == this.uvCoords.x && uv.uvCoords.y == this.uvCoords.y;
        }
        return false;
    }
}
