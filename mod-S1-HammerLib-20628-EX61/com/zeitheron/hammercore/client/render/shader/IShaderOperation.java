// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader;

public interface IShaderOperation
{
    boolean load(final ShaderProgram p0);
    
    void operate(final ShaderProgram p0);
    
    int operationID();
}
