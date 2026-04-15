// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.objectweb.asm.Type;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class ReflectionManager
{
    private static Field modifiersField;
    
    @Deprecated
    public static boolean isStatic(final int modifiers) {
        return (modifiers & 0x8) != 0x0;
    }
    
    public static boolean isStatic(final Method method) {
        return Modifier.isStatic(method.getModifiers());
    }
    
    public static boolean isStatic(final Field field) {
        return Modifier.isStatic(field.getModifiers());
    }
    
    public static Class<?> findClass(final ObfMapping mapping, final boolean init) {
        try {
            return Class.forName(mapping.javaClass(), init, ReflectionManager.class.getClassLoader());
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Class<?> findClass(final ObfMapping mapping) {
        return findClass(mapping, true);
    }
    
    public static boolean classExists(final ObfMapping mapping) {
        return findClass(mapping, false) != null;
    }
    
    public static Class<?> findClass(final String name) {
        return findClass(new ObfMapping(name.replace(".", "/")), true);
    }
    
    public static void setField(final ObfMapping mapping, final Object instance, final Object value) {
        try {
            final Field field = getField(mapping);
            field.setAccessible(true);
            removeFinal(field);
            field.set(instance, value);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static <R> R callMethod(final ObfMapping mapping, final Class<R> returnType, final Object instance, final Object... params) {
        try {
            return (R)callMethod_Unsafe(mapping, (Class<Object>)returnType, instance, params);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static <R> R callMethod_Unsafe(final ObfMapping mapping, final Class<R> returnType, final Object instance, final Object... params) throws InvocationTargetException, IllegalAccessException {
        mapping.toRuntime();
        final Class<?> clazz = findClass(mapping);
        Method method = null;
        for (final Method m : clazz.getDeclaredMethods()) {
            if (m.getName().equals(mapping.s_name) && Type.getMethodDescriptor(m).equals(mapping.s_desc)) {
                method = m;
                break;
            }
        }
        if (method != null) {
            method.setAccessible(true);
            return (R)method.invoke(instance, params);
        }
        return null;
    }
    
    public static <R> R newInstance(final ObfMapping mapping, final Class<R> returnType, final Object... params) {
        try {
            return (R)newInstance_Unsafe(mapping, (Class<Object>)returnType, params);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static <R> R newInstance_Unsafe(final ObfMapping mapping, final Class<R> returnType, final Object... params) throws IllegalAccessException, InvocationTargetException, InstantiationException {
        final Class<?> clazz = findClass(mapping);
        Constructor<?> constructor = null;
        for (final Constructor<?> c : clazz.getDeclaredConstructors()) {
            if (Type.getConstructorDescriptor((Constructor)c).equals(mapping.s_desc)) {
                constructor = c;
                break;
            }
        }
        if (constructor != null) {
            constructor.setAccessible(true);
            return (R)constructor.newInstance(params);
        }
        return null;
    }
    
    public static boolean hasField(final ObfMapping mapping) {
        try {
            getField_Unsafe(mapping);
            return true;
        }
        catch (final NoSuchFieldException nfe) {
            return false;
        }
    }
    
    public static <R> R getField(final ObfMapping mapping, final Object instance, final Class<R> clazz) {
        try {
            final Field field = getField(mapping);
            return (R)field.get(instance);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Field getField(final ObfMapping mapping) {
        mapping.toRuntime();
        try {
            return getField_Unsafe(mapping);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Field getField_Unsafe(final ObfMapping mapping) throws NoSuchFieldException {
        mapping.toRuntime();
        final Class<?> clazz = findClass(mapping);
        final Field field = clazz.getDeclaredField(mapping.s_name);
        field.setAccessible(true);
        removeFinal(field);
        return field;
    }
    
    public static void removeFinal(final Field field) {
        if ((field.getModifiers() & 0x10) == 0x0) {
            return;
        }
        try {
            if (ReflectionManager.modifiersField == null) {
                (ReflectionManager.modifiersField = getField(new ObfMapping("java/lang/reflect/Field", "modifiers"))).setAccessible(true);
            }
            ReflectionManager.modifiersField.set(field, field.getModifiers() & 0xFFFFFFEF);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
}
