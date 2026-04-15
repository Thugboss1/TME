// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

public final class KotlinClassFinderKt
{
    @Nullable
    public static final KotlinJvmBinaryClass findKotlinClass(@NotNull final KotlinClassFinder $this$findKotlinClass, @NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull($this$findKotlinClass, "$this$findKotlinClass");
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        final KotlinClassFinder.Result kotlinClassOrContent = $this$findKotlinClass.findKotlinClassOrContent(classId);
        return (kotlinClassOrContent != null) ? kotlinClassOrContent.toKotlinJvmBinaryClass() : null;
    }
    
    @Nullable
    public static final KotlinJvmBinaryClass findKotlinClass(@NotNull final KotlinClassFinder $this$findKotlinClass, @NotNull final JavaClass javaClass) {
        Intrinsics.checkParameterIsNotNull($this$findKotlinClass, "$this$findKotlinClass");
        Intrinsics.checkParameterIsNotNull(javaClass, "javaClass");
        final KotlinClassFinder.Result kotlinClassOrContent = $this$findKotlinClass.findKotlinClassOrContent(javaClass);
        return (kotlinClassOrContent != null) ? kotlinClassOrContent.toKotlinJvmBinaryClass() : null;
    }
}
