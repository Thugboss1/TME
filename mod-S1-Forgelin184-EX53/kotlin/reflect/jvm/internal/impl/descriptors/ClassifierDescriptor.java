// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface ClassifierDescriptor extends DeclarationDescriptorNonRoot
{
    @NotNull
    TypeConstructor getTypeConstructor();
    
    @NotNull
    SimpleType getDefaultType();
    
    @NotNull
    ClassifierDescriptor getOriginal();
}
