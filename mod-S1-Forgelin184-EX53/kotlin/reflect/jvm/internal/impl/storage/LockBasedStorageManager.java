// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import java.util.List;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function1;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.locks.Lock;

public class LockBasedStorageManager implements StorageManager
{
    private static final String PACKAGE_NAME;
    public static final StorageManager NO_LOCKS;
    protected final Lock lock;
    private final ExceptionHandlingStrategy exceptionHandlingStrategy;
    private final String debugText;
    
    private LockBasedStorageManager(@NotNull final String debugText, @NotNull final ExceptionHandlingStrategy exceptionHandlingStrategy, @NotNull final Lock lock) {
        if (debugText == null) {
            $$$reportNull$$$0(2);
        }
        if (exceptionHandlingStrategy == null) {
            $$$reportNull$$$0(3);
        }
        if (lock == null) {
            $$$reportNull$$$0(4);
        }
        this.lock = lock;
        this.exceptionHandlingStrategy = exceptionHandlingStrategy;
        this.debugText = debugText;
    }
    
    public LockBasedStorageManager(final String debugText) {
        this(debugText, ExceptionHandlingStrategy.THROW, new ReentrantLock());
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "@" + Integer.toHexString(this.hashCode()) + " (" + this.debugText + ")";
    }
    
    @NotNull
    @Override
    public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(@NotNull final Function1<? super K, ? extends V> compute) {
        if (compute == null) {
            $$$reportNull$$$0(5);
        }
        final MemoizedFunctionToNotNull<Object, Object> memoizedFunction = (MemoizedFunctionToNotNull<Object, Object>)this.createMemoizedFunction(compute, createConcurrentHashMap());
        if (memoizedFunction == null) {
            $$$reportNull$$$0(6);
        }
        return (MemoizedFunctionToNotNull<K, V>)memoizedFunction;
    }
    
    @NotNull
    public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(@NotNull final Function1<? super K, ? extends V> compute, @NotNull final ConcurrentMap<K, Object> map) {
        if (compute == null) {
            $$$reportNull$$$0(7);
        }
        if (map == null) {
            $$$reportNull$$$0(8);
        }
        return new MapBasedMemoizedFunctionToNotNull<K, V>(this, map, compute);
    }
    
    @NotNull
    @Override
    public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(@NotNull final Function1<? super K, ? extends V> compute) {
        if (compute == null) {
            $$$reportNull$$$0(9);
        }
        final MemoizedFunctionToNullable<Object, Object> memoizedFunctionWithNullableValues = (MemoizedFunctionToNullable<Object, Object>)this.createMemoizedFunctionWithNullableValues(compute, createConcurrentHashMap());
        if (memoizedFunctionWithNullableValues == null) {
            $$$reportNull$$$0(10);
        }
        return (MemoizedFunctionToNullable<K, V>)memoizedFunctionWithNullableValues;
    }
    
    @NotNull
    public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(@NotNull final Function1<? super K, ? extends V> compute, @NotNull final ConcurrentMap<K, Object> map) {
        if (compute == null) {
            $$$reportNull$$$0(11);
        }
        if (map == null) {
            $$$reportNull$$$0(12);
        }
        return new MapBasedMemoizedFunction<K, V>(this, map, compute);
    }
    
    @NotNull
    @Override
    public <T> NotNullLazyValue<T> createLazyValue(@NotNull final Function0<? extends T> computable) {
        if (computable == null) {
            $$$reportNull$$$0(13);
        }
        return new LockBasedNotNullLazyValue<T>(this, computable);
    }
    
    @NotNull
    @Override
    public <T> NotNullLazyValue<T> createRecursionTolerantLazyValue(@NotNull final Function0<? extends T> computable, @NotNull final T onRecursiveCall) {
        if (computable == null) {
            $$$reportNull$$$0(14);
        }
        if (onRecursiveCall == null) {
            $$$reportNull$$$0(15);
        }
        return new LockBasedNotNullLazyValue<T>(this, computable) {
            @NotNull
            @Override
            protected RecursionDetectedResult<T> recursionDetected(final boolean firstTime) {
                final RecursionDetectedResult<Object> value = (RecursionDetectedResult<Object>)RecursionDetectedResult.value(onRecursiveCall);
                if (value == null) {
                    $$$reportNull$$$0(0);
                }
                return (RecursionDetectedResult<T>)value;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$2", "recursionDetected"));
            }
        };
    }
    
    @NotNull
    @Override
    public <T> NotNullLazyValue<T> createLazyValueWithPostCompute(@NotNull final Function0<? extends T> computable, final Function1<? super Boolean, ? extends T> onRecursiveCall, @NotNull final Function1<? super T, Unit> postCompute) {
        if (computable == null) {
            $$$reportNull$$$0(16);
        }
        if (postCompute == null) {
            $$$reportNull$$$0(17);
        }
        return new LockBasedNotNullLazyValue<T>(this, computable) {
            @NotNull
            @Override
            protected RecursionDetectedResult<T> recursionDetected(final boolean firstTime) {
                if (onRecursiveCall == null) {
                    final RecursionDetectedResult<T> recursionDetected = super.recursionDetected(firstTime);
                    if (recursionDetected == null) {
                        $$$reportNull$$$0(0);
                    }
                    return recursionDetected;
                }
                final RecursionDetectedResult<Object> value = (RecursionDetectedResult<Object>)RecursionDetectedResult.value(onRecursiveCall.invoke(firstTime));
                if (value == null) {
                    $$$reportNull$$$0(1);
                }
                return (RecursionDetectedResult<T>)value;
            }
            
            @Override
            protected void postCompute(@NotNull final T value) {
                if (value == null) {
                    $$$reportNull$$$0(2);
                }
                postCompute.invoke(value);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] array = new Object[switch (n) {
                    default -> 2;
                    case 2 -> 3;
                }];
                switch (n) {
                    default: {
                        array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$3";
                        break;
                    }
                    case 2: {
                        array[0] = "value";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[1] = "recursionDetected";
                        break;
                    }
                    case 2: {
                        array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$3";
                        break;
                    }
                }
                switch (n) {
                    case 2: {
                        array[2] = "postCompute";
                        break;
                    }
                }
                final String format = String.format(switch (n) {
                    default -> "@NotNull method %s.%s must not return null";
                    case 2 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                }, array);
                throw switch (n) {
                    default -> new IllegalStateException(format);
                    case 2 -> new IllegalArgumentException(format);
                };
            }
        };
    }
    
    @NotNull
    @Override
    public <T> NullableLazyValue<T> createNullableLazyValue(@NotNull final Function0<? extends T> computable) {
        if (computable == null) {
            $$$reportNull$$$0(18);
        }
        return new LockBasedLazyValue<T>(this, computable);
    }
    
    @Override
    public <T> T compute(@NotNull final Function0<? extends T> computable) {
        if (computable == null) {
            $$$reportNull$$$0(22);
        }
        this.lock.lock();
        try {
            return (T)computable.invoke();
        }
        catch (final Throwable throwable) {
            throw this.exceptionHandlingStrategy.handleException(throwable);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @NotNull
    private static <K> ConcurrentMap<K, Object> createConcurrentHashMap() {
        return new ConcurrentHashMap<K, Object>(3, 1.0f, 2);
    }
    
    @NotNull
    protected <T> RecursionDetectedResult<T> recursionDetectedDefault() {
        throw sanitizeStackTrace(new IllegalStateException("Recursive call in a lazy value under " + this));
    }
    
    @NotNull
    private static <T extends Throwable> T sanitizeStackTrace(@NotNull final T throwable) {
        if (throwable == null) {
            $$$reportNull$$$0(23);
        }
        final StackTraceElement[] stackTrace = throwable.getStackTrace();
        final int size = stackTrace.length;
        int firstNonStorage = -1;
        for (int i = 0; i < size; ++i) {
            if (!stackTrace[i].getClassName().startsWith(LockBasedStorageManager.PACKAGE_NAME)) {
                firstNonStorage = i;
                break;
            }
        }
        assert firstNonStorage >= 0 : "This method should only be called on exceptions created in LockBasedStorageManager";
        final List<StackTraceElement> list = Arrays.asList(stackTrace).subList(firstNonStorage, size);
        throwable.setStackTrace(list.toArray(new StackTraceElement[list.size()]));
        if (throwable == null) {
            $$$reportNull$$$0(24);
        }
        return throwable;
    }
    
    @NotNull
    @Override
    public <K, V> CacheWithNotNullValues<K, V> createCacheWithNotNullValues() {
        return new CacheWithNotNullValuesBasedOnMemoizedFunction<K, V>(this, (ConcurrentMap)createConcurrentHashMap());
    }
    
    static {
        PACKAGE_NAME = StringsKt__StringsKt.substringBeforeLast(LockBasedStorageManager.class.getCanonicalName(), ".", "");
        NO_LOCKS = new LockBasedStorageManager("NO_LOCKS", ExceptionHandlingStrategy.THROW, NoLock.INSTANCE) {
            @NotNull
            @Override
            protected <T> RecursionDetectedResult<T> recursionDetectedDefault() {
                final RecursionDetectedResult<Object> fallThrough = (RecursionDetectedResult<Object>)RecursionDetectedResult.fallThrough();
                if (fallThrough == null) {
                    $$$reportNull$$$0(0);
                }
                return (RecursionDetectedResult<T>)fallThrough;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1", "recursionDetectedDefault"));
            }
        };
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 6,  10,  24 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "debugText";
                break;
            }
            case 1:
            case 3: {
                array[0] = "exceptionHandlingStrategy";
                break;
            }
            case 4: {
                array[0] = "lock";
                break;
            }
            case 5:
            case 7:
            case 9:
            case 11: {
                array[0] = "compute";
                break;
            }
            case 6:
            case 10:
            case 24: {
                array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            }
            case 8:
            case 12: {
                array[0] = "map";
                break;
            }
            case 13:
            case 14:
            case 16:
            case 18:
            case 19:
            case 20:
            case 22: {
                array[0] = "computable";
                break;
            }
            case 15: {
                array[0] = "onRecursiveCall";
                break;
            }
            case 17:
            case 21: {
                array[0] = "postCompute";
                break;
            }
            case 23: {
                array[0] = "throwable";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            }
            case 6: {
                array[1] = "createMemoizedFunction";
                break;
            }
            case 10: {
                array[1] = "createMemoizedFunctionWithNullableValues";
                break;
            }
            case 24: {
                array[1] = "sanitizeStackTrace";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "createWithExceptionHandling";
                break;
            }
            case 2:
            case 3:
            case 4: {
                array[2] = "<init>";
                break;
            }
            case 5:
            case 7:
            case 8: {
                array[2] = "createMemoizedFunction";
                break;
            }
            case 6:
            case 10:
            case 24: {
                break;
            }
            case 9:
            case 11:
            case 12: {
                array[2] = "createMemoizedFunctionWithNullableValues";
                break;
            }
            case 13: {
                array[2] = "createLazyValue";
                break;
            }
            case 14:
            case 15: {
                array[2] = "createRecursionTolerantLazyValue";
                break;
            }
            case 16:
            case 17: {
                array[2] = "createLazyValueWithPostCompute";
                break;
            }
            case 18: {
                array[2] = "createNullableLazyValue";
                break;
            }
            case 19: {
                array[2] = "createRecursionTolerantNullableLazyValue";
                break;
            }
            case 20:
            case 21: {
                array[2] = "createNullableLazyValueWithPostCompute";
                break;
            }
            case 22: {
                array[2] = "compute";
                break;
            }
            case 23: {
                array[2] = "sanitizeStackTrace";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 6,  10,  24 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 6,  10,  24 -> new IllegalStateException(format);
        };
    }
    
    public interface ExceptionHandlingStrategy
    {
        public static final ExceptionHandlingStrategy THROW = new ExceptionHandlingStrategy() {
            @NotNull
            @Override
            public RuntimeException handleException(@NotNull final Throwable throwable) {
                if (throwable == null) {
                    $$$reportNull$$$0(0);
                }
                throw ExceptionUtilsKt.rethrow(throwable);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }
        };
        
        @NotNull
        RuntimeException handleException(@NotNull final Throwable p0);
    }
    
    private static class RecursionDetectedResult<T>
    {
        private final T value;
        private final boolean fallThrough;
        
        @NotNull
        public static <T> RecursionDetectedResult<T> value(final T value) {
            return new RecursionDetectedResult<T>(value, false);
        }
        
        @NotNull
        public static <T> RecursionDetectedResult<T> fallThrough() {
            return new RecursionDetectedResult<T>(null, true);
        }
        
        private RecursionDetectedResult(final T value, final boolean fallThrough) {
            this.value = value;
            this.fallThrough = fallThrough;
        }
        
        public T getValue() {
            assert !this.fallThrough : "A value requested from FALL_THROUGH in " + this;
            return this.value;
        }
        
        public boolean isFallThrough() {
            return this.fallThrough;
        }
        
        @Override
        public String toString() {
            return this.isFallThrough() ? "FALL_THROUGH" : String.valueOf(this.value);
        }
    }
    
    private enum NotValue
    {
        NOT_COMPUTED, 
        COMPUTING, 
        RECURSION_WAS_DETECTED;
    }
    
    private static class LockBasedLazyValue<T> implements NullableLazyValue<T>
    {
        private final LockBasedStorageManager storageManager;
        private final Function0<? extends T> computable;
        @Nullable
        private volatile Object value;
        
        public LockBasedLazyValue(@NotNull final LockBasedStorageManager storageManager, @NotNull final Function0<? extends T> computable) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (computable == null) {
                $$$reportNull$$$0(1);
            }
            this.value = NotValue.NOT_COMPUTED;
            this.storageManager = storageManager;
            this.computable = computable;
        }
        
        public boolean isComputed() {
            return this.value != NotValue.NOT_COMPUTED && this.value != NotValue.COMPUTING;
        }
        
        @Override
        public T invoke() {
            Object _value = this.value;
            if (!(_value instanceof NotValue)) {
                return WrappedValues.unescapeThrowable(_value);
            }
            this.storageManager.lock.lock();
            try {
                _value = this.value;
                if (!(_value instanceof NotValue)) {
                    return WrappedValues.unescapeThrowable(_value);
                }
                if (_value == NotValue.COMPUTING) {
                    this.value = NotValue.RECURSION_WAS_DETECTED;
                    final RecursionDetectedResult<T> result = this.recursionDetected(true);
                    if (!result.isFallThrough()) {
                        return result.getValue();
                    }
                }
                if (_value == NotValue.RECURSION_WAS_DETECTED) {
                    final RecursionDetectedResult<T> result = this.recursionDetected(false);
                    if (!result.isFallThrough()) {
                        return result.getValue();
                    }
                }
                this.value = NotValue.COMPUTING;
                try {
                    final T typedValue = (T)this.computable.invoke();
                    this.postCompute(this.value = typedValue);
                    return typedValue;
                }
                catch (final Throwable throwable) {
                    if (ExceptionUtilsKt.isProcessCanceledException(throwable)) {
                        this.value = NotValue.NOT_COMPUTED;
                        throw (RuntimeException)throwable;
                    }
                    if (this.value == NotValue.COMPUTING) {
                        this.value = WrappedValues.escapeThrowable(throwable);
                    }
                    throw this.storageManager.exceptionHandlingStrategy.handleException(throwable);
                }
            }
            finally {
                this.storageManager.lock.unlock();
            }
        }
        
        @NotNull
        protected RecursionDetectedResult<T> recursionDetected(final boolean firstTime) {
            final RecursionDetectedResult<Object> recursionDetectedDefault = (RecursionDetectedResult<Object>)this.storageManager.recursionDetectedDefault();
            if (recursionDetectedDefault == null) {
                $$$reportNull$$$0(2);
            }
            return (RecursionDetectedResult<T>)recursionDetectedDefault;
        }
        
        protected void postCompute(final T value) {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 2,  3 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1: {
                    array[0] = "computable";
                    break;
                }
                case 2:
                case 3: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                    break;
                }
                case 2: {
                    array[1] = "recursionDetected";
                    break;
                }
                case 3: {
                    array[1] = "renderDebugInformation";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 2:
                case 3: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 2,  3 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 2,  3 -> new IllegalStateException(format);
            };
        }
    }
    
    private static class LockBasedNotNullLazyValue<T> extends LockBasedLazyValue<T> implements NotNullLazyValue<T>
    {
        public LockBasedNotNullLazyValue(@NotNull final LockBasedStorageManager storageManager, @NotNull final Function0<? extends T> computable) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (computable == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, computable);
        }
        
        @NotNull
        @Override
        public T invoke() {
            final T result = super.invoke();
            assert result != null : "compute() returned null";
            final T t = result;
            if (t == null) {
                $$$reportNull$$$0(2);
            }
            return t;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 2 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1: {
                    array[0] = "computable";
                    break;
                }
                case 2: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
                    break;
                }
                case 2: {
                    array[1] = "invoke";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 2: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 2 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 2 -> new IllegalStateException(format);
            };
        }
    }
    
    private static class MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNullable<K, V>
    {
        private final LockBasedStorageManager storageManager;
        private final ConcurrentMap<K, Object> cache;
        private final Function1<? super K, ? extends V> compute;
        
        public MapBasedMemoizedFunction(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<K, Object> map, @NotNull final Function1<? super K, ? extends V> compute) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            if (compute == null) {
                $$$reportNull$$$0(2);
            }
            this.storageManager = storageManager;
            this.cache = map;
            this.compute = compute;
        }
        
        @Nullable
        @Override
        public V invoke(final K input) {
            Object value = this.cache.get(input);
            if (value != null && value != NotValue.COMPUTING) {
                return WrappedValues.unescapeExceptionOrNull(value);
            }
            this.storageManager.lock.lock();
            try {
                value = this.cache.get(input);
                if (value == NotValue.COMPUTING) {
                    throw this.recursionDetected(input);
                }
                if (value != null) {
                    return WrappedValues.unescapeExceptionOrNull(value);
                }
                AssertionError error = null;
                try {
                    this.cache.put(input, NotValue.COMPUTING);
                    final V typedValue = (V)this.compute.invoke(input);
                    final Object oldValue = this.cache.put(input, WrappedValues.escapeNull(typedValue));
                    if (oldValue != NotValue.COMPUTING) {
                        error = this.raceCondition(input, oldValue);
                        throw error;
                    }
                    return typedValue;
                }
                catch (final Throwable throwable) {
                    if (ExceptionUtilsKt.isProcessCanceledException(throwable)) {
                        this.cache.remove(input);
                        throw (RuntimeException)throwable;
                    }
                    if (throwable == error) {
                        throw this.storageManager.exceptionHandlingStrategy.handleException(throwable);
                    }
                    final Object oldValue = this.cache.put(input, WrappedValues.escapeThrowable(throwable));
                    if (oldValue != NotValue.COMPUTING) {
                        throw this.raceCondition(input, oldValue);
                    }
                    throw this.storageManager.exceptionHandlingStrategy.handleException(throwable);
                }
            }
            finally {
                this.storageManager.lock.unlock();
            }
        }
        
        @NotNull
        private AssertionError recursionDetected(final K input) {
            final AssertionError assertionError = (AssertionError)sanitizeStackTrace(new AssertionError((Object)("Recursion detected on input: " + input + " under " + this.storageManager)));
            if (assertionError == null) {
                $$$reportNull$$$0(3);
            }
            return assertionError;
        }
        
        @NotNull
        private AssertionError raceCondition(final K input, final Object oldValue) {
            final AssertionError assertionError = (AssertionError)sanitizeStackTrace(new AssertionError((Object)("Race condition detected on input " + input + ". Old value is " + oldValue + " under " + this.storageManager)));
            if (assertionError == null) {
                $$$reportNull$$$0(4);
            }
            return assertionError;
        }
        
        protected LockBasedStorageManager getStorageManager() {
            return this.storageManager;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 3,  4 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1: {
                    array[0] = "map";
                    break;
                }
                case 2: {
                    array[0] = "compute";
                    break;
                }
                case 3:
                case 4: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                    break;
                }
                case 3: {
                    array[1] = "recursionDetected";
                    break;
                }
                case 4: {
                    array[1] = "raceCondition";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 3:
                case 4: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3,  4 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 3,  4 -> new IllegalStateException(format);
            };
        }
    }
    
    private static class MapBasedMemoizedFunctionToNotNull<K, V> extends MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNotNull<K, V>
    {
        public MapBasedMemoizedFunctionToNotNull(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<K, Object> map, @NotNull final Function1<? super K, ? extends V> compute) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            if (compute == null) {
                $$$reportNull$$$0(2);
            }
            super(storageManager, map, compute);
        }
        
        @NotNull
        @Override
        public V invoke(final K input) {
            final V result = super.invoke(input);
            assert result != null : "compute() returned null under " + this.getStorageManager();
            final V v = result;
            if (v == null) {
                $$$reportNull$$$0(3);
            }
            return v;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 3 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1: {
                    array[0] = "map";
                    break;
                }
                case 2: {
                    array[0] = "compute";
                    break;
                }
                case 3: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
                    break;
                }
                case 3: {
                    array[1] = "invoke";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 3: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 3 -> new IllegalStateException(format);
            };
        }
    }
    
    private static class CacheWithNullableValuesBasedOnMemoizedFunction<K, V> extends MapBasedMemoizedFunction<KeyWithComputation<K, V>, V>
    {
        private CacheWithNullableValuesBasedOnMemoizedFunction(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<KeyWithComputation<K, V>, Object> map) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, map, new Function1<KeyWithComputation<K, V>, V>() {
                @Override
                public V invoke(final KeyWithComputation<K, V> computation) {
                    return ((KeyWithComputation<Object, Object>)computation).computation.invoke();
                }
            });
        }
        
        @Nullable
        public V computeIfAbsent(final K key, @NotNull final Function0<? extends V> computation) {
            if (computation == null) {
                $$$reportNull$$$0(2);
            }
            return this.invoke(new KeyWithComputation<K, V>(key, computation));
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1: {
                    array[0] = "map";
                    break;
                }
                case 2: {
                    array[0] = "computation";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 2: {
                    array[2] = "computeIfAbsent";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
    
    private static class CacheWithNotNullValuesBasedOnMemoizedFunction<K, V> extends CacheWithNullableValuesBasedOnMemoizedFunction<K, V> implements CacheWithNotNullValues<K, V>
    {
        private CacheWithNotNullValuesBasedOnMemoizedFunction(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<KeyWithComputation<K, V>, Object> map) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, (ConcurrentMap)map);
        }
        
        @NotNull
        @Override
        public V computeIfAbsent(final K key, @NotNull final Function0<? extends V> computation) {
            if (computation == null) {
                $$$reportNull$$$0(2);
            }
            final V result = super.computeIfAbsent(key, computation);
            assert result != null : "computeIfAbsent() returned null under " + this.getStorageManager();
            final V v = result;
            if (v == null) {
                $$$reportNull$$$0(3);
            }
            return v;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 3 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1: {
                    array[0] = "map";
                    break;
                }
                case 2: {
                    array[0] = "computation";
                    break;
                }
                case 3: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
                    break;
                }
                case 3: {
                    array[1] = "computeIfAbsent";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 2: {
                    array[2] = "computeIfAbsent";
                    break;
                }
                case 3: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 3 -> new IllegalStateException(format);
            };
        }
    }
    
    private static class KeyWithComputation<K, V>
    {
        private final K key;
        private final Function0<? extends V> computation;
        
        public KeyWithComputation(final K key, final Function0<? extends V> computation) {
            this.key = key;
            this.computation = computation;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final KeyWithComputation<?, ?> that = (KeyWithComputation<?, ?>)o;
            return this.key.equals(that.key);
        }
        
        @Override
        public int hashCode() {
            return this.key.hashCode();
        }
    }
}
