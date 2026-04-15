// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.WeakHashMap;

public abstract class ClassCache<T>
{
    WeakHashMap<Class, T> values;
    
    public ClassCache() {
        this.values = new WeakHashMap<Class, T>();
    }
    
    public T getFromObject(final Object object) {
        if (object == null) {
            return this.nullObjectValue();
        }
        return this.getClass(object.getClass());
    }
    
    public T getClass(final Class clazz) {
        if (clazz == null) {
            return this.nullClassValue();
        }
        if (this.values.containsKey(clazz)) {
            return this.values.get(clazz);
        }
        final T t = this.calc(clazz);
        this.values.put(clazz, t);
        return t;
    }
    
    public void clear() {
        this.values.clear();
    }
    
    protected abstract T calc(final Class p0);
    
    protected T nullClassValue() {
        throw new NullPointerException();
    }
    
    protected T nullObjectValue() {
        throw new NullPointerException();
    }
}
