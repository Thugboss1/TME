// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public interface TypeAliasDescriptor extends ClassifierDescriptorWithTypeParameters
{
    @NotNull
    SimpleType getUnderlyingType();
    
    @NotNull
    SimpleType getExpandedType();
    
    @Nullable
    ClassDescriptor getClassDescriptor();
}
