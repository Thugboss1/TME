// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.shader;

public enum ShaderType
{
    VERTEX(35633), 
    FRAGMENT(35632);
    
    private final int glConstant;
    
    private ShaderType(final int glConstant) {
        this.glConstant = glConstant;
    }
    
    public int getGlConstant() {
        return this.glConstant;
    }
}
