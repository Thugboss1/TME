// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import appeng.core.AELog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import java.util.Optional;

public class ClassInstantiation<T>
{
    private final Class<? extends T> template;
    private final Object[] args;
    
    public ClassInstantiation(final Class<? extends T> template, final Object... args) {
        this.template = template;
        this.args = args;
    }
    
    public Optional<T> get() {
        final Constructor<?>[] array;
        final Constructor<T>[] constructors = (Constructor<T>[])(array = this.template.getConstructors());
        for (final Constructor<T> constructor : array) {
            final Class<?>[] paramTypes = constructor.getParameterTypes();
            if (paramTypes.length == this.args.length) {
                boolean valid = true;
                for (int idx = 0; idx < paramTypes.length; ++idx) {
                    final Class<?> cz = this.args[idx].getClass();
                    if (!this.isClassMatch(paramTypes[idx], cz, this.args[idx])) {
                        valid = false;
                    }
                }
                if (valid) {
                    try {
                        return Optional.of(constructor.newInstance(this.args));
                    }
                    catch (final InstantiationException e) {
                        e.printStackTrace();
                        break;
                    }
                    catch (final IllegalAccessException e2) {
                        e2.printStackTrace();
                        break;
                    }
                    catch (final InvocationTargetException e3) {
                        e3.printStackTrace();
                        break;
                    }
                }
            }
        }
        return Optional.empty();
    }
    
    private boolean isClassMatch(Class<?> expected, Class<?> got, final Object value) {
        if (value == null && !expected.isPrimitive()) {
            return true;
        }
        expected = this.condense(expected, Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class);
        got = this.condense(got, Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class);
        return expected == got || expected.isAssignableFrom(got);
    }
    
    private Class<?> condense(final Class<?> expected, final Class<?>... wrappers) {
        if (expected.isPrimitive()) {
            for (final Class clz : wrappers) {
                try {
                    if (expected == clz.getField("TYPE").get(null)) {
                        return clz;
                    }
                }
                catch (final Throwable t) {
                    AELog.debug(t);
                }
            }
        }
        return expected;
    }
}
