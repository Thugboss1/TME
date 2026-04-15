// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

public class CustomTexture implements ICustomTexture
{
    private int textureUnit;
    private String path;
    private cds texture;
    
    public CustomTexture(final int textureUnit, final String path, final cds texture) {
        this.textureUnit = -1;
        this.path = null;
        this.texture = null;
        this.textureUnit = textureUnit;
        this.path = path;
        this.texture = texture;
    }
    
    @Override
    public int getTextureUnit() {
        return this.textureUnit;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public cds getTexture() {
        return this.texture;
    }
    
    @Override
    public int getTextureId() {
        return this.texture.b();
    }
    
    @Override
    public void deleteTexture() {
        cdt.a(this.texture.b());
    }
    
    @Override
    public String toString() {
        return "textureUnit: " + this.textureUnit + ", path: " + this.path + ", glTextureId: " + this.getTextureId();
    }
}
