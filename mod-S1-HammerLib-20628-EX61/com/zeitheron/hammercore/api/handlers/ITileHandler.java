// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.handlers;

import com.zeitheron.hammercore.utils.WorldUtil;

public interface ITileHandler
{
    default <T extends ITileHandler> T get(final Class<T> handler) {
        return WorldUtil.cast(this, handler);
    }
}
