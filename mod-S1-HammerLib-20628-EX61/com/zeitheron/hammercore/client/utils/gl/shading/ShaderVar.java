// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.gl.shading;

import java.util.Objects;

public abstract class ShaderVar
{
    public boolean hasChanged;
    final String key;
    String value;
    VariableShaderProgram program;
    
    public ShaderVar(final String key) {
        this.key = key;
    }
    
    protected abstract String getCurrentValue();
    
    public void update() {
        final String nv = this.getCurrentValue();
        if (!Objects.equals(nv, this.value)) {
            this.value = nv;
            this.hasChanged = true;
        }
    }
    
    public String getValue() {
        return this.value;
    }
    
    void setProgram(final VariableShaderProgram program) {
        if (this.program != null) {
            throw new IllegalStateException(this + " is already assigned to shader program " + this.program);
        }
        this.program = program;
    }
    
    public VariableShaderProgram getProgram() {
        return this.program;
    }
    
    @Override
    public String toString() {
        return "ShaderVar{key='" + this.key + '\'' + ", program=" + this.program + '}';
    }
}
