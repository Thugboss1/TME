// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0007J\u0012\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0005R\u0018\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/MaterialRegistries;", "", "()V", "registries", "", "Lnet/ndrei/teslacorelib/MaterialRegistry;", "getRegistries", "", "registerRegistry", "", "registry", "tesla-core-lib" })
public final class MaterialRegistries
{
    private static final List<MaterialRegistry<?>> registries;
    public static final MaterialRegistries INSTANCE;
    
    public final boolean registerRegistry(@NotNull final MaterialRegistry<?> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        return MaterialRegistries.registries.add(registry);
    }
    
    @NotNull
    public final List<MaterialRegistry<?>> getRegistries() {
        return CollectionsKt.toList((Iterable)MaterialRegistries.registries);
    }
    
    private MaterialRegistries() {
    }
    
    static {
        INSTANCE = new MaterialRegistries();
        registries = new ArrayList<MaterialRegistry<?>>();
    }
}
