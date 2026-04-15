// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class IncompatibleVersionErrorData<T extends BinaryVersion>
{
    @NotNull
    private final T actualVersion;
    @NotNull
    private final T expectedVersion;
    @NotNull
    private final String filePath;
    @NotNull
    private final ClassId classId;
    
    public IncompatibleVersionErrorData(@NotNull final T actualVersion, @NotNull final T expectedVersion, @NotNull final String filePath, @NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull(actualVersion, "actualVersion");
        Intrinsics.checkParameterIsNotNull(expectedVersion, "expectedVersion");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        this.actualVersion = actualVersion;
        this.expectedVersion = expectedVersion;
        this.filePath = filePath;
        this.classId = classId;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.actualVersion + ", expectedVersion=" + this.expectedVersion + ", filePath=" + this.filePath + ", classId=" + this.classId + ")";
    }
    
    @Override
    public int hashCode() {
        final BinaryVersion actualVersion = this.actualVersion;
        final int n = ((actualVersion != null) ? actualVersion.hashCode() : 0) * 31;
        final BinaryVersion expectedVersion = this.expectedVersion;
        final int n2 = (n + ((expectedVersion != null) ? expectedVersion.hashCode() : 0)) * 31;
        final String filePath = this.filePath;
        final int n3 = (n2 + ((filePath != null) ? filePath.hashCode() : 0)) * 31;
        final ClassId classId = this.classId;
        return n3 + ((classId != null) ? classId.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof IncompatibleVersionErrorData) {
                final IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData)o;
                if (Intrinsics.areEqual(this.actualVersion, incompatibleVersionErrorData.actualVersion) && Intrinsics.areEqual(this.expectedVersion, incompatibleVersionErrorData.expectedVersion) && Intrinsics.areEqual(this.filePath, incompatibleVersionErrorData.filePath) && Intrinsics.areEqual(this.classId, incompatibleVersionErrorData.classId)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
