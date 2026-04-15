// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.lang.reflect.Field;

public class MirrorUtils
{
    @Nullable
    private static Field fField_modifiers;
    
    public static void writeModifiers(final Field field, final int modifiers) {
        if (MirrorUtils.fField_modifiers == null) {
            try {
                (MirrorUtils.fField_modifiers = Field.class.getDeclaredField("modifiers")).setAccessible(true);
            }
            catch (final Exception e) {
                throw new IllegalStateException("Failed to reflect field modifiers!", e);
            }
        }
        try {
            MirrorUtils.fField_modifiers.setInt(field, modifiers);
        }
        catch (final Exception e) {
            throw new IllegalStateException("Failed to write field modifieres!", e);
        }
    }
    
    public static <T> List<Class<? super T>> getHierarchy(final Class<T> clazz) {
        final List<Class<? super T>> result = new ArrayList<Class<? super T>>();
        for (Class<? super T> current = clazz; current != null; current = current.getSuperclass()) {
            result.add(current);
        }
        return result;
    }
    
    public static <T> IMethod<T> reflectMethod(final Class<?> clazz, final String name, final Class<?>... args) {
        try {
            final Method method = clazz.getDeclaredMethod(name, args);
            method.setAccessible(true);
            return new IMethod.Impl<T>(method);
        }
        catch (final NoSuchMethodException e) {
            throw new MirrorException(String.format("Could not reflect method: %s/%s %s", clazz.getName(), name, Arrays.toString(args)), e);
        }
    }
    
    public static <T> IField<T> reflectField(final Class<?> clazz, final String name) {
        try {
            final Field field = clazz.getDeclaredField(name);
            field.setAccessible(true);
            return new IField.Impl<T>(field);
        }
        catch (final NoSuchFieldException e) {
            throw new MirrorException(String.format("Could not reflect field: %s/%s", clazz.getName(), name), e);
        }
    }
    
    static {
        MirrorUtils.fField_modifiers = null;
    }
    
    public interface IMethod<T>
    {
        default T invoke(@Nullable final Object target, final Object... args) {
            try {
                return (T)this.unwrap().invoke(target, args);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                throw new MirrorException("Could not invoke method: " + this.unwrap(), e);
            }
        }
        
        Method unwrap();
        
        public static class Impl<T> implements IMethod<T>
        {
            private final Method method;
            
            Impl(final Method method) {
                this.method = method;
            }
            
            @Override
            public Method unwrap() {
                return this.method;
            }
        }
    }
    
    public interface IField<T>
    {
        default void set(@Nullable final Object target, final T value) {
            try {
                final Field field = this.unwrap();
                final int modifiers = field.getModifiers();
                if ((modifiers & 0x10) != 0x0) {
                    MirrorUtils.writeModifiers(field, modifiers & 0xFFFFFFEF);
                }
                field.set(target, value);
            }
            catch (final IllegalAccessException e) {
                throw new MirrorException("Could not mutate field: " + this.unwrap(), e);
            }
        }
        
        default T get(@Nullable final Object target) {
            try {
                return (T)this.unwrap().get(target);
            }
            catch (final IllegalAccessException e) {
                throw new MirrorException("Could not read field: " + this.unwrap(), e);
            }
        }
        
        Field unwrap();
        
        public static class Impl<T> implements IField<T>
        {
            private final Field field;
            
            Impl(final Field field) {
                this.field = field;
            }
            
            @Override
            public Field unwrap() {
                return this.field;
            }
        }
    }
    
    public static class MirrorException extends RuntimeException
    {
        MirrorException(final String reason, final Exception cause) {
            super(reason, cause);
        }
    }
}
