// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

public interface TypeConstructor extends TypeConstructorMarker
{
    @NotNull
    List<TypeParameterDescriptor> getParameters();
    
    @NotNull
    Collection<KotlinType> getSupertypes();
    
    boolean isDenotable();
    
    @Nullable
    ClassifierDescriptor getDeclarationDescriptor();
    
    @NotNull
    KotlinBuiltIns getBuiltIns();
}
