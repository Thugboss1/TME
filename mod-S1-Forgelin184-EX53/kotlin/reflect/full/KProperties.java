// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import kotlin.reflect.KProperty2;
import org.jetbrains.annotations.Nullable;
import kotlin.SinceKotlin;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty1;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0007\u001a/\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0003*\u0010\u0012\u0004\u0012\u0002H\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "getExtensionDelegate", "", "Lkotlin/reflect/KProperty1;", "D", "Lkotlin/reflect/KProperty2;", "receiver", "(Lkotlin/reflect/KProperty2;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
@JvmName(name = "KProperties")
public final class KProperties
{
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final Object getExtensionDelegate(@NotNull final KProperty1<?, ?> $this$getExtensionDelegate) {
        Intrinsics.checkParameterIsNotNull($this$getExtensionDelegate, "$this$getExtensionDelegate");
        return $this$getExtensionDelegate.getDelegate(KPropertyImpl.Companion.getEXTENSION_PROPERTY_DELEGATE());
    }
    
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final <D> Object getExtensionDelegate(@NotNull final KProperty2<D, ?, ?> $this$getExtensionDelegate, final D receiver) {
        Intrinsics.checkParameterIsNotNull($this$getExtensionDelegate, "$this$getExtensionDelegate");
        return $this$getExtensionDelegate.getDelegate(receiver, KPropertyImpl.Companion.getEXTENSION_PROPERTY_DELEGATE());
    }
}
