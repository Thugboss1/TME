// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters
{
    @NotNull
    MemberScope getMemberScope(@NotNull final TypeSubstitution p0);
    
    @NotNull
    MemberScope getUnsubstitutedMemberScope();
    
    @NotNull
    MemberScope getUnsubstitutedInnerClassesScope();
    
    @NotNull
    MemberScope getStaticScope();
    
    @NotNull
    Collection<ClassConstructorDescriptor> getConstructors();
    
    @NotNull
    DeclarationDescriptor getContainingDeclaration();
    
    @NotNull
    SimpleType getDefaultType();
    
    @Nullable
    ClassDescriptor getCompanionObjectDescriptor();
    
    @NotNull
    ClassKind getKind();
    
    @NotNull
    Modality getModality();
    
    @NotNull
    Visibility getVisibility();
    
    boolean isCompanionObject();
    
    boolean isData();
    
    boolean isInline();
    
    @NotNull
    ReceiverParameterDescriptor getThisAsReceiverParameter();
    
    @Nullable
    ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor();
    
    @NotNull
    List<TypeParameterDescriptor> getDeclaredTypeParameters();
    
    @NotNull
    Collection<ClassDescriptor> getSealedSubclasses();
    
    @NotNull
    ClassDescriptor getOriginal();
}
