// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

public class ThreadLocalBoolean extends ThreadLocal<Boolean>
{
    public final Boolean _default;
    
    public ThreadLocalBoolean(final boolean aDefault) {
        this._default = aDefault;
    }
    
    @Override
    protected Boolean initialValue() {
        return this._default;
    }
}
