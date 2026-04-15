// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Collection;

public final class VisibilityUtilKt
{
    @NotNull
    public static final CallableMemberDescriptor findMemberWithMaxVisibility(@NotNull final Collection<? extends CallableMemberDescriptor> descriptors) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        final boolean b = !descriptors.isEmpty();
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        CallableMemberDescriptor descriptor = null;
        for (final CallableMemberDescriptor candidate : descriptors) {
            if (descriptor == null) {
                descriptor = candidate;
            }
            else {
                final Integer result = Visibilities.compare(descriptor.getVisibility(), candidate.getVisibility());
                if (result == null || result >= 0) {
                    continue;
                }
                descriptor = candidate;
            }
        }
        final CallableMemberDescriptor callableMemberDescriptor = descriptor;
        if (callableMemberDescriptor == null) {
            Intrinsics.throwNpe();
        }
        return callableMemberDescriptor;
    }
}
