// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.components;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003" }, d2 = { "toRuntimeFqName", "", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "descriptors.runtime" })
public final class ReflectKotlinClassFinderKt
{
    private static final String toRuntimeFqName(@NotNull final ClassId $this$toRuntimeFqName) {
        final String string = $this$toRuntimeFqName.getRelativeClassName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "relativeClassName.asString()");
        final String className = StringsKt__StringsJVMKt.replace$default(string, '.', '$', false, 4, null);
        final FqName packageFqName = $this$toRuntimeFqName.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(packageFqName, "packageFqName");
        return packageFqName.isRoot() ? className : new StringBuilder().append($this$toRuntimeFqName.getPackageFqName()).append('.').append(className).toString();
    }
}
