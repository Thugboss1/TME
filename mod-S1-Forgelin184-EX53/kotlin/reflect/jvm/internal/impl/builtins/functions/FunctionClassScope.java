// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;

public final class FunctionClassScope extends GivenFunctionsMemberScope
{
    @NotNull
    @Override
    protected List<FunctionDescriptor> computeDeclaredFunctions() {
        final ClassDescriptor containingClass = this.getContainingClass();
        if (containingClass == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        }
        return switch (FunctionClassScope$WhenMappings.$EnumSwitchMapping$0[((FunctionClassDescriptor)containingClass).getFunctionKind().ordinal()]) {
            case 1 -> CollectionsKt__CollectionsJVMKt.listOf(FunctionInvokeDescriptor.Factory.create((FunctionClassDescriptor)this.getContainingClass(), false));
            case 2 -> CollectionsKt__CollectionsJVMKt.listOf(FunctionInvokeDescriptor.Factory.create((FunctionClassDescriptor)this.getContainingClass(), true));
            default -> CollectionsKt__CollectionsKt.emptyList();
        };
    }
    
    public FunctionClassScope(@NotNull final StorageManager storageManager, @NotNull final FunctionClassDescriptor containingClass) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(containingClass, "containingClass");
        super(storageManager, containingClass);
    }
}
