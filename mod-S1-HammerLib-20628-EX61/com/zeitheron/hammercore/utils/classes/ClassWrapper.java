// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.classes;

import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class ClassWrapper
{
    public final Class<?> clazz;
    
    public ClassWrapper(final Class<?> cls) {
        this.clazz = cls;
    }
    
    public FieldWrapper findField(final String name) {
        try {
            return new FieldWrapper(this.getInstance(), this.clazz.getDeclaredField(name));
        }
        catch (final NoSuchFieldException | SecurityException e) {
            return new FieldWrapper(null, null);
        }
    }
    
    public MethodWrapper findMethod(final String name, final Class... classes) {
        try {
            return new MethodWrapper(this.getInstance(), this.clazz.getDeclaredMethod(name, (Class<?>[])classes));
        }
        catch (final NoSuchMethodException | SecurityException e) {
            return new MethodWrapper(null, null);
        }
    }
    
    public Object getInstance() {
        return null;
    }
    
    public static ClassWrapper create(final String cls) {
        try {
            return new ClassWrapper(Class.forName(cls));
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static ClassWrapper create(final Object inst) {
        return new InstanceWrapper(inst);
    }
    
    public static String getCallerClassName() {
        final StackTraceElement[] stElements = Thread.currentThread().getStackTrace();
        for (int i = 1; i < stElements.length; ++i) {
            final StackTraceElement ste = stElements[i];
            if (!ste.getClassName().equals(ClassWrapper.class.getName()) && ste.getClassName().indexOf("java.lang.Thread") != 0) {
                return ste.getClassName();
            }
        }
        return null;
    }
    
    public static Class<?> getCallerClass() {
        final StackTraceElement[] stElements = Thread.currentThread().getStackTrace();
        for (int i = 1; i < stElements.length; ++i) {
            final StackTraceElement ste = stElements[i];
            if (!ste.getClassName().equals(ClassWrapper.class.getName()) && ste.getClassName().indexOf("java.lang.Thread") != 0) {
                try {
                    return Class.forName(ste.getClassName());
                }
                catch (final ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
}
