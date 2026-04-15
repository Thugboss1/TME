// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public class ImplicitClassReceiver implements ImplicitReceiver, ThisClassReceiver
{
    private final ImplicitClassReceiver original;
    @NotNull
    private final ClassDescriptor declarationDescriptor;
    @NotNull
    private final ClassDescriptor classDescriptor;
    
    @NotNull
    @Override
    public SimpleType getType() {
        final SimpleType defaultType = this.classDescriptor.getDefaultType();
        Intrinsics.checkExpressionValueIsNotNull(defaultType, "classDescriptor.defaultType");
        return defaultType;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final ClassDescriptor classDescriptor = this.classDescriptor;
        Object o = other;
        if (!(other instanceof ImplicitClassReceiver)) {
            o = null;
        }
        final ImplicitClassReceiver implicitClassReceiver = (ImplicitClassReceiver)o;
        return Intrinsics.areEqual(classDescriptor, (implicitClassReceiver != null) ? implicitClassReceiver.classDescriptor : null);
    }
    
    @Override
    public int hashCode() {
        return this.classDescriptor.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Class{" + this.getType() + '}';
    }
    
    @NotNull
    @Override
    public final ClassDescriptor getClassDescriptor() {
        return this.classDescriptor;
    }
    
    public ImplicitClassReceiver(@NotNull final ClassDescriptor classDescriptor, @Nullable final ImplicitClassReceiver original) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        this.classDescriptor = classDescriptor;
        ImplicitClassReceiver original2 = original;
        if (original == null) {
            original2 = this;
        }
        this.original = original2;
        this.declarationDescriptor = this.classDescriptor;
    }
}
