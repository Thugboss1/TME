// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import javax.annotation.Nullable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

@Deprecated
public class FinalFieldHelper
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
        if (Modifier.isFinal(f.getModifiers())) {
            makeWritable(f);
            final Object fieldAccessor = FinalFieldHelper.newFieldAccessor.invoke(FinalFieldHelper.reflectionFactory, f, false);
            FinalFieldHelper.fieldAccessorSet.invoke(fieldAccessor, instance, thing);
            return true;
        }
        return false;
    }
    
    private static Field makeWritable(final Field f) throws ReflectiveOperationException {
        f.setAccessible(true);
        if (FinalFieldHelper.modifiersField == null) {
            final Method getReflectionFactory = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("getReflectionFactory", (Class<?>[])new Class[0]);
            FinalFieldHelper.reflectionFactory = getReflectionFactory.invoke(null, new Object[0]);
            FinalFieldHelper.newFieldAccessor = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("newFieldAccessor", Field.class, Boolean.TYPE);
            FinalFieldHelper.fieldAccessorSet = Class.forName("sun.reflect.FieldAccessor").getDeclaredMethod("set", Object.class, Object.class);
            (FinalFieldHelper.modifiersField = Field.class.getDeclaredField("modifiers")).setAccessible(true);
        }
        FinalFieldHelper.modifiersField.setInt(f, f.getModifiers() & 0xFFFFFFEF);
        return f;
    }
}
