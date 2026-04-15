// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

public final class KotlinJvmBinarySourceElement implements DeserializedContainerSource
{
    @NotNull
    private final KotlinJvmBinaryClass binaryClass;
    @Nullable
    private final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility;
    private final boolean isPreReleaseInvisible;
    
    @NotNull
    @Override
    public String getPresentableString() {
        return "Class '" + this.binaryClass.getClassId().asSingleFqName().asString() + '\'';
    }
    
    @NotNull
    @Override
    public SourceFile getContainingFile() {
        final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE_FILE, "SourceFile.NO_SOURCE_FILE");
        return no_SOURCE_FILE;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + this.binaryClass;
    }
    
    @NotNull
    public final KotlinJvmBinaryClass getBinaryClass() {
        return this.binaryClass;
    }
    
    public KotlinJvmBinarySourceElement(@NotNull final KotlinJvmBinaryClass binaryClass, @Nullable final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility, final boolean isPreReleaseInvisible) {
        Intrinsics.checkParameterIsNotNull(binaryClass, "binaryClass");
        this.binaryClass = binaryClass;
        this.incompatibility = incompatibility;
        this.isPreReleaseInvisible = isPreReleaseInvisible;
    }
}
