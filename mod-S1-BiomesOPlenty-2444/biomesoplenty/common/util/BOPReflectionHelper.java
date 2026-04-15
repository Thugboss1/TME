// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util;

import java.lang.reflect.Field;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.lang.reflect.Constructor;

public class BOPReflectionHelper
{
    public static <T> T construct(final Class<T> clazz, final Object... args) {
        final Constructor<T> constructor = getConstructor(clazz, args);
        try {
            constructor.setAccessible(true);
            return constructor.newInstance(args);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static <T> Constructor<T> getConstructor(final Class<T> clazz, final Object... args) {
        final int len = args.length;
        for (final Constructor constructor : clazz.getDeclaredConstructors()) {
            final Class[] constructorArgTypes = constructor.getParameterTypes();
            if (constructorArgTypes.length == len) {
                boolean match = true;
                for (int i = 0; i < len; ++i) {
                    if (!constructorArgTypes[i].isInstance(args[i])) {
                        match = false;
                    }
                }
                if (match) {
                    return constructor;
                }
            }
        }
        return null;
    }
    
    public static <T, E> void setPrivateFinalValue(final Class<? super T> classToAccess, final T instance, final E value, final String... fieldNames) {
        final Field field = ReflectionHelper.findField((Class)classToAccess, ObfuscationReflectionHelper.remapFieldNames(classToAccess.getName(), fieldNames));
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            field.set(instance, value);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
}
