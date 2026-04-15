// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function0;

public class ReflectProperties
{
    @NotNull
    public static <T> LazyVal<T> lazy(@NotNull final Function0<T> initializer) {
        if (initializer == null) {
            $$$reportNull$$$0(0);
        }
        return new LazyVal<T>(initializer);
    }
    
    @NotNull
    public static <T> LazySoftVal<T> lazySoft(@Nullable final T initialValue, @NotNull final Function0<T> initializer) {
        if (initializer == null) {
            $$$reportNull$$$0(1);
        }
        return new LazySoftVal<T>(initialValue, initializer);
    }
    
    @NotNull
    public static <T> LazySoftVal<T> lazySoft(@NotNull final Function0<T> initializer) {
        if (initializer == null) {
            $$$reportNull$$$0(2);
        }
        return lazySoft((T)null, initializer);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = { "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", null };
        switch (n) {
            default: {
                array[2] = "lazy";
                break;
            }
            case 1:
            case 2: {
                array[2] = "lazySoft";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
    
    public abstract static class Val<T>
    {
        private static final Object NULL_VALUE;
        
        public final T getValue(final Object instance, final Object metadata) {
            return this.invoke();
        }
        
        public abstract T invoke();
        
        protected Object escape(final T value) {
            return (value == null) ? Val.NULL_VALUE : value;
        }
        
        protected T unescape(final Object value) {
            return (T)((value == Val.NULL_VALUE) ? null : value);
        }
        
        static {
            NULL_VALUE = new Object() {};
        }
    }
    
    public static class LazyVal<T> extends Val<T>
    {
        private final Function0<T> initializer;
        private Object value;
        
        public LazyVal(@NotNull final Function0<T> initializer) {
            if (initializer == null) {
                $$$reportNull$$$0(0);
            }
            this.value = null;
            this.initializer = initializer;
        }
        
        @Override
        public T invoke() {
            final Object cached = this.value;
            if (cached != null) {
                return this.unescape(cached);
            }
            final T result = this.initializer.invoke();
            this.value = this.escape(result);
            return result;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
        }
    }
    
    public static class LazySoftVal<T> extends Val<T>
    {
        private final Function0<T> initializer;
        private SoftReference<Object> value;
        
        public LazySoftVal(@Nullable final T initialValue, @NotNull final Function0<T> initializer) {
            if (initializer == null) {
                $$$reportNull$$$0(0);
            }
            this.value = null;
            this.initializer = initializer;
            if (initialValue != null) {
                this.value = new SoftReference<Object>(this.escape(initialValue));
            }
        }
        
        @Override
        public T invoke() {
            final SoftReference<Object> cached = this.value;
            if (cached != null) {
                final Object result = cached.get();
                if (result != null) {
                    return this.unescape(result);
                }
            }
            final T result2 = this.initializer.invoke();
            this.value = new SoftReference<Object>(this.escape(result2));
            return result2;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }
    }
}
