// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public final class NameResolverUtilKt
{
    @NotNull
    public static final ClassId getClassId(@NotNull final NameResolver $this$getClassId, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getClassId, "$this$getClassId");
        final ClassId fromString = ClassId.fromString($this$getClassId.getQualifiedClassName(index), $this$getClassId.isLocalClassName(index));
        Intrinsics.checkExpressionValueIsNotNull(fromString, "ClassId.fromString(getQu\u2026 isLocalClassName(index))");
        return fromString;
    }
    
    @NotNull
    public static final Name getName(@NotNull final NameResolver $this$getName, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getName, "$this$getName");
        final Name guessByFirstCharacter = Name.guessByFirstCharacter($this$getName.getString(index));
        Intrinsics.checkExpressionValueIsNotNull(guessByFirstCharacter, "Name.guessByFirstCharacter(getString(index))");
        return guessByFirstCharacter;
    }
}
