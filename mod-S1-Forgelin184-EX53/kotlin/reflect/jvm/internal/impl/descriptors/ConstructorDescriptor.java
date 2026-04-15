// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public interface ConstructorDescriptor extends FunctionDescriptor
{
    @NotNull
    List<TypeParameterDescriptor> getTypeParameters();
    
    @NotNull
    KotlinType getReturnType();
    
    @NotNull
    ClassifierDescriptorWithTypeParameters getContainingDeclaration();
    
    @NotNull
    ClassDescriptor getConstructedClass();
    
    @Nullable
    ConstructorDescriptor substitute(@NotNull final TypeSubstitutor p0);
    
    boolean isPrimary();
}
