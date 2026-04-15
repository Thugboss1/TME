// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;

public final class LazyWrappedType extends WrappedType
{
    private final NotNullLazyValue<KotlinType> lazyValue;
    
    @NotNull
    @Override
    protected KotlinType getDelegate() {
        return this.lazyValue.invoke();
    }
    
    @Override
    public boolean isComputed() {
        return this.lazyValue.isComputed();
    }
    
    public LazyWrappedType(@NotNull final StorageManager storageManager, @NotNull final Function0<? extends KotlinType> computation) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(computation, "computation");
        this.lazyValue = storageManager.createLazyValue(computation);
    }
}
