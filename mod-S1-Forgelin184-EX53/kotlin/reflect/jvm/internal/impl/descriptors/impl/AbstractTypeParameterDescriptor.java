// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.Collections;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public abstract class AbstractTypeParameterDescriptor extends DeclarationDescriptorNonRootImpl implements TypeParameterDescriptor
{
    private final Variance variance;
    private final boolean reified;
    private final int index;
    private final NotNullLazyValue<TypeConstructor> typeConstructor;
    private final NotNullLazyValue<SimpleType> defaultType;
    
    protected AbstractTypeParameterDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final Variance variance, final boolean isReified, final int index, @NotNull final SourceElement source, @NotNull final SupertypeLoopChecker supertypeLoopChecker) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration == null) {
            $$$reportNull$$$0(1);
        }
        if (annotations == null) {
            $$$reportNull$$$0(2);
        }
        if (name == null) {
            $$$reportNull$$$0(3);
        }
        if (variance == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        if (supertypeLoopChecker == null) {
            $$$reportNull$$$0(6);
        }
        super(containingDeclaration, annotations, name, source);
        this.variance = variance;
        this.reified = isReified;
        this.index = index;
        this.typeConstructor = storageManager.createLazyValue((Function0<? extends TypeConstructor>)new Function0<TypeConstructor>() {
            @Override
            public TypeConstructor invoke() {
                return new TypeParameterTypeConstructor(storageManager, supertypeLoopChecker);
            }
        });
        this.defaultType = storageManager.createLazyValue((Function0<? extends SimpleType>)new Function0<SimpleType>() {
            @Override
            public SimpleType invoke() {
                return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(Annotations.Companion.getEMPTY(), AbstractTypeParameterDescriptor.this.getTypeConstructor(), Collections.emptyList(), false, new LazyScopeAdapter(storageManager.createLazyValue((Function0<? extends MemberScope>)new Function0<MemberScope>() {
                    @Override
                    public MemberScope invoke() {
                        return TypeIntersectionScope.create("Scope for type parameter " + name.asString(), AbstractTypeParameterDescriptor.this.getUpperBounds());
                    }
                })));
            }
        });
    }
    
    protected abstract void reportSupertypeLoopError(@NotNull final KotlinType p0);
    
    @NotNull
    protected abstract List<KotlinType> resolveUpperBounds();
    
    @NotNull
    @Override
    public Variance getVariance() {
        final Variance variance = this.variance;
        if (variance == null) {
            $$$reportNull$$$0(7);
        }
        return variance;
    }
    
    @Override
    public boolean isReified() {
        return this.reified;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public boolean isCapturedFromOuterDeclaration() {
        return false;
    }
    
    @NotNull
    @Override
    public List<KotlinType> getUpperBounds() {
        final List<KotlinType> supertypes = ((TypeParameterTypeConstructor)this.getTypeConstructor()).getSupertypes();
        if (supertypes == null) {
            $$$reportNull$$$0(8);
        }
        return supertypes;
    }
    
    @NotNull
    @Override
    public final TypeConstructor getTypeConstructor() {
        final TypeConstructor typeConstructor = this.typeConstructor.invoke();
        if (typeConstructor == null) {
            $$$reportNull$$$0(9);
        }
        return typeConstructor;
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final SimpleType simpleType = this.defaultType.invoke();
        if (simpleType == null) {
            $$$reportNull$$$0(10);
        }
        return simpleType;
    }
    
    @NotNull
    @Override
    public TypeParameterDescriptor getOriginal() {
        final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)super.getOriginal();
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(11);
        }
        return typeParameterDescriptor;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitTypeParameterDescriptor(this, data);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 7,  8,  9,  10,  11 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "storageManager";
                break;
            }
            case 1: {
                array[0] = "containingDeclaration";
                break;
            }
            case 2: {
                array[0] = "annotations";
                break;
            }
            case 3: {
                array[0] = "name";
                break;
            }
            case 4: {
                array[0] = "variance";
                break;
            }
            case 5: {
                array[0] = "source";
                break;
            }
            case 6: {
                array[0] = "supertypeLoopChecker";
                break;
            }
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            }
            case 7: {
                array[1] = "getVariance";
                break;
            }
            case 8: {
                array[1] = "getUpperBounds";
                break;
            }
            case 9: {
                array[1] = "getTypeConstructor";
                break;
            }
            case 10: {
                array[1] = "getDefaultType";
                break;
            }
            case 11: {
                array[1] = "getOriginal";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 7,  8,  9,  10,  11 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 7,  8,  9,  10,  11 -> new IllegalStateException(format);
        };
    }
    
    private class TypeParameterTypeConstructor extends AbstractTypeConstructor
    {
        private final SupertypeLoopChecker supertypeLoopChecker;
        
        public TypeParameterTypeConstructor(final StorageManager storageManager, final SupertypeLoopChecker supertypeLoopChecker) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            super(storageManager);
            this.supertypeLoopChecker = supertypeLoopChecker;
        }
        
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            final List<KotlinType> resolveUpperBounds = AbstractTypeParameterDescriptor.this.resolveUpperBounds();
            if (resolveUpperBounds == null) {
                $$$reportNull$$$0(1);
            }
            return resolveUpperBounds;
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            final List<Object> emptyList = (List<Object>)Collections.emptyList();
            if (emptyList == null) {
                $$$reportNull$$$0(2);
            }
            return (List<TypeParameterDescriptor>)emptyList;
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public ClassifierDescriptor getDeclarationDescriptor() {
            final AbstractTypeParameterDescriptor this$0 = AbstractTypeParameterDescriptor.this;
            if (this$0 == null) {
                $$$reportNull$$$0(3);
            }
            return this$0;
        }
        
        @NotNull
        @Override
        public KotlinBuiltIns getBuiltIns() {
            final KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(AbstractTypeParameterDescriptor.this);
            if (builtIns == null) {
                $$$reportNull$$$0(4);
            }
            return builtIns;
        }
        
        @Override
        public String toString() {
            return AbstractTypeParameterDescriptor.this.getName().toString();
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            final SupertypeLoopChecker supertypeLoopChecker = this.supertypeLoopChecker;
            if (supertypeLoopChecker == null) {
                $$$reportNull$$$0(5);
            }
            return supertypeLoopChecker;
        }
        
        @Override
        protected void reportSupertypeLoopError(@NotNull final KotlinType type) {
            if (type == null) {
                $$$reportNull$$$0(6);
            }
            AbstractTypeParameterDescriptor.this.reportSupertypeLoopError(type);
        }
        
        @Nullable
        @Override
        protected KotlinType defaultSupertypeIfEmpty() {
            return ErrorUtils.createErrorType("Cyclic upper bounds");
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 1,  2,  3,  4,  5 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1:
                case 2:
                case 3:
                case 4:
                case 5: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                }
                case 6: {
                    array[0] = "type";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                }
                case 1: {
                    array[1] = "computeSupertypes";
                    break;
                }
                case 2: {
                    array[1] = "getParameters";
                    break;
                }
                case 3: {
                    array[1] = "getDeclarationDescriptor";
                    break;
                }
                case 4: {
                    array[1] = "getBuiltIns";
                    break;
                }
                case 5: {
                    array[1] = "getSupertypeLoopChecker";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 1:
                case 2:
                case 3:
                case 4:
                case 5: {
                    break;
                }
                case 6: {
                    array[2] = "reportSupertypeLoopError";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1,  2,  3,  4,  5 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 1,  2,  3,  4,  5 -> new IllegalStateException(format);
            };
        }
    }
}
