// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.render;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.HashMap;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Map;
import java.util.Stack;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import java.util.concurrent.locks.ReentrantLock;

public class ChamRenderManager
{
    private final ReentrantLock lock;
    private WorldVertexBufferUploader vboUploader;
    private Stack<ChamRender> freeRenderers;
    private Map<BufferBuilder, ChamRender> renderers;
    public static final ChamRenderManager instance;
    
    public ChamRenderManager() {
        this.vboUploader = new WorldVertexBufferUploader();
        this.freeRenderers = new Stack<ChamRender>();
        this.renderers = new HashMap<BufferBuilder, ChamRender>();
        this.lock = new ReentrantLock();
    }
    
    public ChamRender getRenderer(final BufferBuilder buffer) {
        this.lock.lock();
        try {
            if (buffer != null && this.renderers.containsKey(buffer)) {
                return this.renderers.get(buffer);
            }
            if (this.freeRenderers.empty()) {
                this.freeRenderers.push(new ChamRender());
            }
            final ChamRender renderer = this.freeRenderers.pop();
            renderer.setVertexBuffer(buffer);
            if (buffer != null) {
                this.renderers.put(buffer, renderer);
            }
            return renderer;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public void releaseRenderer(final ChamRender renderer) {
        this.lock.lock();
        try {
            if (renderer.getVertexBuffer() != null) {
                this.renderers.remove(renderer.getVertexBuffer());
            }
            renderer.setVertexBuffer(null);
            this.freeRenderers.push(renderer);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public ChamRender startDrawing(final BufferBuilder buffer) {
        return this.startDrawing(buffer, DefaultVertexFormats.field_176599_b);
    }
    
    public ChamRender startDrawing(final BufferBuilder buffer, final VertexFormat format) {
        final ChamRender renderer = this.getRenderer(buffer);
        try {
            buffer.func_181668_a(7, format);
        }
        catch (final IllegalStateException ex) {}
        return renderer;
    }
    
    public void finishDrawing(final ChamRender renderer) {
        this.lock.lock();
        try {
            final BufferBuilder worldRenderer = renderer.getVertexBuffer();
            if (worldRenderer == null) {
                return;
            }
            try {
                worldRenderer.func_178977_d();
                this.vboUploader.func_181679_a(worldRenderer);
            }
            catch (final IllegalStateException ex) {}
            renderer.setVertexBuffer(null);
            this.renderers.remove(worldRenderer);
            this.freeRenderers.push(renderer);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    static {
        instance = new ChamRenderManager();
    }
}
