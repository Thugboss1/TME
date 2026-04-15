// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import java.util.HashMap;
import java.util.Map;

public final class MultipartRenderingRegistry
{
    private static final IMultipartRender DEFAULT_RENDER;
    private static final Map<Class, IMultipartRender> renders;
    
    private MultipartRenderingRegistry() {
    }
    
    public static <T extends MultipartSignature> void bindSpecialMultipartRender(final Class<T> signature, final IMultipartRender<T> render) {
        MultipartRenderingRegistry.renders.put(signature, render);
    }
    
    public static <T extends MultipartSignature> IMultipartRender<T> getRender(final T signature) {
        final IMultipartRender<T> render = MultipartRenderingRegistry.renders.get(signature.getClass());
        return (render == null) ? MultipartRenderingRegistry.DEFAULT_RENDER : render;
    }
    
    static {
        DEFAULT_RENDER = new BlockStateMultipartRender();
        renders = new HashMap<Class, IMultipartRender>();
    }
}
