// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.witty;

import net.minecraft.client.resources.I18n;

public interface IWittyComment
{
    String get();
    
    default IWittyComment ofStatic(final String text) {
        return () -> text;
    }
    
    default IWittyComment translated(final String text, final Object... parameters) {
        return () -> I18n.func_135052_a(text, parameters);
    }
    
    default IWittyComment delayed(final long ms, final String... lines) {
        final long frs = ms * lines.length;
        return () -> lines[(int)(System.currentTimeMillis() % frs / ms)];
    }
}
