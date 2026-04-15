// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Iterator;
import java.util.HashSet;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public class EnumEntrySyntheticClassDescriptor extends ClassDescriptorBase
{
    private final TypeConstructor typeConstructor;
    private final MemberScope scope;
    private final NotNullLazyValue<Set<Name>> enumMemberNames;
    private final Annotations annotations;
    
    @NotNull
    public static EnumEntrySyntheticClassDescriptor create(@NotNull final StorageManager storageManager, @NotNull final ClassDescriptor enumClass, @NotNull final Name name, @NotNull final NotNullLazyValue<Set<Name>> enumMemberNames, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (enumClass == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (enumMemberNames == null) {
            $$$reportNull$$$0(3);
        }
        if (annotations == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        final KotlinType enumType = enumClass.getDefaultType();
        return new EnumEntrySyntheticClassDescriptor(storageManager, enumClass, enumType, name, enumMemberNames, annotations, source);
    }
    
    private EnumEntrySyntheticClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final ClassDescriptor containingClass, @NotNull final KotlinType supertype, @NotNull final Name name, @NotNull final NotNullLazyValue<Set<Name>> enumMemberNames, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (storageManager == null) {
            $$$reportNull$$$0(6);
        }
        if (containingClass == null) {
            $$$reportNull$$$0(7);
        }
        if (supertype == null) {
            $$$reportNull$$$0(8);
        }
        if (name == null) {
            $$$reportNull$$$0(9);
        }
        if (enumMemberNames == null) {
            $$$reportNull$$$0(10);
        }
        if (annotations == null) {
            $$$reportNull$$$0(11);
        }
        if (source == null) {
            $$$reportNull$$$0(12);
        }
        super(storageManager, containingClass, name, source, false);
        assert containingClass.getKind() == ClassKind.ENUM_CLASS;
        this.annotations = annotations;
        this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), Collections.singleton(supertype), storageManager);
        this.scope = new EnumEntryScope(storageManager);
        this.enumMemberNames = enumMemberNames;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        final MemberScope scope = this.scope;
        if (scope == null) {
            $$$reportNull$$$0(13);
        }
        return scope;
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        final MemberScope.Empty instance = MemberScope.Empty.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(14);
        }
        return instance;
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors() {
        final List<Object> emptyList = Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(15);
        }
        return (Collection<ClassConstructorDescriptor>)emptyList;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor typeConstructor = this.typeConstructor;
        if (typeConstructor == null) {
            $$$reportNull$$$0(16);
        }
        return typeConstructor;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        final ClassKind enum_ENTRY = ClassKind.ENUM_ENTRY;
        if (enum_ENTRY == null) {
            $$$reportNull$$$0(17);
        }
        return enum_ENTRY;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality final1 = Modality.FINAL;
        if (final1 == null) {
            $$$reportNull$$$0(18);
        }
        return final1;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility public1 = Visibilities.PUBLIC;
        if (public1 == null) {
            $$$reportNull$$$0(19);
        }
        return public1;
    }
    
    @Override
    public boolean isInner() {
        return false;
    }
    
    @Override
    public boolean isData() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return null;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations annotations = this.annotations;
        if (annotations == null) {
            $$$reportNull$$$0(20);
        }
        return annotations;
    }
    
    @Override
    public String toString() {
        return "enum entry " + this.getName();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(21);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        final List<Object> emptyList = Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(22);
        }
        return (Collection<ClassDescriptor>)emptyList;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 13,  14,  15,  16,  17,  18,  19,  20,  
                 21,  22 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "storageManager";
                break;
            }
            case 1: {
                array[0] = "enumClass";
                break;
            }
            case 2:
            case 9: {
                array[0] = "name";
                break;
            }
            case 3:
            case 10: {
                array[0] = "enumMemberNames";
                break;
            }
            case 4:
            case 11: {
                array[0] = "annotations";
                break;
            }
            case 5:
            case 12: {
                array[0] = "source";
                break;
            }
            case 7: {
                array[0] = "containingClass";
                break;
            }
            case 8: {
                array[0] = "supertype";
                break;
            }
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
            }
            case 13: {
                array[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 14: {
                array[1] = "getStaticScope";
                break;
            }
            case 15: {
                array[1] = "getConstructors";
                break;
            }
            case 16: {
                array[1] = "getTypeConstructor";
                break;
            }
            case 17: {
                array[1] = "getKind";
                break;
            }
            case 18: {
                array[1] = "getModality";
                break;
            }
            case 19: {
                array[1] = "getVisibility";
                break;
            }
            case 20: {
                array[1] = "getAnnotations";
                break;
            }
            case 21: {
                array[1] = "getDeclaredTypeParameters";
                break;
            }
            case 22: {
                array[1] = "getSealedSubclasses";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "create";
                break;
            }
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12: {
                array[2] = "<init>";
                break;
            }
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 13,  14,  15,  16,  17,  18,  19,  20,  
                 21,  22 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 13,  14,  15,  16,  17,  18,  19,  20,  
                 21,  22 -> new IllegalStateException(format);
        };
    }
    
    private class EnumEntryScope extends MemberScopeImpl
    {
        private final MemoizedFunctionToNotNull<Name, Collection<? extends SimpleFunctionDescriptor>> functions;
        private final MemoizedFunctionToNotNull<Name, Collection<? extends PropertyDescriptor>> properties;
        private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
        
        public EnumEntryScope(final StorageManager storageManager) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            this.functions = storageManager.createMemoizedFunction((Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() {
                @Override
                public Collection<? extends SimpleFunctionDescriptor> invoke(final Name name) {
                    return EnumEntryScope.this.computeFunctions(name);
                }
            });
            this.properties = storageManager.createMemoizedFunction((Function1<? super Name, ? extends Collection<? extends PropertyDescriptor>>)new Function1<Name, Collection<? extends PropertyDescriptor>>() {
                @Override
                public Collection<? extends PropertyDescriptor> invoke(final Name name) {
                    return EnumEntryScope.this.computeProperties(name);
                }
            });
            this.allDescriptors = storageManager.createLazyValue((Function0<? extends Collection<DeclarationDescriptor>>)new Function0<Collection<DeclarationDescriptor>>() {
                @Override
                public Collection<DeclarationDescriptor> invoke() {
                    return EnumEntryScope.this.computeAllDeclarations();
                }
            });
        }
        
        @NotNull
        @Override
        public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(1);
            }
            if (location == null) {
                $$$reportNull$$$0(2);
            }
            final Collection collection = this.properties.invoke(name);
            if (collection == null) {
                $$$reportNull$$$0(3);
            }
            return collection;
        }
        
        @NotNull
        private Collection<? extends PropertyDescriptor> computeProperties(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(4);
            }
            return (Collection<? extends PropertyDescriptor>)this.resolveFakeOverrides(name, (Collection<? extends CallableMemberDescriptor>)this.getSupertypeScope().getContributedVariables(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
        }
        
        @NotNull
        @Override
        public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(5);
            }
            if (location == null) {
                $$$reportNull$$$0(6);
            }
            final Collection collection = this.functions.invoke(name);
            if (collection == null) {
                $$$reportNull$$$0(7);
            }
            return collection;
        }
        
        @NotNull
        private Collection<? extends SimpleFunctionDescriptor> computeFunctions(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(8);
            }
            return (Collection<? extends SimpleFunctionDescriptor>)this.resolveFakeOverrides(name, (Collection<? extends CallableMemberDescriptor>)this.getSupertypeScope().getContributedFunctions(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
        }
        
        @NotNull
        private MemberScope getSupertypeScope() {
            final Collection<KotlinType> supertype = EnumEntrySyntheticClassDescriptor.this.getTypeConstructor().getSupertypes();
            assert supertype.size() == 1 : "Enum entry and its companion object both should have exactly one supertype: " + supertype;
            final MemberScope memberScope = supertype.iterator().next().getMemberScope();
            if (memberScope == null) {
                $$$reportNull$$$0(9);
            }
            return memberScope;
        }
        
        @NotNull
        private <D extends CallableMemberDescriptor> Collection<? extends D> resolveFakeOverrides(@NotNull final Name name, @NotNull final Collection<? extends D> fromSupertypes) {
            if (name == null) {
                $$$reportNull$$$0(10);
            }
            if (fromSupertypes == null) {
                $$$reportNull$$$0(11);
            }
            final Set<D> result = new LinkedHashSet<D>();
            OverridingUtil.generateOverridesInFunctionGroup(name, fromSupertypes, (Collection<? extends CallableMemberDescriptor>)Collections.emptySet(), EnumEntrySyntheticClassDescriptor.this, new NonReportingOverrideStrategy() {
                @Override
                public void addFakeOverride(@NotNull final CallableMemberDescriptor fakeOverride) {
                    if (fakeOverride == null) {
                        $$$reportNull$$$0(0);
                    }
                    OverridingUtil.resolveUnknownVisibilityForMember(fakeOverride, null);
                    result.add(fakeOverride);
                }
                
                @Override
                protected void conflict(@NotNull final CallableMemberDescriptor fromSuper, @NotNull final CallableMemberDescriptor fromCurrent) {
                    if (fromSuper == null) {
                        $$$reportNull$$$0(1);
                    }
                    if (fromCurrent == null) {
                        $$$reportNull$$$0(2);
                    }
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    final Object[] array = new Object[3];
                    switch (n) {
                        default: {
                            array[0] = "fakeOverride";
                            break;
                        }
                        case 1: {
                            array[0] = "fromSuper";
                            break;
                        }
                        case 2: {
                            array[0] = "fromCurrent";
                            break;
                        }
                    }
                    array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                    switch (n) {
                        default: {
                            array[2] = "addFakeOverride";
                            break;
                        }
                        case 1:
                        case 2: {
                            array[2] = "conflict";
                            break;
                        }
                    }
                    throw new IllegalArgumentException(String.format(s, array));
                }
            });
            final Set<D> set = result;
            if (set == null) {
                $$$reportNull$$$0(12);
            }
            return (Collection<? extends D>)set;
        }
        
        @NotNull
        @Override
        public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            if (kindFilter == null) {
                $$$reportNull$$$0(13);
            }
            if (nameFilter == null) {
                $$$reportNull$$$0(14);
            }
            final Collection collection = this.allDescriptors.invoke();
            if (collection == null) {
                $$$reportNull$$$0(15);
            }
            return collection;
        }
        
        @NotNull
        private Collection<DeclarationDescriptor> computeAllDeclarations() {
            final Collection<DeclarationDescriptor> result = new HashSet<DeclarationDescriptor>();
            for (final Name name : (Set)EnumEntrySyntheticClassDescriptor.this.enumMemberNames.invoke()) {
                result.addAll(this.getContributedFunctions(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                result.addAll(this.getContributedVariables(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
            }
            final Collection<DeclarationDescriptor> collection = result;
            if (collection == null) {
                $$$reportNull$$$0(16);
            }
            return collection;
        }
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            final Set set = (Set)EnumEntrySyntheticClassDescriptor.this.enumMemberNames.invoke();
            if (set == null) {
                $$$reportNull$$$0(17);
            }
            return set;
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            final Set set = (Set)EnumEntrySyntheticClassDescriptor.this.enumMemberNames.invoke();
            if (set == null) {
                $$$reportNull$$$0(19);
            }
            return set;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 3,  7,  9,  12,  15,  16,  17,  18,  19 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "storageManager";
                    break;
                }
                case 1:
                case 4:
                case 5:
                case 8:
                case 10: {
                    array[0] = "name";
                    break;
                }
                case 2:
                case 6: {
                    array[0] = "location";
                    break;
                }
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                }
                case 11: {
                    array[0] = "fromSupertypes";
                    break;
                }
                case 13: {
                    array[0] = "kindFilter";
                    break;
                }
                case 14: {
                    array[0] = "nameFilter";
                    break;
                }
                case 20: {
                    array[0] = "p";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                }
                case 3: {
                    array[1] = "getContributedVariables";
                    break;
                }
                case 7: {
                    array[1] = "getContributedFunctions";
                    break;
                }
                case 9: {
                    array[1] = "getSupertypeScope";
                    break;
                }
                case 12: {
                    array[1] = "resolveFakeOverrides";
                    break;
                }
                case 15: {
                    array[1] = "getContributedDescriptors";
                    break;
                }
                case 16: {
                    array[1] = "computeAllDeclarations";
                    break;
                }
                case 17: {
                    array[1] = "getFunctionNames";
                    break;
                }
                case 18: {
                    array[1] = "getClassifierNames";
                    break;
                }
                case 19: {
                    array[1] = "getVariableNames";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 1:
                case 2: {
                    array[2] = "getContributedVariables";
                    break;
                }
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19: {
                    break;
                }
                case 4: {
                    array[2] = "computeProperties";
                    break;
                }
                case 5:
                case 6: {
                    array[2] = "getContributedFunctions";
                    break;
                }
                case 8: {
                    array[2] = "computeFunctions";
                    break;
                }
                case 10:
                case 11: {
                    array[2] = "resolveFakeOverrides";
                    break;
                }
                case 13:
                case 14: {
                    array[2] = "getContributedDescriptors";
                    break;
                }
                case 20: {
                    array[2] = "printScopeStructure";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3,  7,  9,  12,  15,  16,  17,  18,  19 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 3,  7,  9,  12,  15,  16,  17,  18,  19 -> new IllegalStateException(format);
            };
        }
    }
}
