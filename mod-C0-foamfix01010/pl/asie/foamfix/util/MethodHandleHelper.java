// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.util;

import java.lang.reflect.Constructor;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;

public final class MethodHandleHelper
{
    private MethodHandleHelper() {
    }
    
    public static MethodHandle findConstructor(final String s, final Class<?>... types) {
        try {
            return MethodHandles.lookup().unreflectConstructor(ReflectionHelper.findConstructor((Class)Class.forName(s), (Class[])types));
        }
        catch (final IllegalAccessException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static MethodHandle findMethod(final Class c, final String nameDeobf, final String nameObf, final Class<?>... types) {
        try {
            return MethodHandles.lookup().unreflect(ReflectionHelper.findMethod(c, nameDeobf, nameObf, (Class[])types));
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static MethodHandle findFieldGetter(final Class c, final String... names) {
        try {
            return MethodHandles.lookup().unreflectGetter(ReflectionHelper.findField(c, names));
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static MethodHandle findFieldSetter(final Class c, final String... names) {
        try {
            return MethodHandles.lookup().unreflectSetter(ReflectionHelper.findField(c, names));
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static MethodHandle findFieldGetter(final String s, final String... names) {
        try {
            return findFieldGetter(Class.forName(s), names);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static MethodHandle findFieldSetter(final String s, final String... names) {
        try {
            return findFieldSetter(Class.forName(s), names);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
