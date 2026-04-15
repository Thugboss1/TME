// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.shader;

import org.lwjgl.opengl.GL20;
import javax.annotation.Nullable;

public class Uniform<T, C>
{
    private final UniformType<T, C> type;
    private final String name;
    @Nullable
    private final C context;
    
    public Uniform(final UniformType<T, C> type, final String name) {
        this.type = type;
        this.name = name;
        this.context = type.generateContext();
    }
    
    public UniformType<T, C> getType() {
        return this.type;
    }
    
    public int computeLocation(final int programId) {
        return GL20.glGetUniformLocation(programId, (CharSequence)this.name);
    }
    
    @Nullable
    public C getContext() {
        return this.context;
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Uniform && this.name.equals(((Uniform)obj).name);
    }
}
