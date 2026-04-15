// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public abstract class NonReportingOverrideStrategy extends OverridingStrategy
{
    @Override
    public void overrideConflict(@NotNull final CallableMemberDescriptor fromSuper, @NotNull final CallableMemberDescriptor fromCurrent) {
        Intrinsics.checkParameterIsNotNull(fromSuper, "fromSuper");
        Intrinsics.checkParameterIsNotNull(fromCurrent, "fromCurrent");
        this.conflict(fromSuper, fromCurrent);
    }
    
    @Override
    public void inheritanceConflict(@NotNull final CallableMemberDescriptor first, @NotNull final CallableMemberDescriptor second) {
        Intrinsics.checkParameterIsNotNull(first, "first");
        Intrinsics.checkParameterIsNotNull(second, "second");
        this.conflict(first, second);
    }
    
    protected abstract void conflict(@NotNull final CallableMemberDescriptor p0, @NotNull final CallableMemberDescriptor p1);
}
