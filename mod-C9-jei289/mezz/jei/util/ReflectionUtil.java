// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import javax.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.Optional;
import mezz.jei.collect.Table;

public final class ReflectionUtil
{
    private static final Table<Class, Class, Optional<Field>> CACHE;
    
    private ReflectionUtil() {
    }
    
    @Nullable
    public static <T> T getFieldWithClass(final Object object, final Class<T> fieldClass) {
        final Field field = getField(object, fieldClass);
        if (field != null) {
            try {
                final Object fieldValue = field.get(object);
                if (fieldClass.isInstance(fieldValue)) {
                    return fieldClass.cast(fieldValue);
                }
            }
            catch (final IllegalAccessException ex) {}
        }
        return null;
    }
    
    @Nullable
    private static Field getField(final Object object, final Class<?> fieldClass) {
        final Class<?> objectClass = object.getClass();
        final Optional<Field> cachedField = ReflectionUtil.CACHE.get(fieldClass, objectClass);
        if (cachedField != null) {
            return cachedField.orElse(null);
        }
        try {
            final Field[] declaredFields;
            final Field[] fields = declaredFields = objectClass.getDeclaredFields();
            for (final Field field : declaredFields) {
                if (fieldClass.isAssignableFrom(field.getType())) {
                    if (!field.isAccessible()) {
                        field.setAccessible(true);
                    }
                    ReflectionUtil.CACHE.put(fieldClass, objectClass, Optional.of(field));
                    return field;
                }
            }
        }
        catch (final SecurityException ex) {}
        ReflectionUtil.CACHE.put(fieldClass, objectClass, Optional.empty());
        return null;
    }
    
    static {
        CACHE = Table.hashBasedTable();
    }
}
