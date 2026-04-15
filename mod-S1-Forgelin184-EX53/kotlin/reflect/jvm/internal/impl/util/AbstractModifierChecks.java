// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public abstract class AbstractModifierChecks
{
    @NotNull
    public abstract List<Checks> getChecks$descriptors();
    
    @NotNull
    public final CheckResult check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        for (final Checks check : this.getChecks$descriptors()) {
            if (!check.isApplicable(functionDescriptor)) {
                continue;
            }
            return check.checkAll(functionDescriptor);
        }
        return CheckResult.IllegalFunctionName.INSTANCE;
    }
}
