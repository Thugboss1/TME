// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NullabilityQualifierWithMigrationStatus
{
    @NotNull
    private final NullabilityQualifier qualifier;
    private final boolean isForWarningOnly;
    
    @NotNull
    public final NullabilityQualifier getQualifier() {
        return this.qualifier;
    }
    
    public final boolean isForWarningOnly() {
        return this.isForWarningOnly;
    }
    
    public NullabilityQualifierWithMigrationStatus(@NotNull final NullabilityQualifier qualifier, final boolean isForWarningOnly) {
        Intrinsics.checkParameterIsNotNull(qualifier, "qualifier");
        this.qualifier = qualifier;
        this.isForWarningOnly = isForWarningOnly;
    }
    
    @NotNull
    public final NullabilityQualifierWithMigrationStatus copy(@NotNull final NullabilityQualifier qualifier, final boolean isForWarningOnly) {
        Intrinsics.checkParameterIsNotNull(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, isForWarningOnly);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.qualifier + ", isForWarningOnly=" + this.isForWarningOnly + ")";
    }
    
    @Override
    public int hashCode() {
        final NullabilityQualifier qualifier = this.qualifier;
        final int n = ((qualifier != null) ? qualifier.hashCode() : 0) * 31;
        int isForWarningOnly;
        if ((isForWarningOnly = (this.isForWarningOnly ? 1 : 0)) != 0) {
            isForWarningOnly = 1;
        }
        return n + isForWarningOnly;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof NullabilityQualifierWithMigrationStatus) {
                final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus)o;
                if (Intrinsics.areEqual(this.qualifier, nullabilityQualifierWithMigrationStatus.qualifier) && this.isForWarningOnly == nullabilityQualifierWithMigrationStatus.isForWarningOnly) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
