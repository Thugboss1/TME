// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import java.util.List;
import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lkotlinx/coroutines/internal/MainDispatcherLoader;", "", "()V", "FAST_SERVICE_LOADER_ENABLED", "", "dispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "loadMainDispatcher", "kotlinx-coroutines-core" })
public final class MainDispatcherLoader
{
    private static final boolean FAST_SERVICE_LOADER_ENABLED;
    @JvmField
    @NotNull
    public static final MainCoroutineDispatcher dispatcher;
    public static final MainDispatcherLoader INSTANCE;
    
    private final MainCoroutineDispatcher loadMainDispatcher() {
        MainCoroutineDispatcher mainCoroutineDispatcher;
        try {
            List<Object> list;
            if (MainDispatcherLoader.FAST_SERVICE_LOADER_ENABLED) {
                final Class clz = MainDispatcherFactory.class;
                final int n = 0;
                final FastServiceLoader instance = FastServiceLoader.INSTANCE;
                final Class service = clz;
                final ClassLoader classLoader = clz.getClassLoader();
                Intrinsics.checkExpressionValueIsNotNull(classLoader, "clz.classLoader");
                list = instance.load$kotlinx_coroutines_core((Class<Object>)service, classLoader);
            }
            else {
                final Iterator<MainDispatcherFactory> iterator = ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator();
                Intrinsics.checkExpressionValueIsNotNull(iterator, "ServiceLoader.load(\n    \u2026             ).iterator()");
                list = SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence((Iterator<?>)iterator));
            }
            final List factories = list;
            final Iterable $this$maxBy$iv = factories;
            final int $i$f$maxBy = 0;
            final Iterator iterator$iv = $this$maxBy$iv.iterator();
            Object o;
            if (!iterator$iv.hasNext()) {
                o = null;
            }
            else {
                Object maxElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    o = maxElem$iv;
                }
                else {
                    final MainDispatcherFactory it = (MainDispatcherFactory)maxElem$iv;
                    final int n2 = 0;
                    int maxValue$iv = it.getLoadPriority();
                    do {
                        final Object e$iv = iterator$iv.next();
                        final MainDispatcherFactory it2 = (MainDispatcherFactory)e$iv;
                        final int n3 = 0;
                        final int v$iv = it2.getLoadPriority();
                        if (maxValue$iv < v$iv) {
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                    o = maxElem$iv;
                }
            }
            final MainDispatcherFactory $this$tryCreateDispatcher = (MainDispatcherFactory)o;
            MainCoroutineDispatcher tryCreateDispatcher;
            if ($this$tryCreateDispatcher == null || (tryCreateDispatcher = MainDispatchersKt.tryCreateDispatcher($this$tryCreateDispatcher, factories)) == null) {
                tryCreateDispatcher = new MissingMainCoroutineDispatcher(null, null, 2, null);
            }
            mainCoroutineDispatcher = tryCreateDispatcher;
        }
        catch (final Throwable e) {
            mainCoroutineDispatcher = new MissingMainCoroutineDispatcher(e, null, 2, null);
        }
        return mainCoroutineDispatcher;
    }
    
    private MainDispatcherLoader() {
    }
    
    static {
        final MainDispatcherLoader mainDispatcherLoader = INSTANCE = new MainDispatcherLoader();
        FAST_SERVICE_LOADER_ENABLED = SystemPropsKt.systemProp("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = mainDispatcherLoader.loadMainDispatcher();
    }
}
