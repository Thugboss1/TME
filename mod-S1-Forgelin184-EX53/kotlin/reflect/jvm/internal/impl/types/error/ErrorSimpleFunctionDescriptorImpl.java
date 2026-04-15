// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;

public class ErrorSimpleFunctionDescriptorImpl extends SimpleFunctionDescriptorImpl
{
    private final ErrorUtils.ErrorScope ownerScope;
    
    public ErrorSimpleFunctionDescriptorImpl(@NotNull final ClassDescriptor containingDeclaration, @NotNull final ErrorUtils.ErrorScope ownerScope) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (ownerScope == null) {
            $$$reportNull$$$0(1);
        }
        super(containingDeclaration, null, Annotations.Companion.getEMPTY(), Name.special("<ERROR FUNCTION>"), CallableMemberDescriptor.Kind.DECLARATION, SourceElement.NO_SOURCE);
        this.ownerScope = ownerScope;
    }
    
    @NotNull
    @Override
    protected FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (newOwner == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (annotations == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        if (this == null) {
            $$$reportNull$$$0(6);
        }
        return this;
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final Visibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        if (this == null) {
            $$$reportNull$$$0(7);
        }
        return this;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder() {
        return new FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor>() {
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setOwner(@NotNull final DeclarationDescriptor owner) {
                if (owner == null) {
                    $$$reportNull$$$0(0);
                }
                if (this == null) {
                    $$$reportNull$$$0(1);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setModality(@NotNull final Modality modality) {
                if (modality == null) {
                    $$$reportNull$$$0(2);
                }
                if (this == null) {
                    $$$reportNull$$$0(3);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setVisibility(@NotNull final Visibility visibility) {
                if (visibility == null) {
                    $$$reportNull$$$0(4);
                }
                if (this == null) {
                    $$$reportNull$$$0(5);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setKind(@NotNull final CallableMemberDescriptor.Kind kind) {
                if (kind == null) {
                    $$$reportNull$$$0(6);
                }
                if (this == null) {
                    $$$reportNull$$$0(7);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setCopyOverrides(final boolean copyOverrides) {
                if (this == null) {
                    $$$reportNull$$$0(8);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setName(@NotNull final Name name) {
                if (name == null) {
                    $$$reportNull$$$0(9);
                }
                if (this == null) {
                    $$$reportNull$$$0(10);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setValueParameters(@NotNull final List<ValueParameterDescriptor> parameters) {
                if (parameters == null) {
                    $$$reportNull$$$0(11);
                }
                if (this == null) {
                    $$$reportNull$$$0(12);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setSubstitution(@NotNull final TypeSubstitution substitution) {
                if (substitution == null) {
                    $$$reportNull$$$0(13);
                }
                if (this == null) {
                    $$$reportNull$$$0(14);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setTypeParameters(@NotNull final List<TypeParameterDescriptor> parameters) {
                if (parameters == null) {
                    $$$reportNull$$$0(17);
                }
                if (this == null) {
                    $$$reportNull$$$0(18);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setReturnType(@NotNull final KotlinType type) {
                if (type == null) {
                    $$$reportNull$$$0(19);
                }
                if (this == null) {
                    $$$reportNull$$$0(20);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setExtensionReceiverParameter(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter) {
                if (this == null) {
                    $$$reportNull$$$0(21);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setDispatchReceiverParameter(@Nullable final ReceiverParameterDescriptor dispatchReceiverParameter) {
                if (this == null) {
                    $$$reportNull$$$0(22);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setOriginal(@Nullable final CallableMemberDescriptor original) {
                if (this == null) {
                    $$$reportNull$$$0(23);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setSignatureChange() {
                if (this == null) {
                    $$$reportNull$$$0(24);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setPreserveSourceElement() {
                if (this == null) {
                    $$$reportNull$$$0(25);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setDropOriginalInContainingParts() {
                if (this == null) {
                    $$$reportNull$$$0(26);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setHiddenToOvercomeSignatureClash() {
                if (this == null) {
                    $$$reportNull$$$0(27);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setHiddenForResolutionEverywhereBesideSupercalls() {
                if (this == null) {
                    $$$reportNull$$$0(28);
                }
                return this;
            }
            
            @NotNull
            @Override
            public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setAdditionalAnnotations(@NotNull final Annotations additionalAnnotations) {
                if (additionalAnnotations == null) {
                    $$$reportNull$$$0(29);
                }
                if (this == null) {
                    $$$reportNull$$$0(30);
                }
                return this;
            }
            
            @Nullable
            @Override
            public SimpleFunctionDescriptor build() {
                return ErrorSimpleFunctionDescriptorImpl.this;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] array = new Object[switch (n) {
                    default -> 3;
                    case 1,  3,  5,  7,  8,  10,  12,  14,  16,  
                         18,  20,  21,  22,  23,  24,  25,  26,  
                         27,  28,  30 -> 2;
                }];
                switch (n) {
                    default: {
                        array[0] = "owner";
                        break;
                    }
                    case 1:
                    case 3:
                    case 5:
                    case 7:
                    case 8:
                    case 10:
                    case 12:
                    case 14:
                    case 16:
                    case 18:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 30: {
                        array[0] = "kotlin/reflect/jvm/internal/impl/types/error/ErrorSimpleFunctionDescriptorImpl$1";
                        break;
                    }
                    case 2: {
                        array[0] = "modality";
                        break;
                    }
                    case 4: {
                        array[0] = "visibility";
                        break;
                    }
                    case 6: {
                        array[0] = "kind";
                        break;
                    }
                    case 9: {
                        array[0] = "name";
                        break;
                    }
                    case 11:
                    case 17: {
                        array[0] = "parameters";
                        break;
                    }
                    case 13: {
                        array[0] = "substitution";
                        break;
                    }
                    case 15: {
                        array[0] = "userDataKey";
                        break;
                    }
                    case 19: {
                        array[0] = "type";
                        break;
                    }
                    case 29: {
                        array[0] = "additionalAnnotations";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[1] = "kotlin/reflect/jvm/internal/impl/types/error/ErrorSimpleFunctionDescriptorImpl$1";
                        break;
                    }
                    case 1: {
                        array[1] = "setOwner";
                        break;
                    }
                    case 3: {
                        array[1] = "setModality";
                        break;
                    }
                    case 5: {
                        array[1] = "setVisibility";
                        break;
                    }
                    case 7: {
                        array[1] = "setKind";
                        break;
                    }
                    case 8: {
                        array[1] = "setCopyOverrides";
                        break;
                    }
                    case 10: {
                        array[1] = "setName";
                        break;
                    }
                    case 12: {
                        array[1] = "setValueParameters";
                        break;
                    }
                    case 14: {
                        array[1] = "setSubstitution";
                        break;
                    }
                    case 16: {
                        array[1] = "putUserData";
                        break;
                    }
                    case 18: {
                        array[1] = "setTypeParameters";
                        break;
                    }
                    case 20: {
                        array[1] = "setReturnType";
                        break;
                    }
                    case 21: {
                        array[1] = "setExtensionReceiverParameter";
                        break;
                    }
                    case 22: {
                        array[1] = "setDispatchReceiverParameter";
                        break;
                    }
                    case 23: {
                        array[1] = "setOriginal";
                        break;
                    }
                    case 24: {
                        array[1] = "setSignatureChange";
                        break;
                    }
                    case 25: {
                        array[1] = "setPreserveSourceElement";
                        break;
                    }
                    case 26: {
                        array[1] = "setDropOriginalInContainingParts";
                        break;
                    }
                    case 27: {
                        array[1] = "setHiddenToOvercomeSignatureClash";
                        break;
                    }
                    case 28: {
                        array[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                        break;
                    }
                    case 30: {
                        array[1] = "setAdditionalAnnotations";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[2] = "setOwner";
                        break;
                    }
                    case 1:
                    case 3:
                    case 5:
                    case 7:
                    case 8:
                    case 10:
                    case 12:
                    case 14:
                    case 16:
                    case 18:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 30: {
                        break;
                    }
                    case 2: {
                        array[2] = "setModality";
                        break;
                    }
                    case 4: {
                        array[2] = "setVisibility";
                        break;
                    }
                    case 6: {
                        array[2] = "setKind";
                        break;
                    }
                    case 9: {
                        array[2] = "setName";
                        break;
                    }
                    case 11: {
                        array[2] = "setValueParameters";
                        break;
                    }
                    case 13: {
                        array[2] = "setSubstitution";
                        break;
                    }
                    case 15: {
                        array[2] = "putUserData";
                        break;
                    }
                    case 17: {
                        array[2] = "setTypeParameters";
                        break;
                    }
                    case 19: {
                        array[2] = "setReturnType";
                        break;
                    }
                    case 29: {
                        array[2] = "setAdditionalAnnotations";
                        break;
                    }
                }
                final String format = String.format(switch (n) {
                    default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    case 1,  3,  5,  7,  8,  10,  12,  14,  16,  
                         18,  20,  21,  22,  23,  24,  25,  26,  
                         27,  28,  30 -> "@NotNull method %s.%s must not return null";
                }, array);
                throw switch (n) {
                    default -> new IllegalArgumentException(format);
                    case 1,  3,  5,  7,  8,  10,  12,  14,  16,  
                         18,  20,  21,  22,  23,  24,  25,  26,  
                         27,  28,  30 -> new IllegalStateException(format);
                };
            }
        };
    }
    
    @Override
    public boolean isSuspend() {
        return false;
    }
    
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return null;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(8);
        }
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 6,  7 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1: {
                array[0] = "ownerScope";
                break;
            }
            case 2: {
                array[0] = "newOwner";
                break;
            }
            case 3: {
                array[0] = "kind";
                break;
            }
            case 4: {
                array[0] = "annotations";
                break;
            }
            case 5: {
                array[0] = "source";
                break;
            }
            case 6:
            case 7: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/error/ErrorSimpleFunctionDescriptorImpl";
                break;
            }
            case 8: {
                array[0] = "overriddenDescriptors";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/error/ErrorSimpleFunctionDescriptorImpl";
                break;
            }
            case 6: {
                array[1] = "createSubstitutedCopy";
                break;
            }
            case 7: {
                array[1] = "copy";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5: {
                array[2] = "createSubstitutedCopy";
                break;
            }
            case 6:
            case 7: {
                break;
            }
            case 8: {
                array[2] = "setOverriddenDescriptors";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 6,  7 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 6,  7 -> new IllegalStateException(format);
        };
    }
}
