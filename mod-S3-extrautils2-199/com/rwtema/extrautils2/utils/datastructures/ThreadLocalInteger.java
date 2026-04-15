// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

public class ThreadLocalInteger extends ThreadLocal<Integer>
{
    final Integer _default;
    
    public ThreadLocalInteger(final int _default) {
        this._default = _default;
    }
    
    @Override
    protected Integer initialValue() {
        return this._default;
    }
}
