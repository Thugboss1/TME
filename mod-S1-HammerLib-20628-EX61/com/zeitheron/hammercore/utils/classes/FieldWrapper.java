// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.classes;

import java.lang.reflect.Field;

public class FieldWrapper<T>
{
    private Object inst;
    private Field field;
    
    public FieldWrapper(final Object inst, final Field field) {
        if (field != null) {
            field.setAccessible(true);
        }
        this.inst = inst;
        this.field = field;
    }
    
    public T get() {
        if (this.field != null) {
            try {
                return (T)this.field.get(this.inst);
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }
    
    public void set(final T t) {
        if (this.field != null) {
            try {
                this.field.set(this.inst, t);
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
