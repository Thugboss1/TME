// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

@FunctionalInterface
public interface IReloadHandler
{
    boolean onReload(final ServerReloadEvent p0) throws Exception;
}
