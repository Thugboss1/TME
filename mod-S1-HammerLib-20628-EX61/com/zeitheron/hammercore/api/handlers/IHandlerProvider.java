// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.handlers;

import net.minecraft.util.EnumFacing;

public interface IHandlerProvider
{
     <T extends ITileHandler> T getHandler(final EnumFacing p0, final Class<T> p1, final Object... p2);
    
     <T extends ITileHandler> boolean hasHandler(final EnumFacing p0, final Class<T> p1, final Object... p2);
}
