// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class PrimitiveTypeUtilKt
{
    @NotNull
    public static final Collection<KotlinType> getAllSignedLiteralTypes(@NotNull final ModuleDescriptor $this$allSignedLiteralTypes) {
        Intrinsics.checkParameterIsNotNull($this$allSignedLiteralTypes, "$this$allSignedLiteralTypes");
        return (Collection)CollectionsKt__CollectionsKt.listOf(new SimpleType[] { $this$allSignedLiteralTypes.getBuiltIns().getIntType(), $this$allSignedLiteralTypes.getBuiltIns().getLongType(), $this$allSignedLiteralTypes.getBuiltIns().getByteType(), $this$allSignedLiteralTypes.getBuiltIns().getShortType() });
    }
}
