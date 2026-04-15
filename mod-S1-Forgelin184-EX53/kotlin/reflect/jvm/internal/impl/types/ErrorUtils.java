// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorSimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public class ErrorUtils
{
    private static final ModuleDescriptor ERROR_MODULE;
    private static final ErrorClassDescriptor ERROR_CLASS;
    public static final SimpleType ERROR_TYPE_FOR_LOOP_IN_SUPERTYPES;
    private static final KotlinType ERROR_PROPERTY_TYPE;
    private static final PropertyDescriptor ERROR_PROPERTY;
    private static final Set<PropertyDescriptor> ERROR_PROPERTY_GROUP;
    
    @NotNull
    public static ClassDescriptor createErrorClass(@NotNull final String debugMessage) {
        if (debugMessage == null) {
            $$$reportNull$$$0(1);
        }
        return new ErrorClassDescriptor(Name.special("<ERROR CLASS: " + debugMessage + ">"));
    }
    
    @NotNull
    public static MemberScope createErrorScope(@NotNull final String debugMessage) {
        if (debugMessage == null) {
            $$$reportNull$$$0(2);
        }
        return createErrorScope(debugMessage, false);
    }
    
    @NotNull
    public static MemberScope createErrorScope(@NotNull final String debugMessage, final boolean throwExceptions) {
        if (debugMessage == null) {
            $$$reportNull$$$0(3);
        }
        if (throwExceptions) {
            return new ThrowingScope(debugMessage);
        }
        return new ErrorScope(debugMessage);
    }
    
    @NotNull
    private static PropertyDescriptorImpl createErrorProperty() {
        final PropertyDescriptorImpl descriptor = PropertyDescriptorImpl.create(ErrorUtils.ERROR_CLASS, Annotations.Companion.getEMPTY(), Modality.OPEN, Visibilities.PUBLIC, true, Name.special("<ERROR PROPERTY>"), CallableMemberDescriptor.Kind.DECLARATION, SourceElement.NO_SOURCE, false, false, false, false, false, false);
        descriptor.setType(ErrorUtils.ERROR_PROPERTY_TYPE, Collections.emptyList(), null, null);
        final PropertyDescriptorImpl propertyDescriptorImpl = descriptor;
        if (propertyDescriptorImpl == null) {
            $$$reportNull$$$0(4);
        }
        return propertyDescriptorImpl;
    }
    
    @NotNull
    private static SimpleFunctionDescriptor createErrorFunction(@NotNull final ErrorScope ownerScope) {
        if (ownerScope == null) {
            $$$reportNull$$$0(5);
        }
        final ErrorSimpleFunctionDescriptorImpl function = new ErrorSimpleFunctionDescriptorImpl(ErrorUtils.ERROR_CLASS, ownerScope);
        function.initialize(null, null, Collections.emptyList(), Collections.emptyList(), createErrorType("<ERROR FUNCTION RETURN TYPE>"), Modality.OPEN, Visibilities.PUBLIC);
        final ErrorSimpleFunctionDescriptorImpl errorSimpleFunctionDescriptorImpl = function;
        if (errorSimpleFunctionDescriptorImpl == null) {
            $$$reportNull$$$0(6);
        }
        return errorSimpleFunctionDescriptorImpl;
    }
    
    @NotNull
    public static SimpleType createErrorType(@NotNull final String debugMessage) {
        if (debugMessage == null) {
            $$$reportNull$$$0(7);
        }
        return createErrorTypeWithArguments(debugMessage, Collections.emptyList());
    }
    
    @NotNull
    public static SimpleType createErrorTypeWithCustomDebugName(@NotNull final String debugName) {
        if (debugName == null) {
            $$$reportNull$$$0(8);
        }
        return createErrorTypeWithCustomConstructor(debugName, createErrorTypeConstructorWithCustomDebugName(debugName));
    }
    
    @NotNull
    public static SimpleType createErrorTypeWithCustomConstructor(@NotNull final String debugName, @NotNull final TypeConstructor typeConstructor) {
        if (debugName == null) {
            $$$reportNull$$$0(9);
        }
        if (typeConstructor == null) {
            $$$reportNull$$$0(10);
        }
        return new ErrorType(typeConstructor, createErrorScope(debugName));
    }
    
    @NotNull
    public static SimpleType createErrorTypeWithArguments(@NotNull final String debugMessage, @NotNull final List<TypeProjection> arguments) {
        if (debugMessage == null) {
            $$$reportNull$$$0(11);
        }
        if (arguments == null) {
            $$$reportNull$$$0(12);
        }
        return new ErrorType(createErrorTypeConstructor(debugMessage), createErrorScope(debugMessage), arguments, false);
    }
    
    @NotNull
    public static TypeConstructor createErrorTypeConstructor(@NotNull final String debugMessage) {
        if (debugMessage == null) {
            $$$reportNull$$$0(15);
        }
        return createErrorTypeConstructorWithCustomDebugName("[ERROR : " + debugMessage + "]", ErrorUtils.ERROR_CLASS);
    }
    
    @NotNull
    public static TypeConstructor createErrorTypeConstructorWithCustomDebugName(@NotNull final String debugName) {
        if (debugName == null) {
            $$$reportNull$$$0(16);
        }
        return createErrorTypeConstructorWithCustomDebugName(debugName, ErrorUtils.ERROR_CLASS);
    }
    
    @NotNull
    private static TypeConstructor createErrorTypeConstructorWithCustomDebugName(@NotNull final String debugName, @NotNull final ErrorClassDescriptor errorClass) {
        if (debugName == null) {
            $$$reportNull$$$0(17);
        }
        if (errorClass == null) {
            $$$reportNull$$$0(18);
        }
        return new TypeConstructor() {
            @NotNull
            @Override
            public List<TypeParameterDescriptor> getParameters() {
                final List<Object> emptyList = (List<Object>)CollectionsKt__CollectionsKt.emptyList();
                if (emptyList == null) {
                    $$$reportNull$$$0(0);
                }
                return (List<TypeParameterDescriptor>)emptyList;
            }
            
            @NotNull
            @Override
            public Collection<KotlinType> getSupertypes() {
                final List<Object> emptyList = CollectionsKt__CollectionsKt.emptyList();
                if (emptyList == null) {
                    $$$reportNull$$$0(1);
                }
                return (Collection<KotlinType>)emptyList;
            }
            
            @Override
            public boolean isDenotable() {
                return false;
            }
            
            @Nullable
            @Override
            public ClassifierDescriptor getDeclarationDescriptor() {
                return errorClass;
            }
            
            @NotNull
            @Override
            public KotlinBuiltIns getBuiltIns() {
                final DefaultBuiltIns instance = DefaultBuiltIns.getInstance();
                if (instance == null) {
                    $$$reportNull$$$0(2);
                }
                return instance;
            }
            
            @Override
            public String toString() {
                return debugName;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String s = "@NotNull method %s.%s must not return null";
                final Object[] array = { "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$2", null };
                switch (n) {
                    default: {
                        array[1] = "getParameters";
                        break;
                    }
                    case 1: {
                        array[1] = "getSupertypes";
                        break;
                    }
                    case 2: {
                        array[1] = "getBuiltIns";
                        break;
                    }
                }
                throw new IllegalStateException(String.format(s, array));
            }
        };
    }
    
    public static boolean isError(@Nullable final DeclarationDescriptor candidate) {
        return candidate != null && (isErrorClass(candidate) || isErrorClass(candidate.getContainingDeclaration()) || candidate == ErrorUtils.ERROR_MODULE);
    }
    
    private static boolean isErrorClass(@Nullable final DeclarationDescriptor candidate) {
        return candidate instanceof ErrorClassDescriptor;
    }
    
    @NotNull
    public static ModuleDescriptor getErrorModule() {
        final ModuleDescriptor error_MODULE = ErrorUtils.ERROR_MODULE;
        if (error_MODULE == null) {
            $$$reportNull$$$0(19);
        }
        return error_MODULE;
    }
    
    public static boolean isUninferredParameter(@Nullable final KotlinType type) {
        return type != null && type.getConstructor() instanceof UninferredParameterTypeConstructor;
    }
    
    static {
        ERROR_MODULE = new ModuleDescriptor() {
            @NotNull
            @Override
            public Annotations getAnnotations() {
                final Annotations empty = Annotations.Companion.getEMPTY();
                if (empty == null) {
                    $$$reportNull$$$0(1);
                }
                return empty;
            }
            
            @NotNull
            @Override
            public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
                if (fqName == null) {
                    $$$reportNull$$$0(2);
                }
                if (nameFilter == null) {
                    $$$reportNull$$$0(3);
                }
                final List<Object> emptyList = CollectionsKt__CollectionsKt.emptyList();
                if (emptyList == null) {
                    $$$reportNull$$$0(4);
                }
                return (Collection<FqName>)emptyList;
            }
            
            @NotNull
            @Override
            public Name getName() {
                final Name special = Name.special("<ERROR MODULE>");
                if (special == null) {
                    $$$reportNull$$$0(5);
                }
                return special;
            }
            
            @NotNull
            @Override
            public PackageViewDescriptor getPackage(@NotNull final FqName fqName) {
                if (fqName == null) {
                    $$$reportNull$$$0(7);
                }
                throw new IllegalStateException("Should not be called!");
            }
            
            @Override
            public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
                if (visitor == null) {
                    $$$reportNull$$$0(10);
                }
                return null;
            }
            
            @Override
            public boolean shouldSeeInternalsOf(@NotNull final ModuleDescriptor targetModule) {
                if (targetModule == null) {
                    $$$reportNull$$$0(11);
                }
                return false;
            }
            
            @NotNull
            @Override
            public DeclarationDescriptor getOriginal() {
                if (this == null) {
                    $$$reportNull$$$0(12);
                }
                return this;
            }
            
            @Nullable
            @Override
            public DeclarationDescriptor getContainingDeclaration() {
                return null;
            }
            
            @NotNull
            @Override
            public KotlinBuiltIns getBuiltIns() {
                final DefaultBuiltIns instance = DefaultBuiltIns.getInstance();
                if (instance == null) {
                    $$$reportNull$$$0(13);
                }
                return instance;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] array = new Object[switch (n) {
                    default -> 3;
                    case 1,  4,  5,  6,  8,  9,  12,  13 -> 2;
                }];
                switch (n) {
                    default: {
                        array[0] = "capability";
                        break;
                    }
                    case 1:
                    case 4:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 12:
                    case 13: {
                        array[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$1";
                        break;
                    }
                    case 2:
                    case 7: {
                        array[0] = "fqName";
                        break;
                    }
                    case 3: {
                        array[0] = "nameFilter";
                        break;
                    }
                    case 10: {
                        array[0] = "visitor";
                        break;
                    }
                    case 11: {
                        array[0] = "targetModule";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$1";
                        break;
                    }
                    case 1: {
                        array[1] = "getAnnotations";
                        break;
                    }
                    case 4: {
                        array[1] = "getSubPackagesOf";
                        break;
                    }
                    case 5: {
                        array[1] = "getName";
                        break;
                    }
                    case 6: {
                        array[1] = "getStableName";
                        break;
                    }
                    case 8: {
                        array[1] = "getAllDependencyModules";
                        break;
                    }
                    case 9: {
                        array[1] = "getExpectedByModules";
                        break;
                    }
                    case 12: {
                        array[1] = "getOriginal";
                        break;
                    }
                    case 13: {
                        array[1] = "getBuiltIns";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[2] = "getCapability";
                        break;
                    }
                    case 1:
                    case 4:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 12:
                    case 13: {
                        break;
                    }
                    case 2:
                    case 3: {
                        array[2] = "getSubPackagesOf";
                        break;
                    }
                    case 7: {
                        array[2] = "getPackage";
                        break;
                    }
                    case 10: {
                        array[2] = "accept";
                        break;
                    }
                    case 11: {
                        array[2] = "shouldSeeInternalsOf";
                        break;
                    }
                }
                final String format = String.format(switch (n) {
                    default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    case 1,  4,  5,  6,  8,  9,  12,  13 -> "@NotNull method %s.%s must not return null";
                }, array);
                throw switch (n) {
                    default -> new IllegalArgumentException(format);
                    case 1,  4,  5,  6,  8,  9,  12,  13 -> new IllegalStateException(format);
                };
            }
        };
        ERROR_CLASS = new ErrorClassDescriptor(Name.special("<ERROR CLASS>"));
        ERROR_TYPE_FOR_LOOP_IN_SUPERTYPES = createErrorType("<LOOP IN SUPERTYPES>");
        ERROR_PROPERTY_TYPE = createErrorType("<ERROR PROPERTY TYPE>");
        ERROR_PROPERTY = createErrorProperty();
        ERROR_PROPERTY_GROUP = Collections.singleton(ErrorUtils.ERROR_PROPERTY);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  6,  19 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "function";
                break;
            }
            case 1:
            case 2:
            case 3:
            case 7:
            case 11:
            case 15: {
                array[0] = "debugMessage";
                break;
            }
            case 4:
            case 6:
            case 19: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils";
                break;
            }
            case 5: {
                array[0] = "ownerScope";
                break;
            }
            case 8:
            case 9:
            case 16:
            case 17: {
                array[0] = "debugName";
                break;
            }
            case 10: {
                array[0] = "typeConstructor";
                break;
            }
            case 12:
            case 14: {
                array[0] = "arguments";
                break;
            }
            case 13: {
                array[0] = "presentableName";
                break;
            }
            case 18: {
                array[0] = "errorClass";
                break;
            }
            case 20: {
                array[0] = "typeParameterDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils";
                break;
            }
            case 4: {
                array[1] = "createErrorProperty";
                break;
            }
            case 6: {
                array[1] = "createErrorFunction";
                break;
            }
            case 19: {
                array[1] = "getErrorModule";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "containsErrorTypeInParameters";
                break;
            }
            case 1: {
                array[2] = "createErrorClass";
                break;
            }
            case 2:
            case 3: {
                array[2] = "createErrorScope";
                break;
            }
            case 4:
            case 6:
            case 19: {
                break;
            }
            case 5: {
                array[2] = "createErrorFunction";
                break;
            }
            case 7: {
                array[2] = "createErrorType";
                break;
            }
            case 8: {
                array[2] = "createErrorTypeWithCustomDebugName";
                break;
            }
            case 9:
            case 10: {
                array[2] = "createErrorTypeWithCustomConstructor";
                break;
            }
            case 11:
            case 12: {
                array[2] = "createErrorTypeWithArguments";
                break;
            }
            case 13:
            case 14: {
                array[2] = "createUnresolvedType";
                break;
            }
            case 15: {
                array[2] = "createErrorTypeConstructor";
                break;
            }
            case 16:
            case 17:
            case 18: {
                array[2] = "createErrorTypeConstructorWithCustomDebugName";
                break;
            }
            case 20: {
                array[2] = "createUninferredParameterType";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  6,  19 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  6,  19 -> new IllegalStateException(format);
        };
    }
    
    public static class ErrorScope implements MemberScope
    {
        private final String debugMessage;
        
        private ErrorScope(@NotNull final String debugMessage) {
            if (debugMessage == null) {
                $$$reportNull$$$0(0);
            }
            this.debugMessage = debugMessage;
        }
        
        @Nullable
        @Override
        public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(1);
            }
            if (location == null) {
                $$$reportNull$$$0(2);
            }
            return ErrorUtils.createErrorClass(name.asString());
        }
        
        @NotNull
        @Override
        public Set<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(5);
            }
            if (location == null) {
                $$$reportNull$$$0(6);
            }
            final Set access$000 = ErrorUtils.ERROR_PROPERTY_GROUP;
            if (access$000 == null) {
                $$$reportNull$$$0(7);
            }
            return access$000;
        }
        
        @NotNull
        @Override
        public Set<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(8);
            }
            if (location == null) {
                $$$reportNull$$$0(9);
            }
            final Set<SimpleFunctionDescriptor> singleton = Collections.singleton(createErrorFunction(this));
            if (singleton == null) {
                $$$reportNull$$$0(10);
            }
            return singleton;
        }
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            final Set<Object> emptySet = (Set<Object>)Collections.emptySet();
            if (emptySet == null) {
                $$$reportNull$$$0(11);
            }
            return (Set<Name>)emptySet;
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            final Set<Object> emptySet = (Set<Object>)Collections.emptySet();
            if (emptySet == null) {
                $$$reportNull$$$0(12);
            }
            return (Set<Name>)emptySet;
        }
        
        @NotNull
        @Override
        public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            if (kindFilter == null) {
                $$$reportNull$$$0(16);
            }
            if (nameFilter == null) {
                $$$reportNull$$$0(17);
            }
            final List<Object> emptyList = Collections.emptyList();
            if (emptyList == null) {
                $$$reportNull$$$0(18);
            }
            return (Collection<DeclarationDescriptor>)emptyList;
        }
        
        @Override
        public String toString() {
            return "ErrorScope{" + this.debugMessage + '}';
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 7,  10,  11,  12,  13,  18 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "debugMessage";
                    break;
                }
                case 1:
                case 3:
                case 5:
                case 8:
                case 14:
                case 19: {
                    array[0] = "name";
                    break;
                }
                case 2:
                case 4:
                case 6:
                case 9:
                case 15: {
                    array[0] = "location";
                    break;
                }
                case 7:
                case 10:
                case 11:
                case 12:
                case 13:
                case 18: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorScope";
                    break;
                }
                case 16: {
                    array[0] = "kindFilter";
                    break;
                }
                case 17: {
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
                    array[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorScope";
                    break;
                }
                case 7: {
                    array[1] = "getContributedVariables";
                    break;
                }
                case 10: {
                    array[1] = "getContributedFunctions";
                    break;
                }
                case 11: {
                    array[1] = "getFunctionNames";
                    break;
                }
                case 12: {
                    array[1] = "getVariableNames";
                    break;
                }
                case 13: {
                    array[1] = "getClassifierNames";
                    break;
                }
                case 18: {
                    array[1] = "getContributedDescriptors";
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
                    array[2] = "getContributedClassifier";
                    break;
                }
                case 3:
                case 4: {
                    array[2] = "getContributedClassifierIncludeDeprecated";
                    break;
                }
                case 5:
                case 6: {
                    array[2] = "getContributedVariables";
                    break;
                }
                case 7:
                case 10:
                case 11:
                case 12:
                case 13:
                case 18: {
                    break;
                }
                case 8:
                case 9: {
                    array[2] = "getContributedFunctions";
                    break;
                }
                case 14:
                case 15: {
                    array[2] = "recordLookup";
                    break;
                }
                case 16:
                case 17: {
                    array[2] = "getContributedDescriptors";
                    break;
                }
                case 19: {
                    array[2] = "definitelyDoesNotContainName";
                    break;
                }
                case 20: {
                    array[2] = "printScopeStructure";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 7,  10,  11,  12,  13,  18 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 7,  10,  11,  12,  13,  18 -> new IllegalStateException(format);
            };
        }
    }
    
    private static class ThrowingScope implements MemberScope
    {
        private final String debugMessage;
        
        private ThrowingScope(@NotNull final String message) {
            if (message == null) {
                $$$reportNull$$$0(0);
            }
            this.debugMessage = message;
        }
        
        @Nullable
        @Override
        public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(1);
            }
            if (location == null) {
                $$$reportNull$$$0(2);
            }
            throw new IllegalStateException(this.debugMessage + ", required name: " + name);
        }
        
        @NotNull
        @Override
        public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(5);
            }
            if (location == null) {
                $$$reportNull$$$0(6);
            }
            throw new IllegalStateException(this.debugMessage + ", required name: " + name);
        }
        
        @NotNull
        @Override
        public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            if (name == null) {
                $$$reportNull$$$0(7);
            }
            if (location == null) {
                $$$reportNull$$$0(8);
            }
            throw new IllegalStateException(this.debugMessage + ", required name: " + name);
        }
        
        @NotNull
        @Override
        public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            if (kindFilter == null) {
                $$$reportNull$$$0(9);
            }
            if (nameFilter == null) {
                $$$reportNull$$$0(10);
            }
            throw new IllegalStateException(this.debugMessage);
        }
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            throw new IllegalStateException();
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            throw new IllegalStateException();
        }
        
        @Override
        public String toString() {
            return "ThrowingScope{" + this.debugMessage + '}';
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "message";
                    break;
                }
                case 1:
                case 3:
                case 5:
                case 7:
                case 11:
                case 13: {
                    array[0] = "name";
                    break;
                }
                case 2:
                case 4:
                case 6:
                case 8:
                case 12: {
                    array[0] = "location";
                    break;
                }
                case 9: {
                    array[0] = "kindFilter";
                    break;
                }
                case 10: {
                    array[0] = "nameFilter";
                    break;
                }
                case 14: {
                    array[0] = "p";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ThrowingScope";
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 1:
                case 2: {
                    array[2] = "getContributedClassifier";
                    break;
                }
                case 3:
                case 4: {
                    array[2] = "getContributedClassifierIncludeDeprecated";
                    break;
                }
                case 5:
                case 6: {
                    array[2] = "getContributedVariables";
                    break;
                }
                case 7:
                case 8: {
                    array[2] = "getContributedFunctions";
                    break;
                }
                case 9:
                case 10: {
                    array[2] = "getContributedDescriptors";
                    break;
                }
                case 11:
                case 12: {
                    array[2] = "recordLookup";
                    break;
                }
                case 13: {
                    array[2] = "definitelyDoesNotContainName";
                    break;
                }
                case 14: {
                    array[2] = "printScopeStructure";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
    
    private static class ErrorClassDescriptor extends ClassDescriptorImpl
    {
        public ErrorClassDescriptor(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(0);
            }
            super(ErrorUtils.getErrorModule(), name, Modality.OPEN, ClassKind.CLASS, (Collection<KotlinType>)Collections.emptyList(), SourceElement.NO_SOURCE, false, LockBasedStorageManager.NO_LOCKS);
            final ClassConstructorDescriptorImpl errorConstructor = ClassConstructorDescriptorImpl.create(this, Annotations.Companion.getEMPTY(), true, SourceElement.NO_SOURCE);
            errorConstructor.initialize(Collections.emptyList(), Visibilities.INTERNAL);
            final MemberScope memberScope = ErrorUtils.createErrorScope(this.getName().asString());
            errorConstructor.setReturnType(new ErrorType(createErrorTypeConstructorWithCustomDebugName("<ERROR>", this), memberScope));
            this.initialize(memberScope, (Set<ClassConstructorDescriptor>)Collections.singleton(errorConstructor), errorConstructor);
        }
        
        @NotNull
        @Override
        public ClassDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
            if (substitutor == null) {
                $$$reportNull$$$0(1);
            }
            if (this == null) {
                $$$reportNull$$$0(2);
            }
            return this;
        }
        
        @Override
        public String toString() {
            return this.getName().asString();
        }
        
        @NotNull
        @Override
        public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                $$$reportNull$$$0(5);
            }
            final MemberScope errorScope = ErrorUtils.createErrorScope("Error scope for class " + this.getName() + " with arguments: " + typeSubstitution);
            if (errorScope == null) {
                $$$reportNull$$$0(6);
            }
            return errorScope;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 2,  4,  6 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "name";
                    break;
                }
                case 1: {
                    array[0] = "substitutor";
                    break;
                }
                case 2:
                case 4:
                case 6: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorClassDescriptor";
                    break;
                }
                case 3: {
                    array[0] = "typeArguments";
                    break;
                }
                case 5: {
                    array[0] = "typeSubstitution";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorClassDescriptor";
                    break;
                }
                case 2: {
                    array[1] = "substitute";
                    break;
                }
                case 4:
                case 6: {
                    array[1] = "getMemberScope";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 1: {
                    array[2] = "substitute";
                    break;
                }
                case 2:
                case 4:
                case 6: {
                    break;
                }
                case 3:
                case 5: {
                    array[2] = "getMemberScope";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 2,  4,  6 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 2,  4,  6 -> new IllegalStateException(format);
            };
        }
    }
    
    public static class UninferredParameterTypeConstructor implements TypeConstructor
    {
        private final TypeParameterDescriptor typeParameterDescriptor;
        private final TypeConstructor errorTypeConstructor;
        
        @NotNull
        public TypeParameterDescriptor getTypeParameterDescriptor() {
            final TypeParameterDescriptor typeParameterDescriptor = this.typeParameterDescriptor;
            if (typeParameterDescriptor == null) {
                $$$reportNull$$$0(1);
            }
            return typeParameterDescriptor;
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            final List<TypeParameterDescriptor> parameters = this.errorTypeConstructor.getParameters();
            if (parameters == null) {
                $$$reportNull$$$0(2);
            }
            return parameters;
        }
        
        @NotNull
        @Override
        public Collection<KotlinType> getSupertypes() {
            final Collection<KotlinType> supertypes = this.errorTypeConstructor.getSupertypes();
            if (supertypes == null) {
                $$$reportNull$$$0(3);
            }
            return supertypes;
        }
        
        @Override
        public boolean isDenotable() {
            return this.errorTypeConstructor.isDenotable();
        }
        
        @Nullable
        @Override
        public ClassifierDescriptor getDeclarationDescriptor() {
            return this.errorTypeConstructor.getDeclarationDescriptor();
        }
        
        @NotNull
        @Override
        public KotlinBuiltIns getBuiltIns() {
            final KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(this.typeParameterDescriptor);
            if (builtIns == null) {
                $$$reportNull$$$0(4);
            }
            return builtIns;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 1,  2,  3,  4 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "descriptor";
                    break;
                }
                case 1:
                case 2:
                case 3:
                case 4: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$UninferredParameterTypeConstructor";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$UninferredParameterTypeConstructor";
                    break;
                }
                case 1: {
                    array[1] = "getTypeParameterDescriptor";
                    break;
                }
                case 2: {
                    array[1] = "getParameters";
                    break;
                }
                case 3: {
                    array[1] = "getSupertypes";
                    break;
                }
                case 4: {
                    array[1] = "getBuiltIns";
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
                case 4: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1,  2,  3,  4 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 1,  2,  3,  4 -> new IllegalStateException(format);
            };
        }
    }
}
