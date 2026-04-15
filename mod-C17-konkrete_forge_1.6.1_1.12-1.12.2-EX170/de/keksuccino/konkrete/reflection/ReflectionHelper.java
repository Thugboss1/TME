// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.reflection;

import java.lang.reflect.Field;

public class ReflectionHelper
{
    public static Field getDeclaredField(final Class<?> c, final String fieldname) {
        try {
            final Field f = c.getDeclaredField(fieldname);
            f.setAccessible(true);
            return f;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static boolean setField(final Field f, final Object instance, final Object value) {
        try {
            f.set(instance, value);
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static Object setStaticFinalField(final Field f, final Class<?> c, final Object value) {
        Object o = null;
        try {
            f.setAccessible(true);
            final Field modifiers = Field.class.getDeclaredField("modifiers");
            modifiers.setAccessible(true);
            modifiers.setInt(f, f.getModifiers() & 0xFFFFFFEF);
            o = f.get(c);
            f.set(null, value);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return o;
    }
}
