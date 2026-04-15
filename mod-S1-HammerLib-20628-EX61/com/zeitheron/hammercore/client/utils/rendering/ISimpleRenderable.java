// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.rendering;

import javax.annotation.Nullable;
import java.util.Map;

public interface ISimpleRenderable
{
    void render(@Nullable final Map<String, Object> p0);
    
    default ISimpleRenderable withSurprocessor(final ISimpleRenderable pre, final ISimpleRenderable post) {
        return props -> {
            pre.render(props);
            this.render(props);
            post.render(props);
        };
    }
    
    default ISimpleRenderable withPreprocessor(final ISimpleRenderable pre) {
        return props -> {
            pre.render(props);
            this.render(props);
        };
    }
    
    default ISimpleRenderable withPostprocessor(final ISimpleRenderable post) {
        return props -> {
            this.render(props);
            post.render(props);
        };
    }
}
