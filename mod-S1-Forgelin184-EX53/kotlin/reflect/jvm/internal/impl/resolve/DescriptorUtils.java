// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public class DescriptorUtils
{
    public static final Name ENUM_VALUES;
    public static final Name ENUM_VALUE_OF;
    public static final FqName COROUTINES_PACKAGE_FQ_NAME_RELEASE;
    public static final FqName COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL;
    public static final FqName COROUTINES_INTRINSICS_PACKAGE_FQ_NAME_EXPERIMENTAL;
    public static final FqName CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL;
    public static final FqName CONTINUATION_INTERFACE_FQ_NAME_RELEASE;
    public static final FqName RESULT_FQ_NAME;
    public static final FqName JVM_NAME;
    
    private DescriptorUtils() {
    }
    
    @Nullable
    public static ReceiverParameterDescriptor getDispatchReceiverParameterIfNeeded(@NotNull final DeclarationDescriptor containingDeclaration) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration instanceof ClassDescriptor) {
            final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
            return classDescriptor.getThisAsReceiverParameter();
        }
        return null;
    }
    
    public static boolean isLocal(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(1);
        }
        for (DeclarationDescriptor current = descriptor; current != null; current = current.getContainingDeclaration()) {
            if (isAnonymousObject(current) || isDescriptorWithLocalVisibility(current)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isDescriptorWithLocalVisibility(final DeclarationDescriptor current) {
        return current instanceof DeclarationDescriptorWithVisibility && ((DeclarationDescriptorWithVisibility)current).getVisibility() == Visibilities.LOCAL;
    }
    
    @NotNull
    public static FqNameUnsafe getFqName(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(2);
        }
        final FqName safe = getFqNameSafeIfPossible(descriptor);
        return (safe != null) ? safe.toUnsafe() : getFqNameUnsafe(descriptor);
    }
    
    @NotNull
    public static FqName getFqNameSafe(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(3);
        }
        final FqName safe = getFqNameSafeIfPossible(descriptor);
        final FqName fqName = (safe != null) ? safe : getFqNameUnsafe(descriptor).toSafe();
        if (fqName == null) {
            $$$reportNull$$$0(4);
        }
        return fqName;
    }
    
    @Nullable
    private static FqName getFqNameSafeIfPossible(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(5);
        }
        if (descriptor instanceof ModuleDescriptor || ErrorUtils.isError(descriptor)) {
            return FqName.ROOT;
        }
        if (descriptor instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor)descriptor).getFqName();
        }
        if (descriptor instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor)descriptor).getFqName();
        }
        return null;
    }
    
    @NotNull
    private static FqNameUnsafe getFqNameUnsafe(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(6);
        }
        final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
        assert containingDeclaration != null : "Not package/module descriptor doesn't have containing declaration: " + descriptor;
        final FqNameUnsafe child = getFqName(containingDeclaration).child(descriptor.getName());
        if (child == null) {
            $$$reportNull$$$0(7);
        }
        return child;
    }
    
    public static boolean isTopLevelDeclaration(@Nullable final DeclarationDescriptor descriptor) {
        return descriptor != null && descriptor.getContainingDeclaration() instanceof PackageFragmentDescriptor;
    }
    
    public static boolean areInSameModule(@NotNull final DeclarationDescriptor first, @NotNull final DeclarationDescriptor second) {
        if (first == null) {
            $$$reportNull$$$0(14);
        }
        if (second == null) {
            $$$reportNull$$$0(15);
        }
        return getContainingModule(first).equals(getContainingModule(second));
    }
    
    @Nullable
    public static <D extends DeclarationDescriptor> D getParentOfType(@Nullable final DeclarationDescriptor descriptor, @NotNull final Class<D> aClass) {
        if (aClass == null) {
            $$$reportNull$$$0(16);
        }
        return getParentOfType(descriptor, aClass, true);
    }
    
    @Nullable
    public static <D extends DeclarationDescriptor> D getParentOfType(@Nullable DeclarationDescriptor descriptor, @NotNull final Class<D> aClass, final boolean strict) {
        if (aClass == null) {
            $$$reportNull$$$0(17);
        }
        if (descriptor == null) {
            return null;
        }
        if (strict) {
            descriptor = descriptor.getContainingDeclaration();
        }
        while (descriptor != null) {
            if (aClass.isInstance(descriptor)) {
                return (D)descriptor;
            }
            descriptor = descriptor.getContainingDeclaration();
        }
        return null;
    }
    
    @Nullable
    public static ModuleDescriptor getContainingModuleOrNull(@NotNull final KotlinType kotlinType) {
        if (kotlinType == null) {
            $$$reportNull$$$0(18);
        }
        final ClassifierDescriptor descriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        if (descriptor == null) {
            return null;
        }
        return getContainingModuleOrNull(descriptor);
    }
    
    @NotNull
    public static ModuleDescriptor getContainingModule(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(19);
        }
        final ModuleDescriptor module = getContainingModuleOrNull(descriptor);
        assert module != null : "Descriptor without a containing module: " + descriptor;
        final ModuleDescriptor moduleDescriptor = module;
        if (moduleDescriptor == null) {
            $$$reportNull$$$0(20);
        }
        return moduleDescriptor;
    }
    
    @Nullable
    public static ModuleDescriptor getContainingModuleOrNull(@NotNull DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(21);
        }
        while (descriptor != null) {
            if (descriptor instanceof ModuleDescriptor) {
                return (ModuleDescriptor)descriptor;
            }
            if (descriptor instanceof PackageViewDescriptor) {
                return ((PackageViewDescriptor)descriptor).getModule();
            }
            descriptor = descriptor.getContainingDeclaration();
        }
        return null;
    }
    
    public static boolean isDirectSubclass(@NotNull final ClassDescriptor subClass, @NotNull final ClassDescriptor superClass) {
        if (subClass == null) {
            $$$reportNull$$$0(24);
        }
        if (superClass == null) {
            $$$reportNull$$$0(25);
        }
        for (final KotlinType superType : subClass.getTypeConstructor().getSupertypes()) {
            if (isSameClass(superType, superClass.getOriginal())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isSubclass(@NotNull final ClassDescriptor subClass, @NotNull final ClassDescriptor superClass) {
        if (subClass == null) {
            $$$reportNull$$$0(26);
        }
        if (superClass == null) {
            $$$reportNull$$$0(27);
        }
        return isSubtypeOfClass(subClass.getDefaultType(), superClass.getOriginal());
    }
    
    private static boolean isSameClass(@NotNull final KotlinType type, @NotNull final DeclarationDescriptor other) {
        if (type == null) {
            $$$reportNull$$$0(28);
        }
        if (other == null) {
            $$$reportNull$$$0(29);
        }
        final DeclarationDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        if (descriptor != null) {
            final DeclarationDescriptor originalDescriptor = descriptor.getOriginal();
            if (originalDescriptor instanceof ClassifierDescriptor && other instanceof ClassifierDescriptor && ((ClassifierDescriptor)other).getTypeConstructor().equals(((ClassifierDescriptor)originalDescriptor).getTypeConstructor())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isSubtypeOfClass(@NotNull final KotlinType type, @NotNull final DeclarationDescriptor superClass) {
        if (type == null) {
            $$$reportNull$$$0(30);
        }
        if (superClass == null) {
            $$$reportNull$$$0(31);
        }
        if (isSameClass(type, superClass)) {
            return true;
        }
        for (final KotlinType superType : type.getConstructor().getSupertypes()) {
            if (isSubtypeOfClass(superType, superClass)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isCompanionObject(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.OBJECT) && ((ClassDescriptor)descriptor).isCompanionObject();
    }
    
    public static boolean isSealedClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.CLASS) && ((ClassDescriptor)descriptor).getModality() == Modality.SEALED;
    }
    
    public static boolean isAnonymousObject(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(32);
        }
        return isClass(descriptor) && descriptor.getName().equals(SpecialNames.NO_NAME_PROVIDED);
    }
    
    public static boolean isEnumEntry(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(34);
        }
        return isKindOf(descriptor, ClassKind.ENUM_ENTRY);
    }
    
    public static boolean isEnumClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.ENUM_CLASS);
    }
    
    public static boolean isAnnotationClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.ANNOTATION_CLASS);
    }
    
    public static boolean isInterface(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.INTERFACE);
    }
    
    public static boolean isClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.CLASS);
    }
    
    public static boolean isClassOrEnumClass(@Nullable final DeclarationDescriptor descriptor) {
        return isClass(descriptor) || isEnumClass(descriptor);
    }
    
    private static boolean isKindOf(@Nullable final DeclarationDescriptor descriptor, @NotNull final ClassKind classKind) {
        if (classKind == null) {
            $$$reportNull$$$0(35);
        }
        return descriptor instanceof ClassDescriptor && ((ClassDescriptor)descriptor).getKind() == classKind;
    }
    
    @Nullable
    public static ClassDescriptor getSuperClassDescriptor(@NotNull final ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(42);
        }
        final Collection<KotlinType> superclassTypes = classDescriptor.getTypeConstructor().getSupertypes();
        for (final KotlinType type : superclassTypes) {
            final ClassDescriptor superClassDescriptor = getClassDescriptorForType(type);
            if (superClassDescriptor.getKind() != ClassKind.INTERFACE) {
                return superClassDescriptor;
            }
        }
        return null;
    }
    
    @NotNull
    public static ClassDescriptor getClassDescriptorForType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(43);
        }
        return getClassDescriptorForTypeConstructor(type.getConstructor());
    }
    
    @NotNull
    public static ClassDescriptor getClassDescriptorForTypeConstructor(@NotNull final TypeConstructor typeConstructor) {
        if (typeConstructor == null) {
            $$$reportNull$$$0(44);
        }
        final ClassifierDescriptor descriptor = typeConstructor.getDeclarationDescriptor();
        assert descriptor instanceof ClassDescriptor : "Classifier descriptor of a type should be of type ClassDescriptor: " + typeConstructor;
        final ClassDescriptor classDescriptor = (ClassDescriptor)descriptor;
        if (classDescriptor == null) {
            $$$reportNull$$$0(45);
        }
        return classDescriptor;
    }
    
    @NotNull
    public static Visibility getDefaultConstructorVisibility(@NotNull final ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(46);
        }
        final ClassKind classKind = classDescriptor.getKind();
        if (classKind == ClassKind.ENUM_CLASS || classKind.isSingleton() || isSealedClass(classDescriptor)) {
            final Visibility private1 = Visibilities.PRIVATE;
            if (private1 == null) {
                $$$reportNull$$$0(47);
            }
            return private1;
        }
        if (isAnonymousObject(classDescriptor)) {
            final Visibility default_VISIBILITY = Visibilities.DEFAULT_VISIBILITY;
            if (default_VISIBILITY == null) {
                $$$reportNull$$$0(48);
            }
            return default_VISIBILITY;
        }
        assert classKind == ClassKind.ANNOTATION_CLASS;
        final Visibility public1 = Visibilities.PUBLIC;
        if (public1 == null) {
            $$$reportNull$$$0(49);
        }
        return public1;
    }
    
    @NotNull
    public static <D extends CallableMemberDescriptor> D unwrapFakeOverride(@NotNull D descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(55);
        }
        while (descriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            final Collection<? extends CallableMemberDescriptor> overridden = descriptor.getOverriddenDescriptors();
            if (overridden.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + descriptor);
            }
            descriptor = (D)overridden.iterator().next();
        }
        final CallableMemberDescriptor callableMemberDescriptor = descriptor;
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(56);
        }
        return (D)callableMemberDescriptor;
    }
    
    @NotNull
    public static <D extends DeclarationDescriptorWithVisibility> D unwrapFakeOverrideToAnyDeclaration(@NotNull final D descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(57);
        }
        if (descriptor instanceof CallableMemberDescriptor) {
            return unwrapFakeOverride(descriptor);
        }
        if (descriptor == null) {
            $$$reportNull$$$0(58);
        }
        return descriptor;
    }
    
    public static boolean shouldRecordInitializerForProperty(@NotNull final VariableDescriptor variable, @NotNull final KotlinType type) {
        if (variable == null) {
            $$$reportNull$$$0(59);
        }
        if (type == null) {
            $$$reportNull$$$0(60);
        }
        if (variable.isVar() || KotlinTypeKt.isError(type)) {
            return false;
        }
        if (TypeUtils.acceptsNullable(type)) {
            return true;
        }
        final KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(variable);
        return KotlinBuiltIns.isPrimitiveType(type) || KotlinTypeChecker.DEFAULT.equalTypes(builtIns.getStringType(), type) || KotlinTypeChecker.DEFAULT.equalTypes(builtIns.getNumber().getDefaultType(), type) || KotlinTypeChecker.DEFAULT.equalTypes(builtIns.getAnyType(), type) || UnsignedTypes.INSTANCE.isUnsignedType(type);
    }
    
    @NotNull
    public static <D extends CallableDescriptor> Set<D> getAllOverriddenDescriptors(@NotNull final D f) {
        if (f == null) {
            $$$reportNull$$$0(64);
        }
        final Set<D> result = new LinkedHashSet<D>();
        collectAllOverriddenDescriptors(f.getOriginal(), (Set<CallableDescriptor>)result);
        final Set<D> set = result;
        if (set == null) {
            $$$reportNull$$$0(65);
        }
        return set;
    }
    
    private static <D extends CallableDescriptor> void collectAllOverriddenDescriptors(@NotNull final D current, @NotNull final Set<D> result) {
        if (current == null) {
            $$$reportNull$$$0(66);
        }
        if (result == null) {
            $$$reportNull$$$0(67);
        }
        if (result.contains(current)) {
            return;
        }
        for (final CallableDescriptor callableDescriptor : current.getOriginal().getOverriddenDescriptors()) {
            final D descriptor = (D)callableDescriptor.getOriginal();
            collectAllOverriddenDescriptors(descriptor, (Set<CallableDescriptor>)result);
            result.add(descriptor);
        }
    }
    
    @NotNull
    public static SourceFile getContainingSourceFile(@NotNull DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(74);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            descriptor = ((PropertySetterDescriptor)descriptor).getCorrespondingProperty();
        }
        if (descriptor instanceof DeclarationDescriptorWithSource) {
            final SourceFile containingFile = ((DeclarationDescriptorWithSource)descriptor).getSource().getContainingFile();
            if (containingFile == null) {
                $$$reportNull$$$0(75);
            }
            return containingFile;
        }
        final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
        if (no_SOURCE_FILE == null) {
            $$$reportNull$$$0(76);
        }
        return no_SOURCE_FILE;
    }
    
    static {
        ENUM_VALUES = Name.identifier("values");
        ENUM_VALUE_OF = Name.identifier("valueOf");
        COROUTINES_PACKAGE_FQ_NAME_RELEASE = new FqName("kotlin.coroutines");
        COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE.child(Name.identifier("experimental"));
        COROUTINES_INTRINSICS_PACKAGE_FQ_NAME_EXPERIMENTAL = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL.child(Name.identifier("intrinsics"));
        CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL.child(Name.identifier("Continuation"));
        CONTINUATION_INTERFACE_FQ_NAME_RELEASE = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE.child(Name.identifier("Continuation"));
        RESULT_FQ_NAME = new FqName("kotlin.Result");
        JVM_NAME = new FqName("kotlin.jvm.JvmName");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  7,  9,  10,  20,  38,  40,  41,  45,  
                 47,  48,  49,  56,  58,  65,  69,  75,  
                 76,  78,  81,  86,  88 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 21:
            case 22:
            case 32:
            case 33:
            case 34:
            case 53:
            case 54:
            case 55:
            case 57:
            case 74:
            case 87:
            case 89: {
                array[0] = "descriptor";
                break;
            }
            case 4:
            case 7:
            case 9:
            case 10:
            case 20:
            case 38:
            case 40:
            case 41:
            case 45:
            case 47:
            case 48:
            case 49:
            case 56:
            case 58:
            case 65:
            case 69:
            case 75:
            case 76:
            case 78:
            case 81:
            case 86:
            case 88: {
                array[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            }
            case 14: {
                array[0] = "first";
                break;
            }
            case 15: {
                array[0] = "second";
                break;
            }
            case 16:
            case 17: {
                array[0] = "aClass";
                break;
            }
            case 18: {
                array[0] = "kotlinType";
                break;
            }
            case 23: {
                array[0] = "declarationDescriptor";
                break;
            }
            case 24:
            case 26: {
                array[0] = "subClass";
                break;
            }
            case 25:
            case 27:
            case 31: {
                array[0] = "superClass";
                break;
            }
            case 28:
            case 30:
            case 43:
            case 60: {
                array[0] = "type";
                break;
            }
            case 29: {
                array[0] = "other";
                break;
            }
            case 35: {
                array[0] = "classKind";
                break;
            }
            case 36:
            case 37:
            case 39:
            case 42:
            case 46:
            case 50:
            case 61:
            case 62:
            case 63:
            case 70:
            case 71: {
                array[0] = "classDescriptor";
                break;
            }
            case 44: {
                array[0] = "typeConstructor";
                break;
            }
            case 51: {
                array[0] = "innerClassName";
                break;
            }
            case 52: {
                array[0] = "location";
                break;
            }
            case 59: {
                array[0] = "variable";
                break;
            }
            case 64: {
                array[0] = "f";
                break;
            }
            case 66: {
                array[0] = "current";
                break;
            }
            case 67: {
                array[0] = "result";
                break;
            }
            case 68: {
                array[0] = "memberDescriptor";
                break;
            }
            case 72:
            case 73: {
                array[0] = "annotated";
                break;
            }
            case 77:
            case 79:
            case 82:
            case 84: {
                array[0] = "scope";
                break;
            }
            case 80:
            case 83:
            case 85: {
                array[0] = "name";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            }
            case 4: {
                array[1] = "getFqNameSafe";
                break;
            }
            case 7: {
                array[1] = "getFqNameUnsafe";
                break;
            }
            case 9:
            case 10: {
                array[1] = "getFqNameFromTopLevelClass";
                break;
            }
            case 20: {
                array[1] = "getContainingModule";
                break;
            }
            case 38: {
                array[1] = "getSuperclassDescriptors";
                break;
            }
            case 40:
            case 41: {
                array[1] = "getSuperClassType";
                break;
            }
            case 45: {
                array[1] = "getClassDescriptorForTypeConstructor";
                break;
            }
            case 47:
            case 48:
            case 49: {
                array[1] = "getDefaultConstructorVisibility";
                break;
            }
            case 56: {
                array[1] = "unwrapFakeOverride";
                break;
            }
            case 58: {
                array[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            }
            case 65: {
                array[1] = "getAllOverriddenDescriptors";
                break;
            }
            case 69: {
                array[1] = "getAllOverriddenDeclarations";
                break;
            }
            case 75:
            case 76: {
                array[1] = "getContainingSourceFile";
                break;
            }
            case 78: {
                array[1] = "getAllDescriptors";
                break;
            }
            case 81: {
                array[1] = "getFunctionByName";
                break;
            }
            case 86: {
                array[1] = "getPropertyByName";
                break;
            }
            case 88: {
                array[1] = "getDirectMember";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "getDispatchReceiverParameterIfNeeded";
                break;
            }
            case 1: {
                array[2] = "isLocal";
                break;
            }
            case 2: {
                array[2] = "getFqName";
                break;
            }
            case 3: {
                array[2] = "getFqNameSafe";
                break;
            }
            case 4:
            case 7:
            case 9:
            case 10:
            case 20:
            case 38:
            case 40:
            case 41:
            case 45:
            case 47:
            case 48:
            case 49:
            case 56:
            case 58:
            case 65:
            case 69:
            case 75:
            case 76:
            case 78:
            case 81:
            case 86:
            case 88: {
                break;
            }
            case 5: {
                array[2] = "getFqNameSafeIfPossible";
                break;
            }
            case 6: {
                array[2] = "getFqNameUnsafe";
                break;
            }
            case 8: {
                array[2] = "getFqNameFromTopLevelClass";
                break;
            }
            case 11: {
                array[2] = "isExtension";
                break;
            }
            case 12: {
                array[2] = "isOverride";
                break;
            }
            case 13: {
                array[2] = "isStaticDeclaration";
                break;
            }
            case 14:
            case 15: {
                array[2] = "areInSameModule";
                break;
            }
            case 16:
            case 17: {
                array[2] = "getParentOfType";
                break;
            }
            case 18:
            case 21: {
                array[2] = "getContainingModuleOrNull";
                break;
            }
            case 19: {
                array[2] = "getContainingModule";
                break;
            }
            case 22: {
                array[2] = "getContainingClass";
                break;
            }
            case 23: {
                array[2] = "isAncestor";
                break;
            }
            case 24:
            case 25: {
                array[2] = "isDirectSubclass";
                break;
            }
            case 26:
            case 27: {
                array[2] = "isSubclass";
                break;
            }
            case 28:
            case 29: {
                array[2] = "isSameClass";
                break;
            }
            case 30:
            case 31: {
                array[2] = "isSubtypeOfClass";
                break;
            }
            case 32: {
                array[2] = "isAnonymousObject";
                break;
            }
            case 33: {
                array[2] = "isAnonymousFunction";
                break;
            }
            case 34: {
                array[2] = "isEnumEntry";
                break;
            }
            case 35: {
                array[2] = "isKindOf";
                break;
            }
            case 36: {
                array[2] = "hasAbstractMembers";
                break;
            }
            case 37: {
                array[2] = "getSuperclassDescriptors";
                break;
            }
            case 39: {
                array[2] = "getSuperClassType";
                break;
            }
            case 42: {
                array[2] = "getSuperClassDescriptor";
                break;
            }
            case 43: {
                array[2] = "getClassDescriptorForType";
                break;
            }
            case 44: {
                array[2] = "getClassDescriptorForTypeConstructor";
                break;
            }
            case 46: {
                array[2] = "getDefaultConstructorVisibility";
                break;
            }
            case 50:
            case 51:
            case 52: {
                array[2] = "getInnerClassByName";
                break;
            }
            case 53: {
                array[2] = "isStaticNestedClass";
                break;
            }
            case 54: {
                array[2] = "isTopLevelOrInnerClass";
                break;
            }
            case 55: {
                array[2] = "unwrapFakeOverride";
                break;
            }
            case 57: {
                array[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            }
            case 59:
            case 60: {
                array[2] = "shouldRecordInitializerForProperty";
                break;
            }
            case 61: {
                array[2] = "classCanHaveAbstractFakeOverride";
                break;
            }
            case 62: {
                array[2] = "classCanHaveAbstractDeclaration";
                break;
            }
            case 63: {
                array[2] = "classCanHaveOpenMembers";
                break;
            }
            case 64: {
                array[2] = "getAllOverriddenDescriptors";
                break;
            }
            case 66:
            case 67: {
                array[2] = "collectAllOverriddenDescriptors";
                break;
            }
            case 68: {
                array[2] = "getAllOverriddenDeclarations";
                break;
            }
            case 70: {
                array[2] = "isSingletonOrAnonymousObject";
                break;
            }
            case 71: {
                array[2] = "canHaveDeclaredConstructors";
                break;
            }
            case 72: {
                array[2] = "getJvmName";
                break;
            }
            case 73: {
                array[2] = "findJvmNameAnnotation";
                break;
            }
            case 74: {
                array[2] = "getContainingSourceFile";
                break;
            }
            case 77: {
                array[2] = "getAllDescriptors";
                break;
            }
            case 79:
            case 80: {
                array[2] = "getFunctionByName";
                break;
            }
            case 82:
            case 83: {
                array[2] = "getFunctionByNameOrNull";
                break;
            }
            case 84:
            case 85: {
                array[2] = "getPropertyByName";
                break;
            }
            case 87: {
                array[2] = "getDirectMember";
                break;
            }
            case 89: {
                array[2] = "isMethodOfAny";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  7,  9,  10,  20,  38,  40,  41,  45,  
                 47,  48,  49,  56,  58,  65,  69,  75,  
                 76,  78,  81,  86,  88 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  7,  9,  10,  20,  38,  40,  41,  45,  
                 47,  48,  49,  56,  58,  65,  69,  75,  
                 76,  78,  81,  86,  88 -> new IllegalStateException(format);
        };
    }
}
