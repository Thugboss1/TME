// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader;

import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import java.util.HashMap;

public class ShaderRenderTimeOperation implements IShaderOperation
{
    public static final int operationID;
    private final HashMap<ShaderProgram, Float> shaderRenderTimeCache;
    
    public ShaderRenderTimeOperation() {
        this.shaderRenderTimeCache = new HashMap<ShaderProgram, Float>();
    }
    
    @Override
    public boolean load(final ShaderProgram program) {
        return true;
    }
    
    @Override
    public void operate(final ShaderProgram program) {
        final float renderTime = (float)Minecraft.func_71386_F();
        if (renderTime != this.shaderRenderTimeCache.get(program)) {
            final int location = program.getAttribLoc("time");
            ARBShaderObjects.glUniform1fARB(location, renderTime);
            this.shaderRenderTimeCache.put(program, renderTime);
        }
    }
    
    @Override
    public int operationID() {
        return ShaderRenderTimeOperation.operationID;
    }
    
    static {
        operationID = HCShaderPipeline.registerOperation();
    }
}
