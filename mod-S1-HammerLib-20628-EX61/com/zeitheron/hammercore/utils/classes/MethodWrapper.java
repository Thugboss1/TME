// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.classes;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MethodWrapper
{
    private Object inst;
    private Method meth;
    
    public MethodWrapper(final Object inst, final Method meth) {
        if (meth != null) {
            meth.setAccessible(true);
        }
        this.inst = inst;
        this.meth = meth;
    }
    
    public Object call(final Object... params) {
        if (this.meth != null) {
            try {
                return this.meth.invoke(this.inst, params);
            }
            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                return e;
            }
        }
        return null;
    }
}
