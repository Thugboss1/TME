// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

public interface FunctionDescriptor extends CallableMemberDescriptor
{
    @NotNull
    DeclarationDescriptor getContainingDeclaration();
    
    @NotNull
    FunctionDescriptor getOriginal();
    
    @Nullable
    FunctionDescriptor substitute(@NotNull final TypeSubstitutor p0);
    
    @NotNull
    Collection<? extends FunctionDescriptor> getOverriddenDescriptors();
    
    @Nullable
    FunctionDescriptor getInitialSignatureDescriptor();
    
    boolean isHiddenToOvercomeSignatureClash();
    
    boolean isOperator();
    
    boolean isInfix();
    
    boolean isInline();
    
    boolean isTailrec();
    
    boolean isHiddenForResolutionEverywhereBesideSupercalls();
    
    boolean isSuspend();
    
    @NotNull
    CopyBuilder<? extends FunctionDescriptor> newCopyBuilder();
    
    public interface CopyBuilder<D extends FunctionDescriptor>
    {
        @NotNull
        CopyBuilder<D> setOwner(@NotNull final DeclarationDescriptor p0);
        
        @NotNull
        CopyBuilder<D> setModality(@NotNull final Modality p0);
        
        @NotNull
        CopyBuilder<D> setVisibility(@NotNull final Visibility p0);
        
        @NotNull
        CopyBuilder<D> setKind(@NotNull final Kind p0);
        
        @NotNull
        CopyBuilder<D> setCopyOverrides(final boolean p0);
        
        @NotNull
        CopyBuilder<D> setName(@NotNull final Name p0);
        
        @NotNull
        CopyBuilder<D> setValueParameters(@NotNull final List<ValueParameterDescriptor> p0);
        
        @NotNull
        CopyBuilder<D> setTypeParameters(@NotNull final List<TypeParameterDescriptor> p0);
        
        @NotNull
        CopyBuilder<D> setReturnType(@NotNull final KotlinType p0);
        
        @NotNull
        CopyBuilder<D> setExtensionReceiverParameter(@Nullable final ReceiverParameterDescriptor p0);
        
        @NotNull
        CopyBuilder<D> setDispatchReceiverParameter(@Nullable final ReceiverParameterDescriptor p0);
        
        @NotNull
        CopyBuilder<D> setOriginal(@Nullable final CallableMemberDescriptor p0);
        
        @NotNull
        CopyBuilder<D> setSignatureChange();
        
        @NotNull
        CopyBuilder<D> setPreserveSourceElement();
        
        @NotNull
        CopyBuilder<D> setDropOriginalInContainingParts();
        
        @NotNull
        CopyBuilder<D> setHiddenToOvercomeSignatureClash();
        
        @NotNull
        CopyBuilder<D> setHiddenForResolutionEverywhereBesideSupercalls();
        
        @NotNull
        CopyBuilder<D> setAdditionalAnnotations(@NotNull final Annotations p0);
        
        @NotNull
        CopyBuilder<D> setSubstitution(@NotNull final TypeSubstitution p0);
        
        @Nullable
        D build();
    }
}
