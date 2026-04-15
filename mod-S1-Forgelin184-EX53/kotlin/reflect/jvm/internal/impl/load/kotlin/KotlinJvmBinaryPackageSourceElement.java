// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;

public final class KotlinJvmBinaryPackageSourceElement implements SourceElement
{
    private final LazyJavaPackageFragment packageFragment;
    
    @NotNull
    @Override
    public String toString() {
        return this.packageFragment + ": " + this.packageFragment.getBinaryClasses$descriptors_jvm().keySet();
    }
    
    @NotNull
    @Override
    public SourceFile getContainingFile() {
        final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE_FILE, "SourceFile.NO_SOURCE_FILE");
        return no_SOURCE_FILE;
    }
    
    public KotlinJvmBinaryPackageSourceElement(@NotNull final LazyJavaPackageFragment packageFragment) {
        Intrinsics.checkParameterIsNotNull(packageFragment, "packageFragment");
        this.packageFragment = packageFragment;
    }
}
