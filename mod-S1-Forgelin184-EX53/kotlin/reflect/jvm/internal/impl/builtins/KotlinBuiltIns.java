// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.List;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.jvm.functions.Function1;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.EnumMap;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class KotlinBuiltIns
{
    public static final Name BUILT_INS_PACKAGE_NAME;
    public static final FqName BUILT_INS_PACKAGE_FQ_NAME;
    private static final FqName ANNOTATION_PACKAGE_FQ_NAME;
    public static final FqName COLLECTIONS_PACKAGE_FQ_NAME;
    public static final FqName RANGES_PACKAGE_FQ_NAME;
    public static final FqName TEXT_PACKAGE_FQ_NAME;
    public static final Set<FqName> BUILT_INS_PACKAGE_FQ_NAMES;
    private ModuleDescriptorImpl builtInsModule;
    private final NotNullLazyValue<Primitives> primitives;
    private final NotNullLazyValue<Collection<PackageViewDescriptor>> builtInPackagesImportedByDefault;
    private final MemoizedFunctionToNotNull<Name, ClassDescriptor> builtInClassesByName;
    private final StorageManager storageManager;
    public static final FqNames FQ_NAMES;
    public static final Name BUILTINS_MODULE_NAME;
    
    protected KotlinBuiltIns(@NotNull final StorageManager storageManager) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        this.storageManager = storageManager;
        this.builtInPackagesImportedByDefault = storageManager.createLazyValue((Function0<? extends Collection<PackageViewDescriptor>>)new Function0<Collection<PackageViewDescriptor>>() {
            @Override
            public Collection<PackageViewDescriptor> invoke() {
                return Arrays.asList(KotlinBuiltIns.this.builtInsModule.getPackage(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME), KotlinBuiltIns.this.builtInsModule.getPackage(KotlinBuiltIns.COLLECTIONS_PACKAGE_FQ_NAME), KotlinBuiltIns.this.builtInsModule.getPackage(KotlinBuiltIns.RANGES_PACKAGE_FQ_NAME), KotlinBuiltIns.this.builtInsModule.getPackage(KotlinBuiltIns.ANNOTATION_PACKAGE_FQ_NAME));
            }
        });
        this.primitives = storageManager.createLazyValue((Function0<? extends Primitives>)new Function0<Primitives>() {
            @Override
            public Primitives invoke() {
                final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType = new EnumMap<PrimitiveType, SimpleType>(PrimitiveType.class);
                final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType = new HashMap<KotlinType, SimpleType>();
                final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType = new HashMap<SimpleType, SimpleType>();
                for (final PrimitiveType primitive : PrimitiveType.values()) {
                    final SimpleType type = KotlinBuiltIns.this.getBuiltInTypeByClassName(primitive.getTypeName().asString());
                    final SimpleType arrayType = KotlinBuiltIns.this.getBuiltInTypeByClassName(primitive.getArrayTypeName().asString());
                    primitiveTypeToArrayKotlinType.put(primitive, arrayType);
                    primitiveKotlinTypeToKotlinArrayType.put(type, arrayType);
                    kotlinArrayTypeToPrimitiveKotlinType.put(arrayType, type);
                }
                return new Primitives((Map)primitiveTypeToArrayKotlinType, (Map)primitiveKotlinTypeToKotlinArrayType, (Map)kotlinArrayTypeToPrimitiveKotlinType);
            }
        });
        this.builtInClassesByName = storageManager.createMemoizedFunction((Function1<? super Name, ? extends ClassDescriptor>)new Function1<Name, ClassDescriptor>() {
            @Override
            public ClassDescriptor invoke(final Name name) {
                final ClassifierDescriptor classifier = KotlinBuiltIns.this.getBuiltInsPackageScope().getContributedClassifier(name, NoLookupLocation.FROM_BUILTINS);
                if (classifier == null) {
                    throw new AssertionError((Object)("Built-in class " + KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(name) + " is not found"));
                }
                if (!(classifier instanceof ClassDescriptor)) {
                    throw new AssertionError((Object)("Must be a class descriptor " + name + ", but was " + classifier));
                }
                return (ClassDescriptor)classifier;
            }
        });
    }
    
    protected void createBuiltInsModule(final boolean isFallback) {
        (this.builtInsModule = new ModuleDescriptorImpl(KotlinBuiltIns.BUILTINS_MODULE_NAME, this.storageManager, this, null)).initialize(BuiltInsLoader.Companion.getInstance().createPackageFragmentProvider(this.storageManager, this.builtInsModule, this.getClassDescriptorFactories(), this.getPlatformDependentDeclarationFilter(), this.getAdditionalClassPartsProvider(), isFallback));
        this.builtInsModule.setDependencies(this.builtInsModule);
    }
    
    public void setBuiltInsModule(@NotNull final ModuleDescriptorImpl module) {
        if (module == null) {
            $$$reportNull$$$0(1);
        }
        this.storageManager.compute((Function0<?>)new Function0<Void>() {
            @Override
            public Void invoke() {
                if (KotlinBuiltIns.this.builtInsModule != null) {
                    throw new AssertionError((Object)("Built-ins module is already set: " + KotlinBuiltIns.this.builtInsModule + " (attempting to reset to " + module + ")"));
                }
                KotlinBuiltIns.this.builtInsModule = module;
                return null;
            }
        });
    }
    
    @NotNull
    protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
        final AdditionalClassPartsProvider.None instance = AdditionalClassPartsProvider.None.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(2);
        }
        return instance;
    }
    
    @NotNull
    protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
        final PlatformDependentDeclarationFilter.NoPlatformDependent instance = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(3);
        }
        return instance;
    }
    
    @NotNull
    protected Iterable<ClassDescriptorFactory> getClassDescriptorFactories() {
        final List<BuiltInFictitiousFunctionClassFactory> singletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.storageManager, this.builtInsModule));
        if (singletonList == null) {
            $$$reportNull$$$0(4);
        }
        return (Iterable<ClassDescriptorFactory>)singletonList;
    }
    
    @NotNull
    protected StorageManager getStorageManager() {
        final StorageManager storageManager = this.storageManager;
        if (storageManager == null) {
            $$$reportNull$$$0(5);
        }
        return storageManager;
    }
    
    @NotNull
    public ModuleDescriptorImpl getBuiltInsModule() {
        final ModuleDescriptorImpl builtInsModule = this.builtInsModule;
        if (builtInsModule == null) {
            $$$reportNull$$$0(6);
        }
        return builtInsModule;
    }
    
    public static boolean isBuiltIn(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(8);
        }
        return DescriptorUtils.getParentOfType(descriptor, BuiltInsPackageFragment.class, false) != null;
    }
    
    public static boolean isUnderKotlinPackage(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(9);
        }
        for (DeclarationDescriptor current = descriptor; current != null; current = current.getContainingDeclaration()) {
            if (current instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor)current).getFqName().startsWith(KotlinBuiltIns.BUILT_INS_PACKAGE_NAME);
            }
        }
        return false;
    }
    
    @NotNull
    public MemberScope getBuiltInsPackageScope() {
        final MemberScope memberScope = this.builtInsModule.getPackage(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME).getMemberScope();
        if (memberScope == null) {
            $$$reportNull$$$0(10);
        }
        return memberScope;
    }
    
    @NotNull
    public ClassDescriptor getBuiltInClassByFqName(@NotNull final FqName fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(11);
        }
        final ClassDescriptor descriptor = DescriptorUtilKt.resolveClassByFqName(this.builtInsModule, fqName, NoLookupLocation.FROM_BUILTINS);
        assert descriptor != null : "Can't find built-in class " + fqName;
        final ClassDescriptor classDescriptor = descriptor;
        if (classDescriptor == null) {
            $$$reportNull$$$0(12);
        }
        return classDescriptor;
    }
    
    @NotNull
    private ClassDescriptor getBuiltInClassByName(@NotNull final String simpleName) {
        if (simpleName == null) {
            $$$reportNull$$$0(13);
        }
        final ClassDescriptor classDescriptor = this.builtInClassesByName.invoke(Name.identifier(simpleName));
        if (classDescriptor == null) {
            $$$reportNull$$$0(14);
        }
        return classDescriptor;
    }
    
    @NotNull
    public ClassDescriptor getAny() {
        return this.getBuiltInClassByName("Any");
    }
    
    @NotNull
    public ClassDescriptor getNothing() {
        return this.getBuiltInClassByName("Nothing");
    }
    
    @NotNull
    private ClassDescriptor getPrimitiveClassDescriptor(@NotNull final PrimitiveType type) {
        if (type == null) {
            $$$reportNull$$$0(15);
        }
        return this.getBuiltInClassByName(type.getTypeName().asString());
    }
    
    @NotNull
    public ClassDescriptor getArray() {
        return this.getBuiltInClassByName("Array");
    }
    
    @NotNull
    public ClassDescriptor getNumber() {
        return this.getBuiltInClassByName("Number");
    }
    
    @NotNull
    public ClassDescriptor getUnit() {
        return this.getBuiltInClassByName("Unit");
    }
    
    @NotNull
    public static String getFunctionName(final int parameterCount) {
        final String string = "Function" + parameterCount;
        if (string == null) {
            $$$reportNull$$$0(17);
        }
        return string;
    }
    
    @NotNull
    public static ClassId getFunctionClassId(final int parameterCount) {
        return new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, Name.identifier(getFunctionName(parameterCount)));
    }
    
    @NotNull
    public ClassDescriptor getFunction(final int parameterCount) {
        return this.getBuiltInClassByName(getFunctionName(parameterCount));
    }
    
    @NotNull
    public ClassDescriptor getSuspendFunction(final int parameterCount) {
        final Name name = Name.identifier(FunctionClassDescriptor.Kind.SuspendFunction.getClassNamePrefix() + parameterCount);
        final ClassDescriptor builtInClassByFqName = this.getBuiltInClassByFqName(DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE.child(name));
        if (builtInClassByFqName == null) {
            $$$reportNull$$$0(18);
        }
        return builtInClassByFqName;
    }
    
    @NotNull
    public ClassDescriptor getString() {
        return this.getBuiltInClassByName("String");
    }
    
    @NotNull
    public ClassDescriptor getComparable() {
        return this.getBuiltInClassByName("Comparable");
    }
    
    @NotNull
    public ClassDescriptor getKClass() {
        final ClassDescriptor builtInClassByFqName = this.getBuiltInClassByFqName(KotlinBuiltIns.FQ_NAMES.kClass.toSafe());
        if (builtInClassByFqName == null) {
            $$$reportNull$$$0(19);
        }
        return builtInClassByFqName;
    }
    
    @NotNull
    public ClassDescriptor getCollection() {
        final ClassDescriptor builtInClassByFqName = this.getBuiltInClassByFqName(KotlinBuiltIns.FQ_NAMES.collection);
        if (builtInClassByFqName == null) {
            $$$reportNull$$$0(33);
        }
        return builtInClassByFqName;
    }
    
    @NotNull
    private SimpleType getBuiltInTypeByClassName(@NotNull final String classSimpleName) {
        if (classSimpleName == null) {
            $$$reportNull$$$0(45);
        }
        final SimpleType defaultType = this.getBuiltInClassByName(classSimpleName).getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(46);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNothingType() {
        final SimpleType defaultType = this.getNothing().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(47);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNullableNothingType() {
        final SimpleType nullableAsSpecified = this.getNothingType().makeNullableAsSpecified(true);
        if (nullableAsSpecified == null) {
            $$$reportNull$$$0(48);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public SimpleType getAnyType() {
        final SimpleType defaultType = this.getAny().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(49);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNullableAnyType() {
        final SimpleType nullableAsSpecified = this.getAnyType().makeNullableAsSpecified(true);
        if (nullableAsSpecified == null) {
            $$$reportNull$$$0(50);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public SimpleType getDefaultBound() {
        final SimpleType nullableAnyType = this.getNullableAnyType();
        if (nullableAnyType == null) {
            $$$reportNull$$$0(51);
        }
        return nullableAnyType;
    }
    
    @NotNull
    public SimpleType getPrimitiveKotlinType(@NotNull final PrimitiveType type) {
        if (type == null) {
            $$$reportNull$$$0(52);
        }
        final SimpleType defaultType = this.getPrimitiveClassDescriptor(type).getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(53);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNumberType() {
        final SimpleType defaultType = this.getNumber().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(54);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getByteType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.BYTE);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(55);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getShortType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.SHORT);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(56);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getIntType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.INT);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(57);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getLongType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.LONG);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(58);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getFloatType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.FLOAT);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(59);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getDoubleType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.DOUBLE);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(60);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getCharType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.CHAR);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(61);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getBooleanType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.BOOLEAN);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(62);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getUnitType() {
        final SimpleType defaultType = this.getUnit().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(63);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getStringType() {
        final SimpleType defaultType = this.getString().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(64);
        }
        return defaultType;
    }
    
    @NotNull
    public KotlinType getArrayElementType(@NotNull final KotlinType arrayType) {
        if (arrayType == null) {
            $$$reportNull$$$0(66);
        }
        if (isArray(arrayType)) {
            if (arrayType.getArguments().size() != 1) {
                throw new IllegalStateException();
            }
            final KotlinType type = arrayType.getArguments().get(0).getType();
            if (type == null) {
                $$$reportNull$$$0(67);
            }
            return type;
        }
        else {
            final KotlinType notNullArrayType = TypeUtils.makeNotNullable(arrayType);
            final KotlinType primitiveType = this.primitives.invoke().kotlinArrayTypeToPrimitiveKotlinType.get(notNullArrayType);
            if (primitiveType != null) {
                final KotlinType kotlinType = primitiveType;
                if (kotlinType == null) {
                    $$$reportNull$$$0(68);
                }
                return kotlinType;
            }
            final ModuleDescriptor module = DescriptorUtils.getContainingModuleOrNull(notNullArrayType);
            if (module != null) {
                final KotlinType unsignedType = getElementTypeForUnsignedArray(notNullArrayType, module);
                if (unsignedType != null) {
                    final KotlinType kotlinType2 = unsignedType;
                    if (kotlinType2 == null) {
                        $$$reportNull$$$0(69);
                    }
                    return kotlinType2;
                }
            }
            throw new IllegalStateException("not array: " + arrayType);
        }
    }
    
    @Nullable
    private static KotlinType getElementTypeForUnsignedArray(@NotNull final KotlinType notNullArrayType, @NotNull final ModuleDescriptor module) {
        if (notNullArrayType == null) {
            $$$reportNull$$$0(70);
        }
        if (module == null) {
            $$$reportNull$$$0(71);
        }
        final ClassifierDescriptor descriptor = notNullArrayType.getConstructor().getDeclarationDescriptor();
        if (descriptor == null) {
            return null;
        }
        if (!UnsignedTypes.INSTANCE.isShortNameOfUnsignedArray(descriptor.getName())) {
            return null;
        }
        final ClassId arrayClassId = DescriptorUtilsKt.getClassId(descriptor);
        if (arrayClassId == null) {
            return null;
        }
        final ClassId elementClassId = UnsignedTypes.INSTANCE.getUnsignedClassIdByArrayClassId(arrayClassId);
        if (elementClassId == null) {
            return null;
        }
        final ClassDescriptor elementClassDescriptor = FindClassInModuleKt.findClassAcrossModuleDependencies(module, elementClassId);
        if (elementClassDescriptor == null) {
            return null;
        }
        return elementClassDescriptor.getDefaultType();
    }
    
    @NotNull
    public SimpleType getPrimitiveArrayKotlinType(@NotNull final PrimitiveType primitiveType) {
        if (primitiveType == null) {
            $$$reportNull$$$0(72);
        }
        final SimpleType simpleType = this.primitives.invoke().primitiveTypeToArrayKotlinType.get(primitiveType);
        if (simpleType == null) {
            $$$reportNull$$$0(73);
        }
        return simpleType;
    }
    
    public static boolean isPrimitiveArray(@NotNull final FqNameUnsafe arrayFqName) {
        if (arrayFqName == null) {
            $$$reportNull$$$0(75);
        }
        return KotlinBuiltIns.FQ_NAMES.arrayClassFqNameToPrimitiveType.get(arrayFqName) != null;
    }
    
    @Nullable
    public static PrimitiveType getPrimitiveType(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(76);
        }
        return KotlinBuiltIns.FQ_NAMES.primitiveTypeShortNames.contains(descriptor.getName()) ? KotlinBuiltIns.FQ_NAMES.fqNameToPrimitiveType.get(DescriptorUtils.getFqName(descriptor)) : null;
    }
    
    @Nullable
    public static PrimitiveType getPrimitiveArrayType(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(77);
        }
        return KotlinBuiltIns.FQ_NAMES.primitiveArrayTypeShortNames.contains(descriptor.getName()) ? KotlinBuiltIns.FQ_NAMES.arrayClassFqNameToPrimitiveType.get(DescriptorUtils.getFqName(descriptor)) : null;
    }
    
    @NotNull
    public SimpleType getArrayType(@NotNull final Variance projectionType, @NotNull final KotlinType argument) {
        if (projectionType == null) {
            $$$reportNull$$$0(78);
        }
        if (argument == null) {
            $$$reportNull$$$0(79);
        }
        final List<TypeProjectionImpl> types = Collections.singletonList(new TypeProjectionImpl(projectionType, argument));
        final SimpleType simpleNotNullType = KotlinTypeFactory.simpleNotNullType(Annotations.Companion.getEMPTY(), this.getArray(), types);
        if (simpleNotNullType == null) {
            $$$reportNull$$$0(80);
        }
        return simpleNotNullType;
    }
    
    public static boolean isArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(84);
        }
        return isConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES.array);
    }
    
    public static boolean isArrayOrPrimitiveArray(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(85);
        }
        return classFqNameEquals(descriptor, KotlinBuiltIns.FQ_NAMES.array) || getPrimitiveArrayType(descriptor) != null;
    }
    
    public static boolean isPrimitiveArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(87);
        }
        final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        return descriptor != null && getPrimitiveArrayType(descriptor) != null;
    }
    
    public static boolean isPrimitiveType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(90);
        }
        return !type.isMarkedNullable() && isPrimitiveTypeOrNullablePrimitiveType(type);
    }
    
    public static boolean isPrimitiveTypeOrNullablePrimitiveType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(91);
        }
        final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        return descriptor instanceof ClassDescriptor && isPrimitiveClass((ClassDescriptor)descriptor);
    }
    
    public static boolean isPrimitiveClass(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(92);
        }
        return getPrimitiveType(descriptor) != null;
    }
    
    private static boolean isConstructedFromGivenClass(@NotNull final KotlinType type, @NotNull final FqNameUnsafe fqName) {
        if (type == null) {
            $$$reportNull$$$0(93);
        }
        if (fqName == null) {
            $$$reportNull$$$0(94);
        }
        return isTypeConstructorForGivenClass(type.getConstructor(), fqName);
    }
    
    public static boolean isTypeConstructorForGivenClass(@NotNull final TypeConstructor typeConstructor, @NotNull final FqNameUnsafe fqName) {
        if (typeConstructor == null) {
            $$$reportNull$$$0(97);
        }
        if (fqName == null) {
            $$$reportNull$$$0(98);
        }
        final ClassifierDescriptor descriptor = typeConstructor.getDeclarationDescriptor();
        return descriptor instanceof ClassDescriptor && classFqNameEquals(descriptor, fqName);
    }
    
    private static boolean classFqNameEquals(@NotNull final ClassifierDescriptor descriptor, @NotNull final FqNameUnsafe fqName) {
        if (descriptor == null) {
            $$$reportNull$$$0(99);
        }
        if (fqName == null) {
            $$$reportNull$$$0(100);
        }
        return descriptor.getName().equals(fqName.shortName()) && fqName.equals(DescriptorUtils.getFqName(descriptor));
    }
    
    private static boolean isNotNullConstructedFromGivenClass(@NotNull final KotlinType type, @NotNull final FqNameUnsafe fqName) {
        if (type == null) {
            $$$reportNull$$$0(101);
        }
        if (fqName == null) {
            $$$reportNull$$$0(102);
        }
        return !type.isMarkedNullable() && isConstructedFromGivenClass(type, fqName);
    }
    
    public static boolean isSpecialClassWithNoSupertypes(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(103);
        }
        return classFqNameEquals(descriptor, KotlinBuiltIns.FQ_NAMES.any) || classFqNameEquals(descriptor, KotlinBuiltIns.FQ_NAMES.nothing);
    }
    
    public static boolean isAny(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(104);
        }
        return classFqNameEquals(descriptor, KotlinBuiltIns.FQ_NAMES.any);
    }
    
    public static boolean isBoolean(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(106);
        }
        return isConstructedFromGivenClassAndNotNullable(type, KotlinBuiltIns.FQ_NAMES._boolean);
    }
    
    public static boolean isChar(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(110);
        }
        return isConstructedFromGivenClassAndNotNullable(type, KotlinBuiltIns.FQ_NAMES._char);
    }
    
    public static boolean isInt(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(112);
        }
        return isConstructedFromGivenClassAndNotNullable(type, KotlinBuiltIns.FQ_NAMES._int);
    }
    
    public static boolean isByte(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(113);
        }
        return isConstructedFromGivenClassAndNotNullable(type, KotlinBuiltIns.FQ_NAMES._byte);
    }
    
    public static boolean isLong(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(114);
        }
        return isConstructedFromGivenClassAndNotNullable(type, KotlinBuiltIns.FQ_NAMES._long);
    }
    
    public static boolean isShort(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(116);
        }
        return isConstructedFromGivenClassAndNotNullable(type, KotlinBuiltIns.FQ_NAMES._short);
    }
    
    public static boolean isFloat(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(117);
        }
        return isFloatOrNullableFloat(type) && !type.isMarkedNullable();
    }
    
    public static boolean isFloatOrNullableFloat(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(118);
        }
        return isConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES._float);
    }
    
    public static boolean isDouble(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(119);
        }
        return isDoubleOrNullableDouble(type) && !type.isMarkedNullable();
    }
    
    public static boolean isDoubleOrNullableDouble(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(124);
        }
        return isConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES._double);
    }
    
    private static boolean isConstructedFromGivenClassAndNotNullable(@NotNull final KotlinType type, @NotNull final FqNameUnsafe fqName) {
        if (type == null) {
            $$$reportNull$$$0(125);
        }
        if (fqName == null) {
            $$$reportNull$$$0(126);
        }
        return isConstructedFromGivenClass(type, fqName) && !type.isMarkedNullable();
    }
    
    public static boolean isNothing(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(127);
        }
        return isNothingOrNullableNothing(type) && !TypeUtils.isNullableType(type);
    }
    
    public static boolean isNothingOrNullableNothing(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(129);
        }
        return isConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES.nothing);
    }
    
    public static boolean isAnyOrNullableAny(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(130);
        }
        return isConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES.any);
    }
    
    public static boolean isNullableAny(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(131);
        }
        return isAnyOrNullableAny(type) && type.isMarkedNullable();
    }
    
    public static boolean isDefaultBound(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(132);
        }
        return isNullableAny(type);
    }
    
    public static boolean isUnit(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(133);
        }
        return isNotNullConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES.unit);
    }
    
    public static boolean isString(@Nullable final KotlinType type) {
        return type != null && isNotNullConstructedFromGivenClass(type, KotlinBuiltIns.FQ_NAMES.string);
    }
    
    public static boolean isKClass(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(147);
        }
        return classFqNameEquals(descriptor, KotlinBuiltIns.FQ_NAMES.kClass);
    }
    
    public static boolean isDeprecated(@NotNull final DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(150);
        }
        if (declarationDescriptor.getOriginal().getAnnotations().hasAnnotation(KotlinBuiltIns.FQ_NAMES.deprecated)) {
            return true;
        }
        if (declarationDescriptor instanceof PropertyDescriptor) {
            final boolean isVar = ((PropertyDescriptor)declarationDescriptor).isVar();
            final PropertyGetterDescriptor getter = ((PropertyDescriptor)declarationDescriptor).getGetter();
            final PropertySetterDescriptor setter = ((PropertyDescriptor)declarationDescriptor).getSetter();
            return getter != null && isDeprecated(getter) && (!isVar || (setter != null && isDeprecated(setter)));
        }
        return false;
    }
    
    public static FqName getPrimitiveFqName(@NotNull final PrimitiveType primitiveType) {
        if (primitiveType == null) {
            $$$reportNull$$$0(152);
        }
        return KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType.getTypeName());
    }
    
    static {
        BUILT_INS_PACKAGE_NAME = Name.identifier("kotlin");
        BUILT_INS_PACKAGE_FQ_NAME = FqName.topLevel(KotlinBuiltIns.BUILT_INS_PACKAGE_NAME);
        ANNOTATION_PACKAGE_FQ_NAME = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier("annotation"));
        COLLECTIONS_PACKAGE_FQ_NAME = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier("collections"));
        RANGES_PACKAGE_FQ_NAME = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier("ranges"));
        TEXT_PACKAGE_FQ_NAME = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier("text"));
        BUILT_INS_PACKAGE_FQ_NAMES = SetsKt__SetsKt.setOf(new FqName[] { KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, KotlinBuiltIns.COLLECTIONS_PACKAGE_FQ_NAME, KotlinBuiltIns.RANGES_PACKAGE_FQ_NAME, KotlinBuiltIns.ANNOTATION_PACKAGE_FQ_NAME, ReflectionTypesKt.getKOTLIN_REFLECT_FQ_NAME(), KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier("internal")), DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE });
        FQ_NAMES = new FqNames();
        BUILTINS_MODULE_NAME = Name.special("<built-ins module>");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 2,  3,  4,  5,  6,  7,  10,  12,  14,  
                 17,  18,  19,  20,  21,  22,  23,  24,  
                 25,  26,  27,  28,  29,  30,  31,  32,  
                 33,  34,  35,  36,  37,  38,  39,  40,  
                 41,  42,  43,  44,  46,  47,  48,  49,  
                 50,  51,  53,  54,  55,  56,  57,  58,  
                 59,  60,  61,  62,  63,  64,  65,  67,  
                 68,  69,  73,  80,  82,  83 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "storageManager";
                break;
            }
            case 1:
            case 71: {
                array[0] = "module";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 67:
            case 68:
            case 69:
            case 73:
            case 80:
            case 82:
            case 83: {
                array[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            }
            case 8:
            case 9:
            case 76:
            case 77:
            case 85:
            case 92:
            case 99:
            case 103:
            case 104:
            case 136:
            case 137:
            case 139:
            case 147:
            case 148:
            case 149: {
                array[0] = "descriptor";
                break;
            }
            case 11:
            case 94:
            case 96:
            case 98:
            case 100:
            case 102:
            case 126: {
                array[0] = "fqName";
                break;
            }
            case 13: {
                array[0] = "simpleName";
                break;
            }
            case 15:
            case 16:
            case 52:
            case 84:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 93:
            case 95:
            case 101:
            case 105:
            case 106:
            case 107:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 138:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 151: {
                array[0] = "type";
                break;
            }
            case 45: {
                array[0] = "classSimpleName";
                break;
            }
            case 66: {
                array[0] = "arrayType";
                break;
            }
            case 70: {
                array[0] = "notNullArrayType";
                break;
            }
            case 72:
            case 152: {
                array[0] = "primitiveType";
                break;
            }
            case 74: {
                array[0] = "kotlinType";
                break;
            }
            case 75: {
                array[0] = "arrayFqName";
                break;
            }
            case 78: {
                array[0] = "projectionType";
                break;
            }
            case 79:
            case 81: {
                array[0] = "argument";
                break;
            }
            case 97: {
                array[0] = "typeConstructor";
                break;
            }
            case 108: {
                array[0] = "classDescriptor";
                break;
            }
            case 150: {
                array[0] = "declarationDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            }
            case 2: {
                array[1] = "getAdditionalClassPartsProvider";
                break;
            }
            case 3: {
                array[1] = "getPlatformDependentDeclarationFilter";
                break;
            }
            case 4: {
                array[1] = "getClassDescriptorFactories";
                break;
            }
            case 5: {
                array[1] = "getStorageManager";
                break;
            }
            case 6: {
                array[1] = "getBuiltInsModule";
                break;
            }
            case 7: {
                array[1] = "getBuiltInPackagesImportedByDefault";
                break;
            }
            case 10: {
                array[1] = "getBuiltInsPackageScope";
                break;
            }
            case 12: {
                array[1] = "getBuiltInClassByFqName";
                break;
            }
            case 14: {
                array[1] = "getBuiltInClassByName";
                break;
            }
            case 17: {
                array[1] = "getFunctionName";
                break;
            }
            case 18: {
                array[1] = "getSuspendFunction";
                break;
            }
            case 19: {
                array[1] = "getKClass";
                break;
            }
            case 20: {
                array[1] = "getKDeclarationContainer";
                break;
            }
            case 21: {
                array[1] = "getKCallable";
                break;
            }
            case 22: {
                array[1] = "getKProperty";
                break;
            }
            case 23: {
                array[1] = "getKProperty0";
                break;
            }
            case 24: {
                array[1] = "getKProperty1";
                break;
            }
            case 25: {
                array[1] = "getKProperty2";
                break;
            }
            case 26: {
                array[1] = "getKMutableProperty0";
                break;
            }
            case 27: {
                array[1] = "getKMutableProperty1";
                break;
            }
            case 28: {
                array[1] = "getKMutableProperty2";
                break;
            }
            case 29: {
                array[1] = "getIterator";
                break;
            }
            case 30: {
                array[1] = "getIterable";
                break;
            }
            case 31: {
                array[1] = "getMutableIterable";
                break;
            }
            case 32: {
                array[1] = "getMutableIterator";
                break;
            }
            case 33: {
                array[1] = "getCollection";
                break;
            }
            case 34: {
                array[1] = "getMutableCollection";
                break;
            }
            case 35: {
                array[1] = "getList";
                break;
            }
            case 36: {
                array[1] = "getMutableList";
                break;
            }
            case 37: {
                array[1] = "getSet";
                break;
            }
            case 38: {
                array[1] = "getMutableSet";
                break;
            }
            case 39: {
                array[1] = "getMap";
                break;
            }
            case 40: {
                array[1] = "getMutableMap";
                break;
            }
            case 41: {
                array[1] = "getMapEntry";
                break;
            }
            case 42: {
                array[1] = "getMutableMapEntry";
                break;
            }
            case 43: {
                array[1] = "getListIterator";
                break;
            }
            case 44: {
                array[1] = "getMutableListIterator";
                break;
            }
            case 46: {
                array[1] = "getBuiltInTypeByClassName";
                break;
            }
            case 47: {
                array[1] = "getNothingType";
                break;
            }
            case 48: {
                array[1] = "getNullableNothingType";
                break;
            }
            case 49: {
                array[1] = "getAnyType";
                break;
            }
            case 50: {
                array[1] = "getNullableAnyType";
                break;
            }
            case 51: {
                array[1] = "getDefaultBound";
                break;
            }
            case 53: {
                array[1] = "getPrimitiveKotlinType";
                break;
            }
            case 54: {
                array[1] = "getNumberType";
                break;
            }
            case 55: {
                array[1] = "getByteType";
                break;
            }
            case 56: {
                array[1] = "getShortType";
                break;
            }
            case 57: {
                array[1] = "getIntType";
                break;
            }
            case 58: {
                array[1] = "getLongType";
                break;
            }
            case 59: {
                array[1] = "getFloatType";
                break;
            }
            case 60: {
                array[1] = "getDoubleType";
                break;
            }
            case 61: {
                array[1] = "getCharType";
                break;
            }
            case 62: {
                array[1] = "getBooleanType";
                break;
            }
            case 63: {
                array[1] = "getUnitType";
                break;
            }
            case 64: {
                array[1] = "getStringType";
                break;
            }
            case 65: {
                array[1] = "getIterableType";
                break;
            }
            case 67:
            case 68:
            case 69: {
                array[1] = "getArrayElementType";
                break;
            }
            case 73: {
                array[1] = "getPrimitiveArrayKotlinType";
                break;
            }
            case 80: {
                array[1] = "getArrayType";
                break;
            }
            case 82: {
                array[1] = "getEnumType";
                break;
            }
            case 83: {
                array[1] = "getAnnotationType";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 1: {
                array[2] = "setBuiltInsModule";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 67:
            case 68:
            case 69:
            case 73:
            case 80:
            case 82:
            case 83: {
                break;
            }
            case 8: {
                array[2] = "isBuiltIn";
                break;
            }
            case 9: {
                array[2] = "isUnderKotlinPackage";
                break;
            }
            case 11: {
                array[2] = "getBuiltInClassByFqName";
                break;
            }
            case 13: {
                array[2] = "getBuiltInClassByName";
                break;
            }
            case 15: {
                array[2] = "getPrimitiveClassDescriptor";
                break;
            }
            case 16: {
                array[2] = "getPrimitiveArrayClassDescriptor";
                break;
            }
            case 45: {
                array[2] = "getBuiltInTypeByClassName";
                break;
            }
            case 52: {
                array[2] = "getPrimitiveKotlinType";
                break;
            }
            case 66: {
                array[2] = "getArrayElementType";
                break;
            }
            case 70:
            case 71: {
                array[2] = "getElementTypeForUnsignedArray";
                break;
            }
            case 72: {
                array[2] = "getPrimitiveArrayKotlinType";
                break;
            }
            case 74: {
                array[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            }
            case 75:
            case 87: {
                array[2] = "isPrimitiveArray";
                break;
            }
            case 76:
            case 89: {
                array[2] = "getPrimitiveType";
                break;
            }
            case 77: {
                array[2] = "getPrimitiveArrayType";
                break;
            }
            case 78:
            case 79: {
                array[2] = "getArrayType";
                break;
            }
            case 81: {
                array[2] = "getEnumType";
                break;
            }
            case 84: {
                array[2] = "isArray";
                break;
            }
            case 85:
            case 86: {
                array[2] = "isArrayOrPrimitiveArray";
                break;
            }
            case 88: {
                array[2] = "getPrimitiveArrayElementType";
                break;
            }
            case 90: {
                array[2] = "isPrimitiveType";
                break;
            }
            case 91: {
                array[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            }
            case 92: {
                array[2] = "isPrimitiveClass";
                break;
            }
            case 93:
            case 94:
            case 95:
            case 96: {
                array[2] = "isConstructedFromGivenClass";
                break;
            }
            case 97:
            case 98: {
                array[2] = "isTypeConstructorForGivenClass";
                break;
            }
            case 99:
            case 100: {
                array[2] = "classFqNameEquals";
                break;
            }
            case 101:
            case 102: {
                array[2] = "isNotNullConstructedFromGivenClass";
                break;
            }
            case 103: {
                array[2] = "isSpecialClassWithNoSupertypes";
                break;
            }
            case 104:
            case 105: {
                array[2] = "isAny";
                break;
            }
            case 106:
            case 108: {
                array[2] = "isBoolean";
                break;
            }
            case 107: {
                array[2] = "isBooleanOrNullableBoolean";
                break;
            }
            case 109: {
                array[2] = "isNumber";
                break;
            }
            case 110: {
                array[2] = "isChar";
                break;
            }
            case 111: {
                array[2] = "isCharOrNullableChar";
                break;
            }
            case 112: {
                array[2] = "isInt";
                break;
            }
            case 113: {
                array[2] = "isByte";
                break;
            }
            case 114: {
                array[2] = "isLong";
                break;
            }
            case 115: {
                array[2] = "isLongOrNullableLong";
                break;
            }
            case 116: {
                array[2] = "isShort";
                break;
            }
            case 117: {
                array[2] = "isFloat";
                break;
            }
            case 118: {
                array[2] = "isFloatOrNullableFloat";
                break;
            }
            case 119: {
                array[2] = "isDouble";
                break;
            }
            case 120: {
                array[2] = "isUByte";
                break;
            }
            case 121: {
                array[2] = "isUShort";
                break;
            }
            case 122: {
                array[2] = "isUInt";
                break;
            }
            case 123: {
                array[2] = "isULong";
                break;
            }
            case 124: {
                array[2] = "isDoubleOrNullableDouble";
                break;
            }
            case 125:
            case 126: {
                array[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            }
            case 127: {
                array[2] = "isNothing";
                break;
            }
            case 128: {
                array[2] = "isNullableNothing";
                break;
            }
            case 129: {
                array[2] = "isNothingOrNullableNothing";
                break;
            }
            case 130: {
                array[2] = "isAnyOrNullableAny";
                break;
            }
            case 131: {
                array[2] = "isNullableAny";
                break;
            }
            case 132: {
                array[2] = "isDefaultBound";
                break;
            }
            case 133: {
                array[2] = "isUnit";
                break;
            }
            case 134: {
                array[2] = "isUnitOrNullableUnit";
                break;
            }
            case 135: {
                array[2] = "isBooleanOrSubtype";
                break;
            }
            case 136: {
                array[2] = "isMemberOfAny";
                break;
            }
            case 137:
            case 138: {
                array[2] = "isEnum";
                break;
            }
            case 139:
            case 140: {
                array[2] = "isComparable";
                break;
            }
            case 141: {
                array[2] = "isCollectionOrNullableCollection";
                break;
            }
            case 142: {
                array[2] = "isListOrNullableList";
                break;
            }
            case 143: {
                array[2] = "isSetOrNullableSet";
                break;
            }
            case 144: {
                array[2] = "isMapOrNullableMap";
                break;
            }
            case 145: {
                array[2] = "isIterableOrNullableIterable";
                break;
            }
            case 146: {
                array[2] = "isThrowableOrNullableThrowable";
                break;
            }
            case 147: {
                array[2] = "isKClass";
                break;
            }
            case 148: {
                array[2] = "isNonPrimitiveArray";
                break;
            }
            case 149: {
                array[2] = "isCloneable";
                break;
            }
            case 150: {
                array[2] = "isDeprecated";
                break;
            }
            case 151: {
                array[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            }
            case 152: {
                array[2] = "getPrimitiveFqName";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  4,  5,  6,  7,  10,  12,  14,  
                 17,  18,  19,  20,  21,  22,  23,  24,  
                 25,  26,  27,  28,  29,  30,  31,  32,  
                 33,  34,  35,  36,  37,  38,  39,  40,  
                 41,  42,  43,  44,  46,  47,  48,  49,  
                 50,  51,  53,  54,  55,  56,  57,  58,  
                 59,  60,  61,  62,  63,  64,  65,  67,  
                 68,  69,  73,  80,  82,  83 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 2,  3,  4,  5,  6,  7,  10,  12,  14,  
                 17,  18,  19,  20,  21,  22,  23,  24,  
                 25,  26,  27,  28,  29,  30,  31,  32,  
                 33,  34,  35,  36,  37,  38,  39,  40,  
                 41,  42,  43,  44,  46,  47,  48,  49,  
                 50,  51,  53,  54,  55,  56,  57,  58,  
                 59,  60,  61,  62,  63,  64,  65,  67,  
                 68,  69,  73,  80,  82,  83 -> new IllegalStateException(format);
        };
    }
    
    private static class Primitives
    {
        public final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType;
        public final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType;
        public final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType;
        
        private Primitives(@NotNull final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType, @NotNull final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType, @NotNull final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType) {
            if (primitiveTypeToArrayKotlinType == null) {
                $$$reportNull$$$0(0);
            }
            if (primitiveKotlinTypeToKotlinArrayType == null) {
                $$$reportNull$$$0(1);
            }
            if (kotlinArrayTypeToPrimitiveKotlinType == null) {
                $$$reportNull$$$0(2);
            }
            this.primitiveTypeToArrayKotlinType = primitiveTypeToArrayKotlinType;
            this.primitiveKotlinTypeToKotlinArrayType = primitiveKotlinTypeToKotlinArrayType;
            this.kotlinArrayTypeToPrimitiveKotlinType = kotlinArrayTypeToPrimitiveKotlinType;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "primitiveTypeToArrayKotlinType";
                    break;
                }
                case 1: {
                    array[0] = "primitiveKotlinTypeToKotlinArrayType";
                    break;
                }
                case 2: {
                    array[0] = "kotlinArrayTypeToPrimitiveKotlinType";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            array[2] = "<init>";
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
    
    public static class FqNames
    {
        public final FqNameUnsafe any;
        public final FqNameUnsafe nothing;
        public final FqNameUnsafe cloneable;
        public final FqName suppress;
        public final FqNameUnsafe unit;
        public final FqNameUnsafe charSequence;
        public final FqNameUnsafe string;
        public final FqNameUnsafe array;
        public final FqNameUnsafe _boolean;
        public final FqNameUnsafe _char;
        public final FqNameUnsafe _byte;
        public final FqNameUnsafe _short;
        public final FqNameUnsafe _int;
        public final FqNameUnsafe _long;
        public final FqNameUnsafe _float;
        public final FqNameUnsafe _double;
        public final FqNameUnsafe number;
        public final FqNameUnsafe _enum;
        public final FqNameUnsafe functionSupertype;
        public final FqName throwable;
        public final FqName comparable;
        public final FqNameUnsafe intRange;
        public final FqNameUnsafe longRange;
        public final FqName deprecated;
        public final FqName deprecationLevel;
        public final FqName replaceWith;
        public final FqName extensionFunctionType;
        public final FqName parameterName;
        public final FqName annotation;
        public final FqName target;
        public final FqName annotationTarget;
        public final FqName annotationRetention;
        public final FqName retention;
        public final FqName repeatable;
        public final FqName mustBeDocumented;
        public final FqName unsafeVariance;
        public final FqName publishedApi;
        public final FqName iterator;
        public final FqName iterable;
        public final FqName collection;
        public final FqName list;
        public final FqName listIterator;
        public final FqName set;
        public final FqName map;
        public final FqName mapEntry;
        public final FqName mutableIterator;
        public final FqName mutableIterable;
        public final FqName mutableCollection;
        public final FqName mutableList;
        public final FqName mutableListIterator;
        public final FqName mutableSet;
        public final FqName mutableMap;
        public final FqName mutableMapEntry;
        public final FqNameUnsafe kClass;
        public final FqNameUnsafe kCallable;
        public final FqNameUnsafe kProperty0;
        public final FqNameUnsafe kProperty1;
        public final FqNameUnsafe kProperty2;
        public final FqNameUnsafe kMutableProperty0;
        public final FqNameUnsafe kMutableProperty1;
        public final FqNameUnsafe kMutableProperty2;
        public final FqNameUnsafe kPropertyFqName;
        public final FqNameUnsafe kMutablePropertyFqName;
        public final ClassId kProperty;
        public final FqNameUnsafe kDeclarationContainer;
        public final FqName uByteFqName;
        public final FqName uShortFqName;
        public final FqName uIntFqName;
        public final FqName uLongFqName;
        public final ClassId uByte;
        public final ClassId uShort;
        public final ClassId uInt;
        public final ClassId uLong;
        public final Set<Name> primitiveTypeShortNames;
        public final Set<Name> primitiveArrayTypeShortNames;
        public final Map<FqNameUnsafe, PrimitiveType> fqNameToPrimitiveType;
        public final Map<FqNameUnsafe, PrimitiveType> arrayClassFqNameToPrimitiveType;
        
        public FqNames() {
            this.any = fqNameUnsafe("Any");
            this.nothing = fqNameUnsafe("Nothing");
            this.cloneable = fqNameUnsafe("Cloneable");
            this.suppress = fqName("Suppress");
            this.unit = fqNameUnsafe("Unit");
            this.charSequence = fqNameUnsafe("CharSequence");
            this.string = fqNameUnsafe("String");
            this.array = fqNameUnsafe("Array");
            this._boolean = fqNameUnsafe("Boolean");
            this._char = fqNameUnsafe("Char");
            this._byte = fqNameUnsafe("Byte");
            this._short = fqNameUnsafe("Short");
            this._int = fqNameUnsafe("Int");
            this._long = fqNameUnsafe("Long");
            this._float = fqNameUnsafe("Float");
            this._double = fqNameUnsafe("Double");
            this.number = fqNameUnsafe("Number");
            this._enum = fqNameUnsafe("Enum");
            this.functionSupertype = fqNameUnsafe("Function");
            this.throwable = fqName("Throwable");
            this.comparable = fqName("Comparable");
            this.intRange = rangesFqName("IntRange");
            this.longRange = rangesFqName("LongRange");
            this.deprecated = fqName("Deprecated");
            this.deprecationLevel = fqName("DeprecationLevel");
            this.replaceWith = fqName("ReplaceWith");
            this.extensionFunctionType = fqName("ExtensionFunctionType");
            this.parameterName = fqName("ParameterName");
            this.annotation = fqName("Annotation");
            this.target = annotationName("Target");
            this.annotationTarget = annotationName("AnnotationTarget");
            this.annotationRetention = annotationName("AnnotationRetention");
            this.retention = annotationName("Retention");
            this.repeatable = annotationName("Repeatable");
            this.mustBeDocumented = annotationName("MustBeDocumented");
            this.unsafeVariance = fqName("UnsafeVariance");
            this.publishedApi = fqName("PublishedApi");
            this.iterator = collectionsFqName("Iterator");
            this.iterable = collectionsFqName("Iterable");
            this.collection = collectionsFqName("Collection");
            this.list = collectionsFqName("List");
            this.listIterator = collectionsFqName("ListIterator");
            this.set = collectionsFqName("Set");
            this.map = collectionsFqName("Map");
            this.mapEntry = this.map.child(Name.identifier("Entry"));
            this.mutableIterator = collectionsFqName("MutableIterator");
            this.mutableIterable = collectionsFqName("MutableIterable");
            this.mutableCollection = collectionsFqName("MutableCollection");
            this.mutableList = collectionsFqName("MutableList");
            this.mutableListIterator = collectionsFqName("MutableListIterator");
            this.mutableSet = collectionsFqName("MutableSet");
            this.mutableMap = collectionsFqName("MutableMap");
            this.mutableMapEntry = this.mutableMap.child(Name.identifier("MutableEntry"));
            this.kClass = reflect("KClass");
            this.kCallable = reflect("KCallable");
            this.kProperty0 = reflect("KProperty0");
            this.kProperty1 = reflect("KProperty1");
            this.kProperty2 = reflect("KProperty2");
            this.kMutableProperty0 = reflect("KMutableProperty0");
            this.kMutableProperty1 = reflect("KMutableProperty1");
            this.kMutableProperty2 = reflect("KMutableProperty2");
            this.kPropertyFqName = reflect("KProperty");
            this.kMutablePropertyFqName = reflect("KMutableProperty");
            this.kProperty = ClassId.topLevel(this.kPropertyFqName.toSafe());
            this.kDeclarationContainer = reflect("KDeclarationContainer");
            this.uByteFqName = fqName("UByte");
            this.uShortFqName = fqName("UShort");
            this.uIntFqName = fqName("UInt");
            this.uLongFqName = fqName("ULong");
            this.uByte = ClassId.topLevel(this.uByteFqName);
            this.uShort = ClassId.topLevel(this.uShortFqName);
            this.uInt = ClassId.topLevel(this.uIntFqName);
            this.uLong = ClassId.topLevel(this.uLongFqName);
            this.primitiveTypeShortNames = (Set<Name>)CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
            this.primitiveArrayTypeShortNames = (Set<Name>)CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
            this.fqNameToPrimitiveType = (Map<FqNameUnsafe, PrimitiveType>)CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
            this.arrayClassFqNameToPrimitiveType = (Map<FqNameUnsafe, PrimitiveType>)CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (final PrimitiveType primitiveType : PrimitiveType.values()) {
                this.primitiveTypeShortNames.add(primitiveType.getTypeName());
                this.primitiveArrayTypeShortNames.add(primitiveType.getArrayTypeName());
                this.fqNameToPrimitiveType.put(fqNameUnsafe(primitiveType.getTypeName().asString()), primitiveType);
                this.arrayClassFqNameToPrimitiveType.put(fqNameUnsafe(primitiveType.getArrayTypeName().asString()), primitiveType);
            }
        }
        
        @NotNull
        private static FqNameUnsafe fqNameUnsafe(@NotNull final String simpleName) {
            if (simpleName == null) {
                $$$reportNull$$$0(0);
            }
            final FqNameUnsafe unsafe = fqName(simpleName).toUnsafe();
            if (unsafe == null) {
                $$$reportNull$$$0(1);
            }
            return unsafe;
        }
        
        @NotNull
        private static FqName fqName(@NotNull final String simpleName) {
            if (simpleName == null) {
                $$$reportNull$$$0(2);
            }
            final FqName child = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(simpleName));
            if (child == null) {
                $$$reportNull$$$0(3);
            }
            return child;
        }
        
        @NotNull
        private static FqName collectionsFqName(@NotNull final String simpleName) {
            if (simpleName == null) {
                $$$reportNull$$$0(4);
            }
            final FqName child = KotlinBuiltIns.COLLECTIONS_PACKAGE_FQ_NAME.child(Name.identifier(simpleName));
            if (child == null) {
                $$$reportNull$$$0(5);
            }
            return child;
        }
        
        @NotNull
        private static FqNameUnsafe rangesFqName(@NotNull final String simpleName) {
            if (simpleName == null) {
                $$$reportNull$$$0(6);
            }
            final FqNameUnsafe unsafe = KotlinBuiltIns.RANGES_PACKAGE_FQ_NAME.child(Name.identifier(simpleName)).toUnsafe();
            if (unsafe == null) {
                $$$reportNull$$$0(7);
            }
            return unsafe;
        }
        
        @NotNull
        private static FqNameUnsafe reflect(@NotNull final String simpleName) {
            if (simpleName == null) {
                $$$reportNull$$$0(8);
            }
            final FqNameUnsafe unsafe = ReflectionTypesKt.getKOTLIN_REFLECT_FQ_NAME().child(Name.identifier(simpleName)).toUnsafe();
            if (unsafe == null) {
                $$$reportNull$$$0(9);
            }
            return unsafe;
        }
        
        @NotNull
        private static FqName annotationName(@NotNull final String simpleName) {
            if (simpleName == null) {
                $$$reportNull$$$0(10);
            }
            final FqName child = KotlinBuiltIns.ANNOTATION_PACKAGE_FQ_NAME.child(Name.identifier(simpleName));
            if (child == null) {
                $$$reportNull$$$0(11);
            }
            return child;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 1,  3,  5,  7,  9,  11 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "simpleName";
                    break;
                }
                case 1:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames";
                    break;
                }
                case 1: {
                    array[1] = "fqNameUnsafe";
                    break;
                }
                case 3: {
                    array[1] = "fqName";
                    break;
                }
                case 5: {
                    array[1] = "collectionsFqName";
                    break;
                }
                case 7: {
                    array[1] = "rangesFqName";
                    break;
                }
                case 9: {
                    array[1] = "reflect";
                    break;
                }
                case 11: {
                    array[1] = "annotationName";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "fqNameUnsafe";
                    break;
                }
                case 1:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11: {
                    break;
                }
                case 2: {
                    array[2] = "fqName";
                    break;
                }
                case 4: {
                    array[2] = "collectionsFqName";
                    break;
                }
                case 6: {
                    array[2] = "rangesFqName";
                    break;
                }
                case 8: {
                    array[2] = "reflect";
                    break;
                }
                case 10: {
                    array[2] = "annotationName";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1,  3,  5,  7,  9,  11 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 1,  3,  5,  7,  9,  11 -> new IllegalStateException(format);
            };
        }
    }
}
