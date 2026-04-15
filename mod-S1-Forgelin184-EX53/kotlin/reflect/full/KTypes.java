// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.SinceKotlin;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KType;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¨\u0006\u0007" }, d2 = { "isSubtypeOf", "", "Lkotlin/reflect/KType;", "other", "isSupertypeOf", "withNullability", "nullable", "kotlin-reflection" })
@JvmName(name = "KTypes")
public final class KTypes
{
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final KType withNullability(@NotNull final KType $this$withNullability, final boolean nullable) {
        Intrinsics.checkParameterIsNotNull($this$withNullability, "$this$withNullability");
        if ($this$withNullability.isMarkedNullable()) {
            KType kType;
            if (nullable) {
                kType = $this$withNullability;
            }
            else {
                final KotlinType notNullable = TypeUtils.makeNotNullable(((KTypeImpl)$this$withNullability).getType());
                Intrinsics.checkExpressionValueIsNotNull(notNullable, "TypeUtils.makeNotNullabl\u2026(this as KTypeImpl).type)");
                kType = new KTypeImpl(notNullable, (Function0<? extends Type>)new KTypes$withNullability.KTypes$withNullability$1($this$withNullability));
            }
            return kType;
        }
        final KotlinType kotlinType = ((KTypeImpl)$this$withNullability).getType();
        if (FlexibleTypesKt.isFlexible(kotlinType)) {
            final KotlinType nullableAsSpecified = TypeUtils.makeNullableAsSpecified(kotlinType, nullable);
            Intrinsics.checkExpressionValueIsNotNull(nullableAsSpecified, "TypeUtils.makeNullableAs\u2026ied(kotlinType, nullable)");
            return new KTypeImpl(nullableAsSpecified, (Function0<? extends Type>)new KTypes$withNullability.KTypes$withNullability$2($this$withNullability));
        }
        KType kType2;
        if (!nullable) {
            kType2 = $this$withNullability;
        }
        else {
            final KotlinType nullable2 = TypeUtils.makeNullable(kotlinType);
            Intrinsics.checkExpressionValueIsNotNull(nullable2, "TypeUtils.makeNullable(kotlinType)");
            kType2 = new KTypeImpl(nullable2, (Function0<? extends Type>)new KTypes$withNullability.KTypes$withNullability$3($this$withNullability));
        }
        return kType2;
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSubtypeOf(@NotNull final KType $this$isSubtypeOf, @NotNull final KType other) {
        Intrinsics.checkParameterIsNotNull($this$isSubtypeOf, "$this$isSubtypeOf");
        Intrinsics.checkParameterIsNotNull(other, "other");
        return TypeUtilsKt.isSubtypeOf(((KTypeImpl)$this$isSubtypeOf).getType(), ((KTypeImpl)other).getType());
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSupertypeOf(@NotNull final KType $this$isSupertypeOf, @NotNull final KType other) {
        Intrinsics.checkParameterIsNotNull($this$isSupertypeOf, "$this$isSupertypeOf");
        Intrinsics.checkParameterIsNotNull(other, "other");
        return isSubtypeOf(other, $this$isSupertypeOf);
    }
}
