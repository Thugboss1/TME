// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.shader;

public interface IShaderProgram
{
    IShaderProgram use();
    
     <T> IShaderProgram setUniform(final Uniform<T, ?> p0, final T p1);
    
    public interface Source
    {
        Source withShader(final IShader p0);
        
         <T> Uniform<T, ?> getUniform(final UniformType<T, ?> p0, final String p1);
        
        IShaderProgram compile();
    }
}
