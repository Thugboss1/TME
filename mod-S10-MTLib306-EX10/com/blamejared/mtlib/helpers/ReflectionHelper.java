// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.helpers;

import java.lang.reflect.Field;
import java.lang.reflect.Constructor;

public class ReflectionHelper
{
    public static <T> T getInstance(final Constructor<T> constructor, final Object... arguments) {
        try {
            return constructor.newInstance(arguments);
        }
        catch (final Exception e) {
            LogHelper.logError("Exception creating instance of " + constructor.getClass().getName(), e);
            return null;
        }
    }
    
    public static Constructor<?> getConstructor(final String className, final Class<?>... argumentTypes) {
        if (className == null || argumentTypes == null) {
            LogHelper.logError("The provided class name or arguments can't be null.");
            return null;
        }
        try {
            final Class<?> clazz = Class.forName(className);
            final Constructor<?> constructor = clazz.getDeclaredConstructor(argumentTypes);
            constructor.setAccessible(true);
            return constructor;
        }
        catch (final Exception ex) {
            LogHelper.logError("Exception getting constructor of " + className, ex);
            return null;
        }
    }
    
    public static <T> Constructor<T> getConstructor(final Class<T> clazz, final Class<?>... types) {
        try {
            final Constructor<T> constructor = clazz.getDeclaredConstructor(types);
            constructor.setAccessible(true);
            return constructor;
        }
        catch (final Exception ex) {
            LogHelper.logError("Exception getting constructor of " + clazz.getName(), ex);
            return null;
        }
    }
    
    public static <T> T getObject(final Object object, final String... fieldNames) {
        final Class<?> cls = object.getClass();
        final int length = fieldNames.length;
        int i = 0;
        while (i < length) {
            final String field = fieldNames[i];
            try {
                final Field result = cls.getDeclaredField(field);
                result.setAccessible(true);
                return (T)result.get(object);
            }
            catch (final Exception ex) {
                LogHelper.logError("Exception in getObject()", ex);
                ++i;
                continue;
            }
            break;
        }
        LogHelper.logError("Could not retrieve any object for the provided field names.");
        return null;
    }
    
    public static <T> T getFinalObject(final Object object, final String... fieldNames) {
        final Class<?> cls = object.getClass();
        final int length = fieldNames.length;
        int i = 0;
        while (i < length) {
            final String field = fieldNames[i];
            try {
                final Field result = cls.getDeclaredField(field);
                result.setAccessible(true);
                final Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.setInt(result, result.getModifiers() & 0xFFFFFFEF);
                return (T)result.get(object);
            }
            catch (final Exception ex) {
                LogHelper.logError("Exception in getFinalObject()", ex);
                ++i;
                continue;
            }
            break;
        }
        LogHelper.logError("Could not retrieve any final object for the provided field names.");
        return null;
    }
    
    public static <T> T getStaticObject(final Class<?> clazz, final String... fieldNames) {
        final int length = fieldNames.length;
        int i = 0;
        while (i < length) {
            final String field = fieldNames[i];
            try {
                final Field result = clazz.getDeclaredField(field);
                result.setAccessible(true);
                return (T)result.get(null);
            }
            catch (final Exception e) {
                LogHelper.logError("Exception in getStaticObject()", e);
                ++i;
                continue;
            }
            break;
        }
        LogHelper.logError("Could not retrieve any static object for the provided field names.");
        return null;
    }
    
    public static <T> T getStaticObject(final String className, final String... fieldNames) {
        try {
            final Class<?> clazz = Class.forName(className);
            return getStaticObject(clazz, fieldNames);
        }
        catch (final ClassNotFoundException e) {
            LogHelper.logError("Exception in getStaticObject()", e);
            LogHelper.logError("Could not retrieve any static object for the provided field names.");
            return null;
        }
    }
    
    public static void setPrivateValue(final Class cls, final Object o, final String field, final Object var) {
        net.minecraftforge.fml.relauncher.ReflectionHelper.setPrivateValue(cls, o, var, new String[] { field });
    }
}
