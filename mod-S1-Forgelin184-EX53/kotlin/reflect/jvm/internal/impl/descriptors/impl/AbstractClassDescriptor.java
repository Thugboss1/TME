// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public abstract class AbstractClassDescriptor implements ClassDescriptor
{
    private final Name name;
    protected final NotNullLazyValue<SimpleType> defaultType;
    private final NotNullLazyValue<MemberScope> unsubstitutedInnerClassesScope;
    private final NotNullLazyValue<ReceiverParameterDescriptor> thisAsReceiverParameter;
    
    public AbstractClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final Name name) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        this.name = name;
        this.defaultType = storageManager.createLazyValue((Function0<? extends SimpleType>)new Function0<SimpleType>() {
            @Override
            public SimpleType invoke() {
                return TypeUtils.makeUnsubstitutedType(AbstractClassDescriptor.this, AbstractClassDescriptor.this.getUnsubstitutedMemberScope());
            }
        });
        this.unsubstitutedInnerClassesScope = storageManager.createLazyValue((Function0<? extends MemberScope>)new Function0<MemberScope>() {
            @Override
            public MemberScope invoke() {
                return new InnerClassesScopeWrapper(AbstractClassDescriptor.this.getUnsubstitutedMemberScope());
            }
        });
        this.thisAsReceiverParameter = storageManager.createLazyValue((Function0<? extends ReceiverParameterDescriptor>)new Function0<ReceiverParameterDescriptor>() {
            @Override
            public ReceiverParameterDescriptor invoke() {
                return new LazyClassReceiverParameterDescriptor(AbstractClassDescriptor.this);
            }
        });
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.name;
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        return name;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getOriginal() {
        if (this == null) {
            $$$reportNull$$$0(3);
        }
        return this;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedInnerClassesScope() {
        final MemberScope memberScope = this.unsubstitutedInnerClassesScope.invoke();
        if (memberScope == null) {
            $$$reportNull$$$0(4);
        }
        return memberScope;
    }
    
    @NotNull
    @Override
    public ReceiverParameterDescriptor getThisAsReceiverParameter() {
        final ReceiverParameterDescriptor receiverParameterDescriptor = this.thisAsReceiverParameter.invoke();
        if (receiverParameterDescriptor == null) {
            $$$reportNull$$$0(5);
        }
        return receiverParameterDescriptor;
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(8);
        }
        if (typeSubstitution.isEmpty()) {
            final MemberScope unsubstitutedMemberScope = this.getUnsubstitutedMemberScope();
            if (unsubstitutedMemberScope == null) {
                $$$reportNull$$$0(9);
            }
            return unsubstitutedMemberScope;
        }
        final TypeSubstitutor substitutor = TypeSubstitutor.create(typeSubstitution);
        return new SubstitutingScope(this.getUnsubstitutedMemberScope(), substitutor);
    }
    
    @NotNull
    @Override
    public ClassDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(10);
        }
        if (substitutor.isEmpty()) {
            if (this == null) {
                $$$reportNull$$$0(11);
            }
            return this;
        }
        return new LazySubstitutingClassDescriptor(this, substitutor);
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final SimpleType simpleType = this.defaultType.invoke();
        if (simpleType == null) {
            $$$reportNull$$$0(12);
        }
        return simpleType;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitClassDescriptor(this, data);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 2,  3,  4,  5,  7,  9,  11,  12 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "storageManager";
                break;
            }
            case 1: {
                array[0] = "name";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 9:
            case 11:
            case 12: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            }
            case 6: {
                array[0] = "typeArguments";
                break;
            }
            case 8: {
                array[0] = "typeSubstitution";
                break;
            }
            case 10: {
                array[0] = "substitutor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            }
            case 2: {
                array[1] = "getName";
                break;
            }
            case 3: {
                array[1] = "getOriginal";
                break;
            }
            case 4: {
                array[1] = "getUnsubstitutedInnerClassesScope";
                break;
            }
            case 5: {
                array[1] = "getThisAsReceiverParameter";
                break;
            }
            case 7:
            case 9: {
                array[1] = "getMemberScope";
                break;
            }
            case 11: {
                array[1] = "substitute";
                break;
            }
            case 12: {
                array[1] = "getDefaultType";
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
            case 5:
            case 7:
            case 9:
            case 11:
            case 12: {
                break;
            }
            case 6:
            case 8: {
                array[2] = "getMemberScope";
                break;
            }
            case 10: {
                array[2] = "substitute";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  4,  5,  7,  9,  11,  12 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 2,  3,  4,  5,  7,  9,  11,  12 -> new IllegalStateException(format);
        };
    }
}
