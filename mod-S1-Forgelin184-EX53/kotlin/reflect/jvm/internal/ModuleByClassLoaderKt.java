// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.components.RuntimeModuleData;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\bH\u0000\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "moduleByClassLoader", "Ljava/util/concurrent/ConcurrentMap;", "Lkotlin/reflect/jvm/internal/WeakClassLoaderBox;", "Ljava/lang/ref/WeakReference;", "Lkotlin/reflect/jvm/internal/components/RuntimeModuleData;", "clearModuleByClassLoaderCache", "", "getOrCreateModule", "Ljava/lang/Class;", "kotlin-reflection" })
public final class ModuleByClassLoaderKt
{
    private static final ConcurrentMap<WeakClassLoaderBox, WeakReference<RuntimeModuleData>> moduleByClassLoader;
    
    @NotNull
    public static final RuntimeModuleData getOrCreateModule(@NotNull final Class<?> $this$getOrCreateModule) {
        Intrinsics.checkParameterIsNotNull($this$getOrCreateModule, "$this$getOrCreateModule");
        final ClassLoader classLoader = ReflectClassUtilKt.getSafeClassLoader($this$getOrCreateModule);
        final WeakClassLoaderBox key = new WeakClassLoaderBox(classLoader);
        final WeakReference cached = ModuleByClassLoaderKt.moduleByClassLoader.get(key);
        if (cached != null) {
            final RuntimeModuleData runtimeModuleData = (RuntimeModuleData)cached.get();
            if (runtimeModuleData != null) {
                final RuntimeModuleData it = runtimeModuleData;
                final int n = 0;
                final RuntimeModuleData value = it;
                Intrinsics.checkExpressionValueIsNotNull(value, "it");
                return value;
            }
            ModuleByClassLoaderKt.moduleByClassLoader.remove(key, cached);
        }
        final RuntimeModuleData module = RuntimeModuleData.Companion.create(classLoader);
        try {
            while (true) {
                final WeakReference<RuntimeModuleData> weakReference = ModuleByClassLoaderKt.moduleByClassLoader.putIfAbsent(key, new WeakReference<RuntimeModuleData>(module));
                if (weakReference == null) {
                    return module;
                }
                final WeakReference ref = weakReference;
                final RuntimeModuleData result = (RuntimeModuleData)ref.get();
                if (result != null) {
                    return result;
                }
                ModuleByClassLoaderKt.moduleByClassLoader.remove(key, ref);
            }
        }
        finally {
            key.setTemporaryStrongRef(null);
        }
    }
    
    public static final void clearModuleByClassLoaderCache() {
        ModuleByClassLoaderKt.moduleByClassLoader.clear();
    }
    
    static {
        moduleByClassLoader = new ConcurrentHashMap<WeakClassLoaderBox, WeakReference<RuntimeModuleData>>();
    }
}
