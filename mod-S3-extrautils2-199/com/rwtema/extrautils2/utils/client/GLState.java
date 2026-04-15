// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.client;

import net.minecraft.client.renderer.GlStateManager;
import java.util.LinkedList;

public abstract class GLState<T>
{
    static final transient LinkedList<GLState<?>> toReset;
    private final T value;
    private T oldValue;
    
    public GLState(final T value) {
        this.value = value;
    }
    
    public static void resetStateQuads() {
        if (!GLState.toReset.isEmpty()) {
            synchronized (GLState.toReset) {
                GLState<?> poll;
                while ((poll = GLState.toReset.poll()) != null) {
                    poll.reset();
                }
            }
        }
    }
    
    public void setValue() {
        this.oldValue = this.getCachedState();
        if (!this.value.equals(this.oldValue)) {
            synchronized (GLState.toReset) {
                GLState.toReset.addFirst(this);
            }
        }
        this.setGLState(this.value);
    }
    
    public void reset() {
        this.setGLState(this.oldValue);
    }
    
    public abstract T getCachedState();
    
    public abstract void setGLState(final T p0);
    
    static {
        toReset = new LinkedList<GLState<?>>();
    }
    
    public static class DepthState extends GLState<Boolean>
    {
        public DepthState(final boolean value) {
            super(value);
        }
        
        @Override
        public Boolean getCachedState() {
            return GlStateManager.field_179154_f.field_179050_b;
        }
        
        @Override
        public void setGLState(final Boolean value) {
            GlStateManager.func_179132_a((boolean)value);
        }
    }
}
