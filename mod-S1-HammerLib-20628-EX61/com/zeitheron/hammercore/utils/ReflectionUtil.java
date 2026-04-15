// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import javax.annotation.Nullable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class ReflectionUtil
{
    private static Field modifiersField;
    private static Object reflectionFactory;
    private static Method newFieldAccessor;
    private static Method fieldAccessorSet;
    
    public static boolean setStaticFinalField(final Class<?> cls, final String var, final Object val) {
        try {
            return setStaticFinalField(cls.getDeclaredField(var), val);
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return false;
        }
    }
    
    public static boolean setStaticFinalField(final Field f, final Object val) {
        try {
            return Modifier.isStatic(f.getModifiers()) && setFinalField(f, null, val);
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return false;
        }
    }
    
    public static boolean setFinalField(final Field f, @Nullable final Object instance, final Object thing) throws ReflectiveOperationException {
        if (f == null) {
            return false;
        }
        if (Modifier.isFinal(f.getModifiers())) {
            makeWritable(f);
            final Object fieldAccessor = ReflectionUtil.newFieldAccessor.invoke(ReflectionUtil.reflectionFactory, f, false);
            ReflectionUtil.fieldAccessorSet.invoke(fieldAccessor, instance, thing);
            return true;
        }
        f.set(instance, thing);
        return true;
    }
    
    private static Field makeWritable(final Field f) throws ReflectiveOperationException {
        f.setAccessible(true);
        if (ReflectionUtil.modifiersField == null) {
            final Method getReflectionFactory = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("getReflectionFactory", (Class<?>[])new Class[0]);
            ReflectionUtil.reflectionFactory = getReflectionFactory.invoke(null, new Object[0]);
            ReflectionUtil.newFieldAccessor = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("newFieldAccessor", Field.class, Boolean.TYPE);
            ReflectionUtil.fieldAccessorSet = Class.forName("sun.reflect.FieldAccessor").getDeclaredMethod("set", Object.class, Object.class);
            (ReflectionUtil.modifiersField = Field.class.getDeclaredField("modifiers")).setAccessible(true);
        }
        ReflectionUtil.modifiersField.setInt(f, f.getModifiers() & 0xFFFFFFEF);
        return f;
    }
    
    public static Object getValue(final Object object, final Class<?> type) {
        final Field field = getField(object.getClass(), type);
        if (field == null) {
            return null;
        }
        try {
            return field.get(object);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Field getField(final Class<?> clazz, final Class<?> type) {
        Field ret = null;
        for (final Field field : clazz.getDeclaredFields()) {
            if (type.isAssignableFrom(field.getType())) {
                if (ret != null) {
                    return null;
                }
                field.setAccessible(true);
                ret = field;
            }
        }
        return ret;
    }
    
    public static Field getFieldByValue(final Class<?> clazz, final Object instance, final Object value) {
        for (final Field field : clazz.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && field.getType().isAssignableFrom(value.getClass())) {
                field.setAccessible(true);
                try {
                    if (field.get(instance) == value) {
                        return field;
                    }
                }
                catch (final IllegalAccessException e) {}
            }
        }
        return null;
    }
    
    public static Field getField(final Class<?> clazz, final String name) {
        Field ret = null;
        for (final Field field : clazz.getDeclaredFields()) {
            if (name.equals(field.getName())) {
                if (ret != null) {
                    return null;
                }
                field.setAccessible(true);
                ret = field;
            }
        }
        return ret;
    }
    
    public static Class<?> getCaller() {
        try {
            return Class.forName(Thread.currentThread().getStackTrace()[1].getClassName());
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
}
