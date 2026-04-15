// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting;

import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.client.utils.gl.shading.ShaderVar;

public class ShaderLightingVariable extends ShaderVar
{
    private int blockLimit;
    private final String lightStructName;
    
    public ShaderLightingVariable(final String key) {
        this(key, "Light");
    }
    
    public ShaderLightingVariable(final String key, final String lightStructName) {
        super(key);
        this.lightStructName = lightStructName;
        RenderUtil.glTaskAsync(() -> {
            final int blockLimit = GL11.glGetInteger(35376) / 8 / 4;
            this.blockLimit = blockLimit;
            return Integer.valueOf(blockLimit);
        });
    }
    
    @Override
    protected String getCurrentValue() {
        final int lightCount = ColoredLightManager.UNIFORM_LIGHT_COUNT.getAsInt();
        final String layoutTemplate = "layout(std140) uniform lightBuffer%s\n{\n  " + this.lightStructName + " lights%s[2048];\n};\n\n";
        final String methodHeader = this.lightStructName + " getLight(int idx)\n{";
        final int blocks = (int)Math.ceil(lightCount / (float)this.blockLimit);
        final StringBuilder gen = new StringBuilder();
        for (int i = 0; i < blocks; ++i) {
            final String s = Integer.toString(i);
            gen.append(String.format(layoutTemplate, s, s));
        }
        gen.append("\n" + methodHeader);
        for (int i = 0; i < blocks; ++i) {
            final int start = this.blockLimit * i;
            final int end = Math.min(lightCount, this.blockLimit * (i + 1));
            gen.append("\n  " + ((i > 0) ? "else " : "") + "if(idx >= " + start + " && idx < " + end + ") return lights" + i + "[idx - " + start + "];");
        }
        gen.append("\n  return lights0[0];");
        gen.append("\n}");
        return gen.toString();
    }
}
