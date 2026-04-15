// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

public class CustomTextureLocation implements ICustomTexture
{
    private int textureUnit;
    private nf location;
    private int variant;
    private cds texture;
    public static final int VARIANT_BASE = 0;
    public static final int VARIANT_NORMAL = 1;
    public static final int VARIANT_SPECULAR = 2;
    
    public CustomTextureLocation(final int textureUnit, final nf location, final int variant) {
        this.textureUnit = -1;
        this.variant = 0;
        this.textureUnit = textureUnit;
        this.location = location;
        this.variant = variant;
    }
    
    public cds getTexture() {
        if (this.texture == null) {
            final cdr textureManager = bib.z().N();
            this.texture = textureManager.b(this.location);
            if (this.texture == null) {
                this.texture = (cds)new cdm(this.location);
                textureManager.a(this.location, this.texture);
                this.texture = textureManager.b(this.location);
            }
        }
        return this.texture;
    }
    
    @Override
    public int getTextureId() {
        final cds tex = this.getTexture();
        if (this.variant != 0 && tex instanceof cdf) {
            final cdf at = (cdf)tex;
            final MultiTexID mtid = at.multiTex;
            if (mtid != null) {
                if (this.variant == 1) {
                    return mtid.norm;
                }
                if (this.variant == 2) {
                    return mtid.spec;
                }
            }
        }
        return tex.b();
    }
    
    @Override
    public int getTextureUnit() {
        return this.textureUnit;
    }
    
    @Override
    public void deleteTexture() {
    }
    
    @Override
    public String toString() {
        return "textureUnit: " + this.textureUnit + ", location: " + this.location + ", glTextureId: " + ((this.texture != null) ? Integer.valueOf(this.texture.b()) : "");
    }
}
