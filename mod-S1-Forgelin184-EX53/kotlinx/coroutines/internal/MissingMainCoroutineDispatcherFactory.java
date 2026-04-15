// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b" }, d2 = { "Lkotlinx/coroutines/internal/MissingMainCoroutineDispatcherFactory;", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "()V", "loadPriority", "", "getLoadPriority", "()I", "createDispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "allFactories", "", "kotlinx-coroutines-core" })
@InternalCoroutinesApi
public final class MissingMainCoroutineDispatcherFactory implements MainDispatcherFactory
{
    public static final MissingMainCoroutineDispatcherFactory INSTANCE;
    
    @Override
    public int getLoadPriority() {
        return -1;
    }
    
    @NotNull
    @Override
    public MainCoroutineDispatcher createDispatcher(@NotNull final List<? extends MainDispatcherFactory> allFactories) {
        Intrinsics.checkParameterIsNotNull(allFactories, "allFactories");
        return new MissingMainCoroutineDispatcher(null, null, 2, null);
    }
    
    private MissingMainCoroutineDispatcherFactory() {
    }
    
    static {
        INSTANCE = new MissingMainCoroutineDispatcherFactory();
    }
    
    @Nullable
    @Override
    public String hintOnError() {
        return DefaultImpls.hintOnError(this);
    }
}
