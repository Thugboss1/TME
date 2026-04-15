// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.Serializable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;

public class JvmBuiltInsSettings implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final JavaToKotlinClassMap j2kClassMap;
    private final Lazy ownerModuleDescriptor$delegate;
    private final Lazy isAdditionalBuiltInsFeatureSupported$delegate;
    private final KotlinType mockSerializableType;
    private final NotNullLazyValue cloneableType$delegate;
    private final CacheWithNotNullValues<FqName, ClassDescriptor> javaAnalogueClassesWithCustomSupertypeCache;
    private final NotNullLazyValue notConsideredDeprecation$delegate;
    private final ModuleDescriptor moduleDescriptor;
    @NotNull
    private static final Set<String> DROP_LIST_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> BLACK_LIST_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> WHITE_LIST_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> MUTABLE_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> BLACK_LIST_CONSTRUCTOR_SIGNATURES;
    @NotNull
    private static final Set<String> WHITE_LIST_CONSTRUCTOR_SIGNATURES;
    public static final Companion Companion;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsSettings.class), "ownerModuleDescriptor", "getOwnerModuleDescriptor()Lorg/jetbrains/kotlin/descriptors/ModuleDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsSettings.class), "isAdditionalBuiltInsFeatureSupported", "isAdditionalBuiltInsFeatureSupported()Z")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsSettings.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsSettings.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;")) };
        Companion = new Companion(null);
        DROP_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SignatureBuildingComponents.INSTANCE.inJavaUtil("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        int $i$f$signatures = 0;
        SignatureBuildingComponents $this$signatures = SignatureBuildingComponents.INSTANCE;
        final int n = 0;
        BLACK_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends String>)JvmBuiltInsSettings.Companion.buildPrimitiveValueMethodsSet(), (Iterable<? extends String>)$this$signatures.inJavaUtil("List", "sort(Ljava/util/Comparator;)V")), (Iterable<? extends String>)$this$signatures.inJavaLang("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), (Iterable<? extends String>)$this$signatures.inJavaLang("Double", "isInfinite()Z", "isNaN()Z")), (Iterable<? extends String>)$this$signatures.inJavaLang("Float", "isInfinite()Z", "isNaN()Z")), (Iterable<? extends String>)$this$signatures.inJavaLang("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V"));
        $i$f$signatures = 0;
        $this$signatures = SignatureBuildingComponents.INSTANCE;
        final int n2 = 0;
        WHITE_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends String>)$this$signatures.inJavaLang("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), (Iterable<? extends String>)$this$signatures.inJavaUtil("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), (Iterable<? extends String>)$this$signatures.inJavaLang("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), (Iterable<? extends String>)$this$signatures.inJavaLang("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), (Iterable<? extends String>)$this$signatures.inJavaUtil("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), (Iterable<? extends String>)$this$signatures.inJavaUtil("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), (Iterable<? extends String>)$this$signatures.inJavaUtil("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        $i$f$signatures = 0;
        $this$signatures = SignatureBuildingComponents.INSTANCE;
        final int n3 = 0;
        MUTABLE_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends String>)$this$signatures.inJavaUtil("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), (Iterable<? extends String>)$this$signatures.inJavaUtil("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), (Iterable<? extends String>)$this$signatures.inJavaUtil("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        $i$f$signatures = 0;
        $this$signatures = SignatureBuildingComponents.INSTANCE;
        final int n4 = 0;
        final Set access$buildPrimitiveStringConstructorsSet = JvmBuiltInsSettings.Companion.buildPrimitiveStringConstructorsSet();
        final SignatureBuildingComponents signatureBuildingComponents = $this$signatures;
        final String name = "Float";
        final String[] constructors = $this$signatures.constructors("D");
        final Set<Object> plus = SetsKt___SetsKt.plus((Set<?>)access$buildPrimitiveStringConstructorsSet, (Iterable<?>)signatureBuildingComponents.inJavaLang(name, (String[])Arrays.copyOf(constructors, constructors.length)));
        final SignatureBuildingComponents signatureBuildingComponents2 = $this$signatures;
        final String name2 = "String";
        final String[] constructors2 = $this$signatures.constructors("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        BLACK_LIST_CONSTRUCTOR_SIGNATURES = SetsKt___SetsKt.plus((Set<?>)plus, (Iterable<?>)signatureBuildingComponents2.inJavaLang(name2, (String[])Arrays.copyOf(constructors2, constructors2.length)));
        $i$f$signatures = 0;
        $this$signatures = SignatureBuildingComponents.INSTANCE;
        final int n5 = 0;
        final SignatureBuildingComponents signatureBuildingComponents3 = $this$signatures;
        final String name3 = "Throwable";
        final String[] constructors3 = $this$signatures.constructors("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        WHITE_LIST_CONSTRUCTOR_SIGNATURES = signatureBuildingComponents3.inJavaLang(name3, (String[])Arrays.copyOf(constructors3, constructors3.length));
    }
    
    private final ModuleDescriptor getOwnerModuleDescriptor() {
        final Lazy ownerModuleDescriptor$delegate = this.ownerModuleDescriptor$delegate;
        final KProperty kProperty = JvmBuiltInsSettings.$$delegatedProperties[0];
        return (ModuleDescriptor)ownerModuleDescriptor$delegate.getValue();
    }
    
    private final boolean isAdditionalBuiltInsFeatureSupported() {
        final Lazy isAdditionalBuiltInsFeatureSupported$delegate = this.isAdditionalBuiltInsFeatureSupported$delegate;
        final KProperty kProperty = JvmBuiltInsSettings.$$delegatedProperties[1];
        return (boolean)isAdditionalBuiltInsFeatureSupported$delegate.getValue();
    }
    
    private final SimpleType getCloneableType() {
        return StorageKt.getValue((NotNullLazyValue<? extends SimpleType>)this.cloneableType$delegate, (Object)this, (KProperty<?>)JvmBuiltInsSettings.$$delegatedProperties[2]);
    }
    
    private final Annotations getNotConsideredDeprecation() {
        return StorageKt.getValue((NotNullLazyValue<? extends Annotations>)this.notConsideredDeprecation$delegate, (Object)this, (KProperty<?>)JvmBuiltInsSettings.$$delegatedProperties[3]);
    }
    
    private final KotlinType createMockJavaIoSerializableType(@NotNull final StorageManager $this$createMockJavaIoSerializableType) {
        final JvmBuiltInsSettings$createMockJavaIoSerializableType$mockJavaIoPackageFragment.JvmBuiltInsSettings$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1 mockJavaIoPackageFragment = new JvmBuiltInsSettings$createMockJavaIoSerializableType$mockJavaIoPackageFragment.JvmBuiltInsSettings$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1(this, this.moduleDescriptor, new FqName("java.io"));
        final List superTypes = CollectionsKt__CollectionsJVMKt.listOf(new LazyWrappedType($this$createMockJavaIoSerializableType, (Function0<? extends KotlinType>)new JvmBuiltInsSettings$createMockJavaIoSerializableType$superTypes.JvmBuiltInsSettings$createMockJavaIoSerializableType$superTypes$1(this)));
        final ClassDescriptorImpl mockSerializableClass = new ClassDescriptorImpl((DeclarationDescriptor)mockJavaIoPackageFragment, Name.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, superTypes, SourceElement.NO_SOURCE, false, $this$createMockJavaIoSerializableType);
        mockSerializableClass.initialize(MemberScope.Empty.INSTANCE, SetsKt__SetsKt.emptySet(), null);
        final SimpleType defaultType = mockSerializableClass.getDefaultType();
        Intrinsics.checkExpressionValueIsNotNull(defaultType, "mockSerializableClass.defaultType");
        return defaultType;
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        final FqNameUnsafe fqName = DescriptorUtilsKt.getFqNameUnsafe(classDescriptor);
        Collection collection;
        if (JvmBuiltInsSettings.Companion.isArrayOrPrimitiveArray(fqName)) {
            final KotlinType[] elements = new KotlinType[2];
            final int n = 0;
            final SimpleType cloneableType = this.getCloneableType();
            Intrinsics.checkExpressionValueIsNotNull(cloneableType, "cloneableType");
            elements[n] = cloneableType;
            elements[1] = this.mockSerializableType;
            collection = CollectionsKt__CollectionsKt.listOf(elements);
        }
        else {
            collection = (JvmBuiltInsSettings.Companion.isSerializableInJava(fqName) ? CollectionsKt__CollectionsJVMKt.listOf(this.mockSerializableType) : ((Collection)CollectionsKt__CollectionsKt.emptyList()));
        }
        return collection;
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getFunctions(@NotNull final Name name, @NotNull final ClassDescriptor classDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "name"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* classDescriptor */
        //     8: ldc_w           "classDescriptor"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_1         /* name */
        //    15: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion;
        //    18: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion.getCLONE_NAME:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    24: ifeq            220
        //    27: aload_2         /* classDescriptor */
        //    28: instanceof      Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //    31: ifeq            220
        //    34: aload_2         /* classDescriptor */
        //    35: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isArrayOrPrimitiveArray:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //    38: ifeq            220
        //    41: aload_2         /* classDescriptor */
        //    42: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //    45: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //    48: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFunctionList:()Ljava/util/List;
        //    51: dup            
        //    52: ldc_w           "classDescriptor.classProto.functionList"
        //    55: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    58: checkcast       Ljava/lang/Iterable;
        //    61: astore_3        /* $this$any$iv */
        //    62: iconst_0       
        //    63: istore          $i$f$any
        //    65: aload_3         /* $this$any$iv */
        //    66: instanceof      Ljava/util/Collection;
        //    69: ifeq            88
        //    72: aload_3         /* $this$any$iv */
        //    73: checkcast       Ljava/util/Collection;
        //    76: invokeinterface java/util/Collection.isEmpty:()Z
        //    81: ifeq            88
        //    84: iconst_0       
        //    85: goto            167
        //    88: aload_3         /* $this$any$iv */
        //    89: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    94: astore          5
        //    96: aload           5
        //    98: invokeinterface java/util/Iterator.hasNext:()Z
        //   103: ifeq            166
        //   106: aload           5
        //   108: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   113: astore          element$iv
        //   115: aload           element$iv
        //   117: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //   120: astore          functionProto
        //   122: iconst_0       
        //   123: istore          $i$a$-any-JvmBuiltInsSettings$getFunctions$1
        //   125: aload_2         /* classDescriptor */
        //   126: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   129: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   132: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   135: aload           functionProto
        //   137: dup            
        //   138: ldc_w           "functionProto"
        //   141: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   144: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //   147: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   150: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion;
        //   153: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion.getCLONE_NAME:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   156: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   159: ifeq            96
        //   162: iconst_1       
        //   163: goto            167
        //   166: iconst_0       
        //   167: ifeq            177
        //   170: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   173: checkcast       Ljava/util/Collection;
        //   176: areturn        
        //   177: aload_0         /* this */
        //   178: aload_2         /* classDescriptor */
        //   179: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   182: aload_0         /* this */
        //   183: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getCloneableType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   186: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   189: aload_1         /* name */
        //   190: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_BUILTINS:Lkotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //   193: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //   196: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   201: checkcast       Ljava/lang/Iterable;
        //   204: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   207: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   210: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.createCloneForArray:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   213: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   216: checkcast       Ljava/util/Collection;
        //   219: areturn        
        //   220: aload_0         /* this */
        //   221: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.isAdditionalBuiltInsFeatureSupported:()Z
        //   224: ifne            234
        //   227: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   230: checkcast       Ljava/util/Collection;
        //   233: areturn        
        //   234: aload_0         /* this */
        //   235: aload_2         /* classDescriptor */
        //   236: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getFunctions$2;
        //   239: dup            
        //   240: aload_1         /* name */
        //   241: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getFunctions$2.<init>:(Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //   244: checkcast       Lkotlin/jvm/functions/Function1;
        //   247: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getAdditionalFunctions:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   250: checkcast       Ljava/lang/Iterable;
        //   253: astore_3        /* $this$mapNotNull$iv */
        //   254: iconst_0       
        //   255: istore          $i$f$mapNotNull
        //   257: aload_3         /* $this$mapNotNull$iv */
        //   258: astore          5
        //   260: new             Ljava/util/ArrayList;
        //   263: dup            
        //   264: invokespecial   java/util/ArrayList.<init>:()V
        //   267: checkcast       Ljava/util/Collection;
        //   270: astore          destination$iv$iv
        //   272: iconst_0       
        //   273: istore          $i$f$mapNotNullTo
        //   275: aload           $this$mapNotNullTo$iv$iv
        //   277: astore          $this$forEach$iv$iv$iv
        //   279: iconst_0       
        //   280: istore          $i$f$forEach
        //   282: aload           $this$forEach$iv$iv$iv
        //   284: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   289: astore          10
        //   291: aload           10
        //   293: invokeinterface java/util/Iterator.hasNext:()Z
        //   298: ifeq            605
        //   301: aload           10
        //   303: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   308: astore          element$iv$iv$iv
        //   310: aload           element$iv$iv$iv
        //   312: astore          element$iv$iv
        //   314: iconst_0       
        //   315: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   317: aload           element$iv$iv
        //   319: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   322: astore          additionalMember
        //   324: iconst_0       
        //   325: istore          $i$a$-mapNotNull-JvmBuiltInsSettings$getFunctions$3
        //   327: aload           additionalMember
        //   329: aload           additionalMember
        //   331: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   336: dup            
        //   337: ifnonnull       351
        //   340: new             Lkotlin/TypeCastException;
        //   343: dup            
        //   344: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   347: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   350: athrow         
        //   351: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   354: aload_2         /* classDescriptor */
        //   355: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/MappingUtilKt.createMappedTypeParametersSubstitution:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //   358: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.buildSubstitutor:()Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   361: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   366: dup            
        //   367: ifnonnull       381
        //   370: new             Lkotlin/TypeCastException;
        //   373: dup            
        //   374: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor"
        //   377: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   380: athrow         
        //   381: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   384: astore          substitutedWithKotlinTypeParameters
        //   386: aload           substitutedWithKotlinTypeParameters
        //   388: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.newCopyBuilder:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   393: astore          17
        //   395: iconst_0       
        //   396: istore          18
        //   398: iconst_0       
        //   399: istore          19
        //   401: aload           17
        //   403: astore          $this$apply
        //   405: iconst_0       
        //   406: istore          $i$a$-apply-JvmBuiltInsSettings$getFunctions$3$1
        //   408: aload           $this$apply
        //   410: aload_2         /* classDescriptor */
        //   411: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   414: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setOwner:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   419: pop            
        //   420: aload           $this$apply
        //   422: aload_2         /* classDescriptor */
        //   423: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getThisAsReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   428: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setDispatchReceiverParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   433: pop            
        //   434: aload           $this$apply
        //   436: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setPreserveSourceElement:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   441: pop            
        //   442: aload_0         /* this */
        //   443: aload           additionalMember
        //   445: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   448: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getJdkMethodStatus:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$JDKMemberStatus;
        //   451: astore          memberStatus
        //   453: aload           memberStatus
        //   455: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$WhenMappings.$EnumSwitchMapping$0:[I
        //   458: swap           
        //   459: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$JDKMemberStatus.ordinal:()I
        //   462: iaload         
        //   463: tableswitch {
        //                2: 492
        //                3: 521
        //                4: 543
        //                5: 547
        //          default: 548
        //        }
        //   492: aload_2         /* classDescriptor */
        //   493: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/ModalityKt.isFinalClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   496: ifeq            503
        //   499: aconst_null    
        //   500: goto            568
        //   503: aload           $this$apply
        //   505: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setHiddenForResolutionEverywhereBesideSupercalls:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   510: dup            
        //   511: ldc_w           "setHiddenForResolutionEverywhereBesideSupercalls()"
        //   514: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   517: pop            
        //   518: goto            548
        //   521: aload           $this$apply
        //   523: aload_0         /* this */
        //   524: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getNotConsideredDeprecation:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   527: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setAdditionalAnnotations:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   532: dup            
        //   533: ldc_w           "setAdditionalAnnotations(notConsideredDeprecation)"
        //   536: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   539: pop            
        //   540: goto            548
        //   543: aconst_null    
        //   544: goto            568
        //   547: nop            
        //   548: nop            
        //   549: nop            
        //   550: aload           17
        //   552: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.build:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   557: dup            
        //   558: ifnonnull       564
        //   561: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   564: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   567: nop            
        //   568: dup            
        //   569: ifnull          600
        //   572: astore          23
        //   574: iconst_0       
        //   575: istore          24
        //   577: iconst_0       
        //   578: istore          25
        //   580: aload           23
        //   582: astore          it$iv$iv
        //   584: iconst_0       
        //   585: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   587: aload           destination$iv$iv
        //   589: aload           it$iv$iv
        //   591: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   596: pop            
        //   597: goto            601
        //   600: pop            
        //   601: nop            
        //   602: goto            291
        //   605: nop            
        //   606: aload           destination$iv$iv
        //   608: checkcast       Ljava/util/List;
        //   611: checkcast       Ljava/util/Collection;
        //   614: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 15 FC 00 58 07 00 93 FF 00 07 00 06 07 00 02 07 01 D7 07 02 6A 00 00 07 02 6C 00 00 F8 00 45 40 01 09 2A 0D FF 00 38 00 0B 07 00 02 00 07 02 6A 00 00 00 07 01 E9 00 00 00 07 02 6C 00 00 FF 00 3B 00 0F 07 00 02 00 07 02 6A 00 00 00 07 01 E9 00 00 00 07 02 6C 00 00 00 07 02 9F 00 02 07 02 9F 07 01 D3 5D 07 02 CF FF 00 6E 00 15 07 00 02 00 07 02 6A 00 00 00 07 01 E9 00 00 00 07 02 6C 00 00 00 00 00 00 07 02 D5 00 00 07 02 D5 00 00 0A 11 FF 00 15 00 0B 07 00 02 00 07 02 6A 00 00 00 07 01 E9 00 00 00 07 02 6C 00 00 FF 00 03 00 12 07 00 02 00 07 02 6A 00 00 00 07 01 E9 00 00 00 07 02 6C 00 00 00 00 00 00 07 02 D5 00 00 00 FF 00 0F 00 0B 07 00 02 00 07 02 6A 00 00 00 07 01 E9 00 00 00 07 02 6C 00 01 07 02 CF 43 07 02 9F 5F 07 02 9F 00 FF 00 03 00 07 00 00 00 00 00 00 07 01 E9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionsNames(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        if (!this.isAdditionalBuiltInsFeatureSupported()) {
            return SetsKt__SetsKt.emptySet();
        }
        final LazyJavaClassDescriptor javaAnalogue = this.getJavaAnalogue(classDescriptor);
        if (javaAnalogue != null) {
            final LazyJavaClassMemberScope unsubstitutedMemberScope = javaAnalogue.getUnsubstitutedMemberScope();
            final Object o;
            if (unsubstitutedMemberScope != null && (o = unsubstitutedMemberScope.getFunctionNames()) != null) {
                return (Set<Name>)o;
            }
        }
        Object o = SetsKt__SetsKt.emptySet();
        return (Set<Name>)o;
    }
    
    private final Collection<SimpleFunctionDescriptor> getAdditionalFunctions(final ClassDescriptor classDescriptor, final Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> functionsByScope) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* classDescriptor */
        //     2: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getJavaAnalogue:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //     5: dup            
        //     6: ifnull          12
        //     9: goto            20
        //    12: pop            
        //    13: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    16: checkcast       Ljava/util/Collection;
        //    19: areturn        
        //    20: astore_3        /* javaAnalogueDescriptor */
        //    21: aload_0         /* this */
        //    22: getfield        kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.j2kClassMap:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //    25: aload_3         /* javaAnalogueDescriptor */
        //    26: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    29: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    32: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion;
        //    35: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion.getInstance:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    38: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mapPlatformClass:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Ljava/util/Collection;
        //    41: astore          kotlinClassDescriptors
        //    43: aload           kotlinClassDescriptors
        //    45: checkcast       Ljava/lang/Iterable;
        //    48: invokestatic    kotlin/collections/CollectionsKt.lastOrNull:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //    51: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    54: dup            
        //    55: ifnull          61
        //    58: goto            69
        //    61: pop            
        //    62: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    65: checkcast       Ljava/util/Collection;
        //    68: areturn        
        //    69: astore          kotlinMutableClassIfContainer
        //    71: getstatic       kotlin/reflect/jvm/internal/impl/utils/SmartSet.Companion:Lkotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion;
        //    74: aload           kotlinClassDescriptors
        //    76: checkcast       Ljava/lang/Iterable;
        //    79: astore          7
        //    81: astore          25
        //    83: iconst_0       
        //    84: istore          $i$f$map
        //    86: aload           $this$map$iv
        //    88: astore          9
        //    90: new             Ljava/util/ArrayList;
        //    93: dup            
        //    94: aload           $this$map$iv
        //    96: bipush          10
        //    98: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   101: invokespecial   java/util/ArrayList.<init>:(I)V
        //   104: checkcast       Ljava/util/Collection;
        //   107: astore          destination$iv$iv
        //   109: iconst_0       
        //   110: istore          $i$f$mapTo
        //   112: aload           $this$mapTo$iv$iv
        //   114: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   119: astore          12
        //   121: aload           12
        //   123: invokeinterface java/util/Iterator.hasNext:()Z
        //   128: ifeq            177
        //   131: aload           12
        //   133: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   138: astore          item$iv$iv
        //   140: aload           destination$iv$iv
        //   142: aload           item$iv$iv
        //   144: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   147: astore          14
        //   149: astore          26
        //   151: iconst_0       
        //   152: istore          $i$a$-map-JvmBuiltInsSettings$getAdditionalFunctions$kotlinVersions$1
        //   154: aload           it
        //   156: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   159: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   162: astore          27
        //   164: aload           26
        //   166: aload           27
        //   168: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   173: pop            
        //   174: goto            121
        //   177: aload           destination$iv$iv
        //   179: checkcast       Ljava/util/List;
        //   182: astore          26
        //   184: aload           25
        //   186: aload           26
        //   188: checkcast       Ljava/util/Collection;
        //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion.create:(Ljava/util/Collection;)Lkotlin/reflect/jvm/internal/impl/utils/SmartSet;
        //   194: astore          kotlinVersions
        //   196: aload_0         /* this */
        //   197: getfield        kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.j2kClassMap:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   200: aload_1         /* classDescriptor */
        //   201: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.isMutable:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   204: istore          isMutable
        //   206: aload_0         /* this */
        //   207: getfield        kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.javaAnalogueClassesWithCustomSupertypeCache:Lkotlin/reflect/jvm/internal/impl/storage/CacheWithNotNullValues;
        //   210: aload_3         /* javaAnalogueDescriptor */
        //   211: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   214: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   217: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getAdditionalFunctions$fakeJavaClassDescriptor$1;
        //   220: dup            
        //   221: aload_3         /* javaAnalogueDescriptor */
        //   222: aload           kotlinMutableClassIfContainer
        //   224: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getAdditionalFunctions$fakeJavaClassDescriptor$1.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)V
        //   227: checkcast       Lkotlin/jvm/functions/Function0;
        //   230: invokeinterface kotlin/reflect/jvm/internal/impl/storage/CacheWithNotNullValues.computeIfAbsent:(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
        //   235: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   238: astore          fakeJavaClassDescriptor
        //   240: aload           fakeJavaClassDescriptor
        //   242: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   247: dup            
        //   248: ldc_w           "fakeJavaClassDescriptor.unsubstitutedMemberScope"
        //   251: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   254: astore          scope
        //   256: aload_2         /* functionsByScope */
        //   257: aload           scope
        //   259: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   264: checkcast       Ljava/lang/Iterable;
        //   267: astore          $this$filter$iv
        //   269: iconst_0       
        //   270: istore          $i$f$filter
        //   272: aload           $this$filter$iv
        //   274: astore          12
        //   276: new             Ljava/util/ArrayList;
        //   279: dup            
        //   280: invokespecial   java/util/ArrayList.<init>:()V
        //   283: checkcast       Ljava/util/Collection;
        //   286: astore          destination$iv$iv
        //   288: iconst_0       
        //   289: istore          $i$f$filterTo
        //   291: aload           $this$filterTo$iv$iv
        //   293: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   298: astore          15
        //   300: aload           15
        //   302: invokeinterface java/util/Iterator.hasNext:()Z
        //   307: ifeq            539
        //   310: aload           15
        //   312: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   317: astore          element$iv$iv
        //   319: aload           element$iv$iv
        //   321: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   324: astore          analogueMember
        //   326: iconst_0       
        //   327: istore          $i$a$-filter-JvmBuiltInsSettings$getAdditionalFunctions$1
        //   329: aload           analogueMember
        //   331: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   336: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.DECLARATION:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   339: if_acmpeq       346
        //   342: iconst_0       
        //   343: goto            523
        //   346: aload           analogueMember
        //   348: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   353: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/Visibility.isPublicAPI:()Z
        //   356: ifne            363
        //   359: iconst_0       
        //   360: goto            523
        //   363: aload           analogueMember
        //   365: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   368: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isDeprecated:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   371: ifeq            378
        //   374: iconst_0       
        //   375: goto            523
        //   378: aload           analogueMember
        //   380: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //   385: dup            
        //   386: ldc_w           "analogueMember.overriddenDescriptors"
        //   389: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   392: checkcast       Ljava/lang/Iterable;
        //   395: astore          $this$any$iv
        //   397: iconst_0       
        //   398: istore          $i$f$any
        //   400: aload           $this$any$iv
        //   402: instanceof      Ljava/util/Collection;
        //   405: ifeq            425
        //   408: aload           $this$any$iv
        //   410: checkcast       Ljava/util/Collection;
        //   413: invokeinterface java/util/Collection.isEmpty:()Z
        //   418: ifeq            425
        //   421: iconst_0       
        //   422: goto            500
        //   425: aload           $this$any$iv
        //   427: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   432: astore          21
        //   434: aload           21
        //   436: invokeinterface java/util/Iterator.hasNext:()Z
        //   441: ifeq            499
        //   444: aload           21
        //   446: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   451: astore          element$iv
        //   453: aload           element$iv
        //   455: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   458: astore          it
        //   460: iconst_0       
        //   461: istore          $i$a$-any-JvmBuiltInsSettings$getAdditionalFunctions$1$1
        //   463: aload           kotlinVersions
        //   465: aload           it
        //   467: dup            
        //   468: ldc_w           "it"
        //   471: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   474: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   479: dup            
        //   480: ldc_w           "it.containingDeclaration"
        //   483: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   486: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   489: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/SmartSet.contains:(Ljava/lang/Object;)Z
        //   492: ifeq            434
        //   495: iconst_1       
        //   496: goto            500
        //   499: iconst_0       
        //   500: ifeq            507
        //   503: iconst_0       
        //   504: goto            523
        //   507: aload_0         /* this */
        //   508: aload           analogueMember
        //   510: iload           isMutable
        //   512: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.isMutabilityViolation:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Z)Z
        //   515: ifne            522
        //   518: iconst_1       
        //   519: goto            523
        //   522: iconst_0       
        //   523: ifeq            300
        //   526: aload           destination$iv$iv
        //   528: aload           element$iv$iv
        //   530: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   535: pop            
        //   536: goto            300
        //   539: aload           destination$iv$iv
        //   541: checkcast       Ljava/util/List;
        //   544: checkcast       Ljava/util/Collection;
        //   547: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;+Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;>;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 12 FF 00 0C 00 00 00 01 07 03 36 FF 00 07 00 03 07 00 02 07 02 6A 07 02 AA 00 01 07 03 36 FF 00 28 00 00 00 01 07 02 6A FF 00 07 00 05 07 00 02 07 02 6A 07 02 AA 07 03 36 07 01 E9 00 01 07 02 6A FF 00 33 00 1A 07 00 02 07 02 6A 07 02 AA 07 03 36 00 07 02 6A 00 00 00 00 07 01 E9 00 07 02 6C 00 00 00 00 00 00 00 00 00 00 00 00 07 03 69 00 00 FF 00 37 00 1A 07 00 02 07 02 6A 07 02 AA 07 03 36 00 07 02 6A 00 00 00 00 07 01 E9 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 03 69 00 00 FF 00 7A 00 10 07 00 02 00 00 00 00 00 07 03 5D 01 00 00 00 00 00 07 01 E9 00 07 02 6C 00 00 FD 00 2D 07 00 04 07 02 9F 10 0E FD 00 2E 00 07 00 93 FF 00 08 00 16 07 00 02 00 00 00 00 00 07 03 5D 01 00 00 00 00 00 07 01 E9 00 07 02 6C 07 00 04 07 02 9F 00 00 00 07 02 6C 00 00 FF 00 40 00 12 07 00 02 00 00 00 00 00 07 03 5D 01 00 00 00 00 00 07 01 E9 00 07 02 6C 07 00 04 07 02 9F 00 00 40 01 06 FA 00 0E 40 01 FF 00 0F 00 0E 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 E9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final SimpleFunctionDescriptor createCloneForArray(final DeserializedClassDescriptor arrayClassDescriptor, final SimpleFunctionDescriptor cloneFromCloneable) {
        final FunctionDescriptor.CopyBuilder $this$apply;
        final FunctionDescriptor.CopyBuilder copyBuilder = $this$apply = (FunctionDescriptor.CopyBuilder)cloneFromCloneable.newCopyBuilder();
        final int n = 0;
        $this$apply.setOwner(arrayClassDescriptor);
        $this$apply.setVisibility(Visibilities.PUBLIC);
        $this$apply.setReturnType(arrayClassDescriptor.getDefaultType());
        $this$apply.setDispatchReceiverParameter(arrayClassDescriptor.getThisAsReceiverParameter());
        final SimpleFunctionDescriptor build = (SimpleFunctionDescriptor)copyBuilder.build();
        if (build == null) {
            Intrinsics.throwNpe();
        }
        return build;
    }
    
    private final boolean isMutabilityViolation(@NotNull final SimpleFunctionDescriptor $this$isMutabilityViolation, final boolean isMutable) {
        final DeclarationDescriptor containingDeclaration = $this$isMutabilityViolation.getContainingDeclaration();
        if (containingDeclaration == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        final ClassDescriptor owner = (ClassDescriptor)containingDeclaration;
        final String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default($this$isMutabilityViolation, false, false, 3, null);
        if (JvmBuiltInsSettings.MUTABLE_METHOD_SIGNATURES.contains(SignatureBuildingComponents.INSTANCE.signature(owner, jvmDescriptor)) ^ isMutable) {
            return true;
        }
        final Boolean ifAny = DFS.ifAny((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf($this$isMutabilityViolation), (DFS.Neighbors<Object>)JvmBuiltInsSettings$isMutabilityViolation.JvmBuiltInsSettings$isMutabilityViolation$1.INSTANCE, (Function1<Object, Boolean>)new JvmBuiltInsSettings$isMutabilityViolation.JvmBuiltInsSettings$isMutabilityViolation$2(this));
        Intrinsics.checkExpressionValueIsNotNull(ifAny, "DFS.ifAny<CallableMember\u2026lassDescriptor)\n        }");
        return ifAny;
    }
    
    private final JDKMemberStatus getJdkMethodStatus(@NotNull final FunctionDescriptor $this$getJdkMethodStatus) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //     6: dup            
        //     7: ifnonnull       21
        //    10: new             Lkotlin/TypeCastException;
        //    13: dup            
        //    14: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //    17: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    20: athrow         
        //    21: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    24: astore_2        /* owner */
        //    25: aload_1         /* $this$getJdkMethodStatus */
        //    26: iconst_0       
        //    27: iconst_0       
        //    28: iconst_3       
        //    29: aconst_null    
        //    30: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //    33: astore_3        /* jvmDescriptor */
        //    34: new             Lkotlin/jvm/internal/Ref$ObjectRef;
        //    37: dup            
        //    38: invokespecial   kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
        //    41: astore          4
        //    43: aload           4
        //    45: aconst_null    
        //    46: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$JDKMemberStatus;
        //    49: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //    52: aload_2         /* owner */
        //    53: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    56: checkcast       Ljava/util/Collection;
        //    59: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getJdkMethodStatus$1;
        //    62: dup            
        //    63: aload_0         /* this */
        //    64: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getJdkMethodStatus$1.<init>:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings;)V
        //    67: checkcast       Lkotlin/reflect/jvm/internal/impl/utils/DFS$Neighbors;
        //    70: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getJdkMethodStatus$2;
        //    73: dup            
        //    74: aload_3         /* jvmDescriptor */
        //    75: aload           result
        //    77: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getJdkMethodStatus$2.<init>:(Ljava/lang/String;Lkotlin/jvm/internal/Ref$ObjectRef;)V
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/utils/DFS$NodeHandler;
        //    83: invokestatic    kotlin/reflect/jvm/internal/impl/utils/DFS.dfs:(Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/utils/DFS$Neighbors;Lkotlin/reflect/jvm/internal/impl/utils/DFS$NodeHandler;)Ljava/lang/Object;
        //    86: dup            
        //    87: ldc_w           "DFS.dfs<ClassDescriptor,\u2026CONSIDERED\n            })"
        //    90: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    93: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$JDKMemberStatus;
        //    96: areturn        
        //    StackMapTable: 00 01 55 07 01 D3
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final LazyJavaClassDescriptor getJavaAnalogue(@NotNull final ClassDescriptor $this$getJavaAnalogue) {
        if (KotlinBuiltIns.isAny($this$getJavaAnalogue)) {
            return null;
        }
        if (!KotlinBuiltIns.isUnderKotlinPackage($this$getJavaAnalogue)) {
            return null;
        }
        final FqNameUnsafe fqName = DescriptorUtilsKt.getFqNameUnsafe($this$getJavaAnalogue);
        if (!fqName.isSafe()) {
            return null;
        }
        final ClassId mapKotlinToJava = this.j2kClassMap.mapKotlinToJava(fqName);
        if (mapKotlinToJava != null) {
            final FqName singleFqName = mapKotlinToJava.asSingleFqName();
            if (singleFqName != null) {
                Intrinsics.checkExpressionValueIsNotNull(singleFqName, "j2kClassMap.mapKotlinToJ\u2026leFqName() ?: return null");
                final FqName javaAnalogueFqName = singleFqName;
                ClassDescriptor resolveClassByFqName;
                if (!((resolveClassByFqName = DescriptorUtilKt.resolveClassByFqName(this.getOwnerModuleDescriptor(), javaAnalogueFqName, NoLookupLocation.FROM_BUILTINS)) instanceof LazyJavaClassDescriptor)) {
                    resolveClassByFqName = null;
                }
                return (LazyJavaClassDescriptor)resolveClassByFqName;
            }
        }
        return null;
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors(@NotNull final ClassDescriptor classDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "classDescriptor"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* classDescriptor */
        //     8: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    13: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    16: if_acmpne       26
        //    19: aload_0         /* this */
        //    20: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.isAdditionalBuiltInsFeatureSupported:()Z
        //    23: ifne            33
        //    26: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    29: checkcast       Ljava/util/Collection;
        //    32: areturn        
        //    33: aload_0         /* this */
        //    34: aload_1         /* classDescriptor */
        //    35: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getJavaAnalogue:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    38: dup            
        //    39: ifnull          45
        //    42: goto            53
        //    45: pop            
        //    46: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    49: checkcast       Ljava/util/Collection;
        //    52: areturn        
        //    53: astore_2        /* javaAnalogueDescriptor */
        //    54: aload_0         /* this */
        //    55: getfield        kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.j2kClassMap:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //    58: aload_2         /* javaAnalogueDescriptor */
        //    59: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    62: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    65: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion;
        //    68: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion.getInstance:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    71: aconst_null    
        //    72: iconst_4       
        //    73: aconst_null    
        //    74: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mapJavaToKotlin$default:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Ljava/lang/Integer;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    77: dup            
        //    78: ifnull          84
        //    81: goto            92
        //    84: pop            
        //    85: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    88: checkcast       Ljava/util/Collection;
        //    91: areturn        
        //    92: astore_3        /* defaultKotlinVersion */
        //    93: aload_3         /* defaultKotlinVersion */
        //    94: aload_2         /* javaAnalogueDescriptor */
        //    95: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    98: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/MappingUtilKt.createMappedTypeParametersSubstitution:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //   101: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.buildSubstitutor:()Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   104: astore          substitutor
        //   106: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getConstructors$1;
        //   109: dup            
        //   110: aload           substitutor
        //   112: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getConstructors$1.<init>:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)V
        //   115: astore          $fun$isEffectivelyTheSameAs$1
        //   117: aload_2         /* javaAnalogueDescriptor */
        //   118: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getConstructors:()Ljava/util/List;
        //   121: checkcast       Ljava/lang/Iterable;
        //   124: astore          $this$filter$iv
        //   126: iconst_0       
        //   127: istore          $i$f$filter
        //   129: aload           $this$filter$iv
        //   131: astore          8
        //   133: new             Ljava/util/ArrayList;
        //   136: dup            
        //   137: invokespecial   java/util/ArrayList.<init>:()V
        //   140: checkcast       Ljava/util/Collection;
        //   143: astore          destination$iv$iv
        //   145: iconst_0       
        //   146: istore          $i$f$filterTo
        //   148: aload           $this$filterTo$iv$iv
        //   150: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   155: astore          11
        //   157: aload           11
        //   159: invokeinterface java/util/Iterator.hasNext:()Z
        //   164: ifeq            401
        //   167: aload           11
        //   169: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   174: astore          element$iv$iv
        //   176: aload           element$iv$iv
        //   178: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   181: astore          javaConstructor
        //   183: iconst_0       
        //   184: istore          $i$a$-filter-JvmBuiltInsSettings$getConstructors$2
        //   186: aload           javaConstructor
        //   188: dup            
        //   189: ldc_w           "javaConstructor"
        //   192: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   195: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   200: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/Visibility.isPublicAPI:()Z
        //   203: ifeq            384
        //   206: aload_3         /* defaultKotlinVersion */
        //   207: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getConstructors:()Ljava/util/Collection;
        //   212: dup            
        //   213: ldc_w           "defaultKotlinVersion.constructors"
        //   216: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   219: checkcast       Ljava/lang/Iterable;
        //   222: astore          $this$none$iv
        //   224: iconst_0       
        //   225: istore          $i$f$none
        //   227: aload           $this$none$iv
        //   229: instanceof      Ljava/util/Collection;
        //   232: ifeq            252
        //   235: aload           $this$none$iv
        //   237: checkcast       Ljava/util/Collection;
        //   240: invokeinterface java/util/Collection.isEmpty:()Z
        //   245: ifeq            252
        //   248: iconst_1       
        //   249: goto            320
        //   252: aload           $this$none$iv
        //   254: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   259: astore          17
        //   261: aload           17
        //   263: invokeinterface java/util/Iterator.hasNext:()Z
        //   268: ifeq            319
        //   271: aload           17
        //   273: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   278: astore          element$iv
        //   280: aload           element$iv
        //   282: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   285: astore          it
        //   287: iconst_0       
        //   288: istore          $i$a$-none-JvmBuiltInsSettings$getConstructors$2$1
        //   290: aload           $fun$isEffectivelyTheSameAs$1
        //   292: aload           it
        //   294: dup            
        //   295: ldc_w           "it"
        //   298: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   301: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   304: aload           javaConstructor
        //   306: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   309: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings$getConstructors$1.invoke:(Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;)Z
        //   312: ifeq            261
        //   315: iconst_0       
        //   316: goto            320
        //   319: iconst_1       
        //   320: ifeq            384
        //   323: aload_0         /* this */
        //   324: aload           javaConstructor
        //   326: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   329: aload_1         /* classDescriptor */
        //   330: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.isTrivialCopyConstructorFor:(Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   333: ifne            384
        //   336: aload           javaConstructor
        //   338: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   341: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isDeprecated:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   344: ifne            384
        //   347: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.BLACK_LIST_CONSTRUCTOR_SIGNATURES:Ljava/util/Set;
        //   350: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   353: aload_2         /* javaAnalogueDescriptor */
        //   354: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   357: aload           javaConstructor
        //   359: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   362: iconst_0       
        //   363: iconst_0       
        //   364: iconst_3       
        //   365: aconst_null    
        //   366: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   369: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.signature:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   372: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   377: ifne            384
        //   380: iconst_1       
        //   381: goto            385
        //   384: iconst_0       
        //   385: ifeq            157
        //   388: aload           destination$iv$iv
        //   390: aload           element$iv$iv
        //   392: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   397: pop            
        //   398: goto            157
        //   401: aload           destination$iv$iv
        //   403: checkcast       Ljava/util/List;
        //   406: checkcast       Ljava/lang/Iterable;
        //   409: astore          $this$map$iv
        //   411: iconst_0       
        //   412: istore          $i$f$map
        //   414: aload           $this$map$iv
        //   416: astore          8
        //   418: new             Ljava/util/ArrayList;
        //   421: dup            
        //   422: aload           $this$map$iv
        //   424: bipush          10
        //   426: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   429: invokespecial   java/util/ArrayList.<init>:(I)V
        //   432: checkcast       Ljava/util/Collection;
        //   435: astore          destination$iv$iv
        //   437: iconst_0       
        //   438: istore          $i$f$mapTo
        //   440: aload           $this$mapTo$iv$iv
        //   442: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   447: astore          11
        //   449: aload           11
        //   451: invokeinterface java/util/Iterator.hasNext:()Z
        //   456: ifeq            647
        //   459: aload           11
        //   461: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   466: astore          item$iv$iv
        //   468: aload           destination$iv$iv
        //   470: aload           item$iv$iv
        //   472: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   475: astore          13
        //   477: astore          21
        //   479: iconst_0       
        //   480: istore          $i$a$-map-JvmBuiltInsSettings$getConstructors$3
        //   482: aload           javaConstructor
        //   484: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.newCopyBuilder:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   489: astore          15
        //   491: iconst_0       
        //   492: istore          16
        //   494: iconst_0       
        //   495: istore          17
        //   497: aload           15
        //   499: astore          $this$apply
        //   501: iconst_0       
        //   502: istore          $i$a$-apply-JvmBuiltInsSettings$getConstructors$3$1
        //   504: aload           $this$apply
        //   506: aload_1         /* classDescriptor */
        //   507: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   510: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setOwner:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   515: pop            
        //   516: aload           $this$apply
        //   518: aload_1         /* classDescriptor */
        //   519: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   524: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   527: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setReturnType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   532: pop            
        //   533: aload           $this$apply
        //   535: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setPreserveSourceElement:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   540: pop            
        //   541: aload           $this$apply
        //   543: aload           substitutor
        //   545: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.getSubstitution:()Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   548: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setSubstitution:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   553: pop            
        //   554: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.WHITE_LIST_CONSTRUCTOR_SIGNATURES:Ljava/util/Set;
        //   557: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   560: aload_2         /* javaAnalogueDescriptor */
        //   561: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   564: aload           javaConstructor
        //   566: dup            
        //   567: ldc_w           "javaConstructor"
        //   570: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   573: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   576: iconst_0       
        //   577: iconst_0       
        //   578: iconst_3       
        //   579: aconst_null    
        //   580: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   583: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.signature:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   586: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   591: ifne            606
        //   594: aload           $this$apply
        //   596: aload_0         /* this */
        //   597: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSettings.getNotConsideredDeprecation:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   600: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setAdditionalAnnotations:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   605: pop            
        //   606: nop            
        //   607: aload           15
        //   609: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.build:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   614: dup            
        //   615: ifnonnull       629
        //   618: new             Lkotlin/TypeCastException;
        //   621: dup            
        //   622: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor"
        //   625: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   628: athrow         
        //   629: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   632: astore          22
        //   634: aload           21
        //   636: aload           22
        //   638: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   643: pop            
        //   644: goto            449
        //   647: aload           destination$iv$iv
        //   649: checkcast       Ljava/util/List;
        //   652: checkcast       Ljava/util/Collection;
        //   655: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;>;
        //    StackMapTable: 00 12 F9 00 1A FD 00 06 07 00 02 07 02 6A FF 00 0B 00 00 00 01 07 03 36 FF 00 07 00 02 07 00 02 07 02 6A 00 01 07 03 36 FF 00 1E 00 00 00 01 07 02 6A FF 00 07 00 03 07 00 02 07 02 6A 07 03 36 00 01 07 02 6A FF 00 40 00 0C 07 00 02 07 02 6A 07 03 36 07 02 6A 07 04 3E 07 00 1E 00 00 00 07 01 E9 00 07 02 6C 00 00 FF 00 5E 00 10 07 00 02 07 02 6A 07 03 36 07 02 6A 07 04 3E 07 00 1E 00 00 00 07 01 E9 00 07 02 6C 07 00 04 07 04 40 00 07 00 93 00 00 FF 00 08 00 12 07 00 02 07 02 6A 07 03 36 07 02 6A 07 04 3E 07 00 1E 00 00 00 07 01 E9 00 07 02 6C 07 00 04 07 04 40 00 00 00 07 02 6C 00 00 FF 00 39 00 0E 07 00 02 07 02 6A 07 03 36 07 02 6A 07 04 3E 07 00 1E 00 00 00 07 01 E9 00 07 02 6C 07 00 04 07 04 40 00 00 40 01 FA 00 3F 40 01 FF 00 0F 00 0A 07 00 02 07 02 6A 07 03 36 00 07 04 3E 00 00 00 00 07 01 E9 00 00 FD 00 2F 00 07 02 6C FF 00 9C 00 16 07 00 02 07 02 6A 07 03 36 00 07 04 3E 00 00 00 00 07 01 E9 00 07 02 6C 00 00 00 07 02 D5 00 00 00 00 00 07 01 E9 00 00 FF 00 16 00 16 07 00 02 07 02 6A 07 03 36 00 07 04 3E 00 00 00 00 07 01 E9 00 07 02 6C 00 00 00 00 00 00 00 00 00 07 01 E9 00 01 07 02 CF FF 00 11 00 0A 00 00 00 00 00 00 00 00 00 07 01 E9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isFunctionAvailable(@NotNull final ClassDescriptor classDescriptor, @NotNull final SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        final LazyJavaClassDescriptor javaAnalogue = this.getJavaAnalogue(classDescriptor);
        if (javaAnalogue == null) {
            return true;
        }
        final LazyJavaClassDescriptor javaAnalogueClassDescriptor = javaAnalogue;
        if (!functionDescriptor.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME())) {
            return true;
        }
        if (!this.isAdditionalBuiltInsFeatureSupported()) {
            return false;
        }
        final String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default(functionDescriptor, false, false, 3, null);
        final LazyJavaClassMemberScope unsubstitutedMemberScope = javaAnalogueClassDescriptor.getUnsubstitutedMemberScope();
        final Name name = functionDescriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "functionDescriptor.name");
        final Iterable $this$any$iv = unsubstitutedMemberScope.getContributedFunctions(name, NoLookupLocation.FROM_BUILTINS);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmDescriptor$default(it, false, false, 3, null), jvmDescriptor)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final boolean isTrivialCopyConstructorFor(@NotNull final ConstructorDescriptor $this$isTrivialCopyConstructorFor, final ClassDescriptor classDescriptor) {
        if ($this$isTrivialCopyConstructorFor.getValueParameters().size() == 1) {
            final List<ValueParameterDescriptor> valueParameters = $this$isTrivialCopyConstructorFor.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters, "valueParameters");
            final Object single = CollectionsKt___CollectionsKt.single((List<?>)valueParameters);
            Intrinsics.checkExpressionValueIsNotNull(single, "valueParameters.single()");
            final ClassifierDescriptor declarationDescriptor = ((ValueParameterDescriptor)single).getType().getConstructor().getDeclarationDescriptor();
            if (Intrinsics.areEqual((declarationDescriptor != null) ? DescriptorUtilsKt.getFqNameUnsafe(declarationDescriptor) : null, DescriptorUtilsKt.getFqNameUnsafe(classDescriptor))) {
                return true;
            }
        }
        return false;
    }
    
    public JvmBuiltInsSettings(@NotNull final ModuleDescriptor moduleDescriptor, @NotNull final StorageManager storageManager, @NotNull final Function0<? extends ModuleDescriptor> deferredOwnerModuleDescriptor, @NotNull final Function0<Boolean> isAdditionalBuiltInsFeatureSupported) {
        Intrinsics.checkParameterIsNotNull(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(deferredOwnerModuleDescriptor, "deferredOwnerModuleDescriptor");
        Intrinsics.checkParameterIsNotNull(isAdditionalBuiltInsFeatureSupported, "isAdditionalBuiltInsFeatureSupported");
        this.moduleDescriptor = moduleDescriptor;
        this.j2kClassMap = JavaToKotlinClassMap.INSTANCE;
        this.ownerModuleDescriptor$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)deferredOwnerModuleDescriptor);
        this.isAdditionalBuiltInsFeatureSupported$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)isAdditionalBuiltInsFeatureSupported);
        this.mockSerializableType = this.createMockJavaIoSerializableType(storageManager);
        this.cloneableType$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltInsSettings$cloneableType.JvmBuiltInsSettings$cloneableType$2(this, storageManager));
        this.javaAnalogueClassesWithCustomSupertypeCache = storageManager.createCacheWithNotNullValues();
        this.notConsideredDeprecation$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltInsSettings$notConsideredDeprecation.JvmBuiltInsSettings$notConsideredDeprecation$2(this));
    }
    
    public static final /* synthetic */ Set access$getDROP_LIST_METHOD_SIGNATURES$cp() {
        return JvmBuiltInsSettings.DROP_LIST_METHOD_SIGNATURES;
    }
    
    public static final /* synthetic */ Set access$getBLACK_LIST_METHOD_SIGNATURES$cp() {
        return JvmBuiltInsSettings.BLACK_LIST_METHOD_SIGNATURES;
    }
    
    public static final /* synthetic */ Set access$getWHITE_LIST_METHOD_SIGNATURES$cp() {
        return JvmBuiltInsSettings.WHITE_LIST_METHOD_SIGNATURES;
    }
    
    private enum JDKMemberStatus
    {
        BLACK_LIST, 
        WHITE_LIST, 
        NOT_CONSIDERED, 
        DROP;
    }
    
    public static final class Companion
    {
        public final boolean isSerializableInJava(@NotNull final FqNameUnsafe fqName) {
            Intrinsics.checkParameterIsNotNull(fqName, "fqName");
            if (this.isArrayOrPrimitiveArray(fqName)) {
                return true;
            }
            final ClassId mapKotlinToJava = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(fqName);
            if (mapKotlinToJava != null) {
                final ClassId javaClassId = mapKotlinToJava;
                Class<?> forName;
                try {
                    forName = Class.forName(javaClassId.asSingleFqName().asString());
                }
                catch (final ClassNotFoundException e) {
                    return false;
                }
                final Class classViaReflection = forName;
                return Serializable.class.isAssignableFrom(classViaReflection);
            }
            return false;
        }
        
        private final boolean isArrayOrPrimitiveArray(final FqNameUnsafe fqName) {
            return Intrinsics.areEqual(fqName, KotlinBuiltIns.FQ_NAMES.array) || KotlinBuiltIns.isPrimitiveArray(fqName);
        }
        
        @NotNull
        public final Set<String> getDROP_LIST_METHOD_SIGNATURES() {
            return JvmBuiltInsSettings.access$getDROP_LIST_METHOD_SIGNATURES$cp();
        }
        
        @NotNull
        public final Set<String> getBLACK_LIST_METHOD_SIGNATURES() {
            return JvmBuiltInsSettings.access$getBLACK_LIST_METHOD_SIGNATURES$cp();
        }
        
        private final Set<String> buildPrimitiveValueMethodsSet() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: istore_1        /* $i$f$signatures */
            //     2: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
            //     5: astore_2       
            //     6: iconst_0       
            //     7: istore_3       
            //     8: iconst_0       
            //     9: istore          4
            //    11: aload_2        
            //    12: astore          $this$signatures
            //    14: iconst_0       
            //    15: istore          $i$a$-signatures-JvmBuiltInsSettings$Companion$buildPrimitiveValueMethodsSet$1
            //    17: iconst_2       
            //    18: anewarray       Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    21: dup            
            //    22: iconst_0       
            //    23: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    26: aastore        
            //    27: dup            
            //    28: iconst_1       
            //    29: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.CHAR:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    32: aastore        
            //    33: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //    36: checkcast       Ljava/lang/Iterable;
            //    39: astore          7
            //    41: new             Ljava/util/LinkedHashSet;
            //    44: dup            
            //    45: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    48: checkcast       Ljava/util/Collection;
            //    51: astore          destination$iv
            //    53: iconst_0       
            //    54: istore          $i$f$flatMapTo
            //    56: aload           $this$flatMapTo$iv
            //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    63: astore          10
            //    65: aload           10
            //    67: invokeinterface java/util/Iterator.hasNext:()Z
            //    72: ifeq            170
            //    75: aload           10
            //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    82: astore          element$iv
            //    84: aload           element$iv
            //    86: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    89: astore          it
            //    91: iconst_0       
            //    92: istore          $i$a$-flatMapTo-JvmBuiltInsSettings$Companion$buildPrimitiveValueMethodsSet$1$1
            //    94: aload           $this$signatures
            //    96: aload           it
            //    98: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   101: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   104: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
            //   107: dup            
            //   108: ldc             "it.wrapperFqName.shortName().asString()"
            //   110: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   113: iconst_1       
            //   114: anewarray       Ljava/lang/String;
            //   117: dup            
            //   118: iconst_0       
            //   119: new             Ljava/lang/StringBuilder;
            //   122: dup            
            //   123: invokespecial   java/lang/StringBuilder.<init>:()V
            //   126: aload           it
            //   128: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getJavaKeywordName:()Ljava/lang/String;
            //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   134: ldc             "Value()"
            //   136: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   139: aload           it
            //   141: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
            //   144: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   147: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   150: aastore        
            //   151: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.inJavaLang:(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;
            //   154: checkcast       Ljava/lang/Iterable;
            //   157: astore          list$iv
            //   159: aload           destination$iv
            //   161: aload           list$iv
            //   163: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //   166: pop            
            //   167: goto            65
            //   170: aload           destination$iv
            //   172: checkcast       Ljava/util/LinkedHashSet;
            //   175: nop            
            //   176: checkcast       Ljava/util/Set;
            //   179: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Ljava/lang/String;>;
            //    StackMapTable: 00 02 FF 00 41 00 0B 00 00 00 00 00 07 00 63 00 00 07 00 7F 00 07 00 85 00 00 FF 00 68 00 09 00 00 00 00 00 00 00 00 07 00 7F 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        public final Set<String> getWHITE_LIST_METHOD_SIGNATURES() {
            return JvmBuiltInsSettings.access$getWHITE_LIST_METHOD_SIGNATURES$cp();
        }
        
        private final Set<String> buildPrimitiveStringConstructorsSet() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: istore_1        /* $i$f$signatures */
            //     2: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
            //     5: astore_2       
            //     6: iconst_0       
            //     7: istore_3       
            //     8: iconst_0       
            //     9: istore          4
            //    11: aload_2        
            //    12: astore          $this$signatures
            //    14: iconst_0       
            //    15: istore          $i$a$-signatures-JvmBuiltInsSettings$Companion$buildPrimitiveStringConstructorsSet$1
            //    17: bipush          8
            //    19: anewarray       Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    22: dup            
            //    23: iconst_0       
            //    24: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    27: aastore        
            //    28: dup            
            //    29: iconst_1       
            //    30: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BYTE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    33: aastore        
            //    34: dup            
            //    35: iconst_2       
            //    36: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.DOUBLE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    39: aastore        
            //    40: dup            
            //    41: iconst_3       
            //    42: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.FLOAT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    45: aastore        
            //    46: dup            
            //    47: iconst_4       
            //    48: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BYTE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    51: aastore        
            //    52: dup            
            //    53: iconst_5       
            //    54: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    57: aastore        
            //    58: dup            
            //    59: bipush          6
            //    61: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.LONG:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    64: aastore        
            //    65: dup            
            //    66: bipush          7
            //    68: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.SHORT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //    71: aastore        
            //    72: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //    75: checkcast       Ljava/lang/Iterable;
            //    78: astore          7
            //    80: new             Ljava/util/LinkedHashSet;
            //    83: dup            
            //    84: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    87: checkcast       Ljava/util/Collection;
            //    90: astore          destination$iv
            //    92: iconst_0       
            //    93: istore          $i$f$flatMapTo
            //    95: aload           $this$flatMapTo$iv
            //    97: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   102: astore          10
            //   104: aload           10
            //   106: invokeinterface java/util/Iterator.hasNext:()Z
            //   111: ifeq            193
            //   114: aload           10
            //   116: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   121: astore          element$iv
            //   123: aload           element$iv
            //   125: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
            //   128: astore          it
            //   130: iconst_0       
            //   131: istore          $i$a$-flatMapTo-JvmBuiltInsSettings$Companion$buildPrimitiveStringConstructorsSet$1$1
            //   133: aload           $this$signatures
            //   135: aload           it
            //   137: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   140: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   143: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
            //   146: dup            
            //   147: ldc             "it.wrapperFqName.shortName().asString()"
            //   149: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   152: aload           $this$signatures
            //   154: iconst_1       
            //   155: anewarray       Ljava/lang/String;
            //   158: dup            
            //   159: iconst_0       
            //   160: ldc             "Ljava/lang/String;"
            //   162: aastore        
            //   163: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.constructors:([Ljava/lang/String;)[Ljava/lang/String;
            //   166: dup            
            //   167: arraylength    
            //   168: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   171: checkcast       [Ljava/lang/String;
            //   174: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.inJavaLang:(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;
            //   177: checkcast       Ljava/lang/Iterable;
            //   180: astore          list$iv
            //   182: aload           destination$iv
            //   184: aload           list$iv
            //   186: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //   189: pop            
            //   190: goto            104
            //   193: aload           destination$iv
            //   195: checkcast       Ljava/util/LinkedHashSet;
            //   198: nop            
            //   199: checkcast       Ljava/util/Set;
            //   202: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Ljava/lang/String;>;
            //    StackMapTable: 00 02 FF 00 68 00 0B 00 00 00 00 00 07 00 63 00 00 07 00 7F 00 07 00 85 00 00 FF 00 58 00 09 00 00 00 00 00 00 00 00 07 00 7F 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private Companion() {
        }
    }
}
