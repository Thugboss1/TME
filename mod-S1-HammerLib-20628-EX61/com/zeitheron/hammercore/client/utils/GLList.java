// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import javax.annotation.Nullable;
import java.util.Map;
import com.zeitheron.hammercore.client.utils.rendering.ISimpleRenderable;
import org.lwjgl.opengl.GL11;

public class GLList
{
    public final int list;
    
    public GLList() {
        this.list = RenderUtil.glTask(() -> GL11.glGenLists(2));
    }
    
    public void start() {
        GL11.glNewList(this.list, 4864);
    }
    
    public void end() {
        GL11.glEndList();
    }
    
    public void render() {
        GL11.glCallList(this.list);
    }
    
    public void delete() {
        RenderUtil.glTask(() -> GL11.glDeleteLists(this.list, 2));
    }
    
    public void store(final ISimpleRenderable renderable, @Nullable final Map<String, Object> properties) {
        RenderUtil.glTask(() -> {
            this.start();
            renderable.render(properties);
            this.end();
        });
    }
}
