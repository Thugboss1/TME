// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.error;

public class NoDefaultConstructorsExceptions extends Error
{
    private static final long serialVersionUID = -8838018343092284626L;
    
    public NoDefaultConstructorsExceptions(final Class<?> cls) {
        super("No default constructors found for class " + cls.getName());
    }
    
    public NoDefaultConstructorsExceptions(final Class<?> cls, final Throwable err) {
        super("No default constructors found for class " + cls.getName(), err);
    }
}
