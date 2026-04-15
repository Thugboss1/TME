// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function1;

public interface StorageManager
{
    @NotNull
     <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(@NotNull final Function1<? super K, ? extends V> p0);
    
    @NotNull
     <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(@NotNull final Function1<? super K, ? extends V> p0);
    
    @NotNull
     <K, V> CacheWithNotNullValues<K, V> createCacheWithNotNullValues();
    
    @NotNull
     <T> NotNullLazyValue<T> createLazyValue(@NotNull final Function0<? extends T> p0);
    
    @NotNull
     <T> NotNullLazyValue<T> createRecursionTolerantLazyValue(@NotNull final Function0<? extends T> p0, @NotNull final T p1);
    
    @NotNull
     <T> NotNullLazyValue<T> createLazyValueWithPostCompute(@NotNull final Function0<? extends T> p0, @Nullable final Function1<? super Boolean, ? extends T> p1, @NotNull final Function1<? super T, Unit> p2);
    
    @NotNull
     <T> NullableLazyValue<T> createNullableLazyValue(@NotNull final Function0<? extends T> p0);
    
     <T> T compute(@NotNull final Function0<? extends T> p0);
}
