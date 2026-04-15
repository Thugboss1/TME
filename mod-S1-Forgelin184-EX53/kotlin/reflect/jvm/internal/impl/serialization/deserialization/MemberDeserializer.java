// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class MemberDeserializer
{
    private final AnnotationDeserializer annotationDeserializer;
    private final DeserializationContext c;
    
    @NotNull
    public final PropertyDescriptor loadProperty(@NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final int flags = proto.hasFlags() ? proto.getFlags() : this.loadOldFlags(proto.getOldFlags());
        final DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        final PropertyDescriptor original = null;
        final Annotations annotations3 = this.getAnnotations(proto, flags, AnnotatedCallableKind.PROPERTY);
        final Modality modality = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(flags));
        final Visibility visibility = ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(flags));
        final Boolean value = Flags.IS_VAR.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_VAR.get(flags)");
        final boolean booleanValue = value;
        final Name name = NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName());
        final CallableMemberDescriptor.Kind memberKind = ProtoEnumFlags.INSTANCE.memberKind(Flags.MEMBER_KIND.get(flags));
        final Boolean value2 = Flags.IS_LATEINIT.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value2, "Flags.IS_LATEINIT.get(flags)");
        final boolean booleanValue2 = value2;
        final Boolean value3 = Flags.IS_CONST.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value3, "Flags.IS_CONST.get(flags)");
        final boolean booleanValue3 = value3;
        final Boolean value4 = Flags.IS_EXTERNAL_PROPERTY.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value4, "Flags.IS_EXTERNAL_PROPERTY.get(flags)");
        final boolean booleanValue4 = value4;
        final Boolean value5 = Flags.IS_DELEGATED.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value5, "Flags.IS_DELEGATED.get(flags)");
        final boolean booleanValue5 = value5;
        final Boolean value6 = Flags.IS_EXPECT_PROPERTY.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value6, "Flags.IS_EXPECT_PROPERTY.get(flags)");
        final DeserializedPropertyDescriptor property = new DeserializedPropertyDescriptor(containingDeclaration, original, annotations3, modality, visibility, booleanValue, name, memberKind, booleanValue2, booleanValue3, booleanValue4, booleanValue5, value6, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
        final DeserializationContext c = this.c;
        final DeclarationDescriptor declarationDescriptor = property;
        final List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        Intrinsics.checkExpressionValueIsNotNull(typeParameterList, "proto.typeParameterList");
        final DeserializationContext local = DeserializationContext.childContext$default(c, declarationDescriptor, typeParameterList, null, null, null, null, 60, null);
        final Boolean value7 = Flags.HAS_GETTER.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value7, "Flags.HAS_GETTER.get(flags)");
        final boolean hasGetter = value7;
        final Annotations receiverAnnotations = (hasGetter && ProtoTypeTableUtilKt.hasReceiver(proto)) ? this.getReceiverParameterAnnotations(proto, AnnotatedCallableKind.PROPERTY_GETTER) : Annotations.Companion.getEMPTY();
        final DeserializedPropertyDescriptor deserializedPropertyDescriptor = property;
        final KotlinType type = local.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(proto, this.c.getTypeTable()));
        final List<TypeParameterDescriptor> ownTypeParameters = local.getTypeDeserializer().getOwnTypeParameters();
        final ReceiverParameterDescriptor dispatchReceiverParameter = this.getDispatchReceiverParameter();
        final ProtoBuf.Type receiverType2 = ProtoTypeTableUtilKt.receiverType(proto, this.c.getTypeTable());
        ReceiverParameterDescriptor extensionReceiverParameterForCallable = null;
        Label_0477: {
            if (receiverType2 != null) {
                final ProtoBuf.Type type2 = receiverType2;
                final TypeDeserializer typeDeserializer = local.getTypeDeserializer();
                final ProtoBuf.Type p1 = type2;
                final int n = 0;
                final KotlinType type3 = typeDeserializer.type(p1);
                if (type3 != null) {
                    final KotlinType receiverType = type3;
                    final int n2 = 0;
                    extensionReceiverParameterForCallable = DescriptorFactory.createExtensionReceiverParameterForCallable(property, receiverType, receiverAnnotations);
                    break Label_0477;
                }
            }
            extensionReceiverParameterForCallable = null;
        }
        deserializedPropertyDescriptor.setType(type, ownTypeParameters, dispatchReceiverParameter, extensionReceiverParameterForCallable);
        final Boolean value8 = Flags.HAS_ANNOTATIONS.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value8, "Flags.HAS_ANNOTATIONS.get(flags)");
        final int defaultAccessorFlags = Flags.getAccessorFlags(value8, Flags.VISIBILITY.get(flags), Flags.MODALITY.get(flags), false, false, false);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        if (hasGetter) {
            final int getterFlags = proto.hasGetterFlags() ? proto.getGetterFlags() : defaultAccessorFlags;
            final Boolean value9 = Flags.IS_NOT_DEFAULT.get(getterFlags);
            Intrinsics.checkExpressionValueIsNotNull(value9, "Flags.IS_NOT_DEFAULT.get(getterFlags)");
            final boolean isNotDefault = value9;
            final Boolean value10 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
            Intrinsics.checkExpressionValueIsNotNull(value10, "Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags)");
            final boolean isExternal = value10;
            final Boolean value11 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
            Intrinsics.checkExpressionValueIsNotNull(value11, "Flags.IS_INLINE_ACCESSOR.get(getterFlags)");
            final boolean isInline = value11;
            final Annotations annotations = this.getAnnotations(proto, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
            PropertyGetterDescriptorImpl defaultGetter;
            if (isNotDefault) {
                defaultGetter = new PropertyGetterDescriptorImpl(property, annotations, ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(getterFlags)), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(getterFlags)), !isNotDefault, isExternal, isInline, property.getKind(), null, SourceElement.NO_SOURCE);
            }
            else {
                Intrinsics.checkExpressionValueIsNotNull(defaultGetter = DescriptorFactory.createDefaultGetter(property, annotations), "DescriptorFactory.create\u2026er(property, annotations)");
            }
            final PropertyGetterDescriptorImpl getter = defaultGetter;
            getter.initialize(property.getReturnType());
            propertyGetterDescriptorImpl = getter;
        }
        else {
            propertyGetterDescriptorImpl = null;
        }
        final PropertyGetterDescriptorImpl getter2 = propertyGetterDescriptorImpl;
        final Boolean value12 = Flags.HAS_SETTER.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value12, "Flags.HAS_SETTER.get(flags)");
        PropertySetterDescriptorImpl defaultSetter;
        if (value12) {
            final int setterFlags = proto.hasSetterFlags() ? proto.getSetterFlags() : defaultAccessorFlags;
            final Boolean value13 = Flags.IS_NOT_DEFAULT.get(setterFlags);
            Intrinsics.checkExpressionValueIsNotNull(value13, "Flags.IS_NOT_DEFAULT.get(setterFlags)");
            final boolean isNotDefault2 = value13;
            final Boolean value14 = Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags);
            Intrinsics.checkExpressionValueIsNotNull(value14, "Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags)");
            final boolean isExternal2 = value14;
            final Boolean value15 = Flags.IS_INLINE_ACCESSOR.get(setterFlags);
            Intrinsics.checkExpressionValueIsNotNull(value15, "Flags.IS_INLINE_ACCESSOR.get(setterFlags)");
            final boolean isInline2 = value15;
            final Annotations annotations2 = this.getAnnotations(proto, setterFlags, AnnotatedCallableKind.PROPERTY_SETTER);
            if (isNotDefault2) {
                final PropertySetterDescriptorImpl setter = new PropertySetterDescriptorImpl(property, annotations2, ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(setterFlags)), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(setterFlags)), !isNotDefault2, isExternal2, isInline2, property.getKind(), null, SourceElement.NO_SOURCE);
                final DeserializationContext setterLocal = DeserializationContext.childContext$default(local, setter, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, 60, null);
                final List valueParameters = setterLocal.getMemberDeserializer().valueParameters(CollectionsKt__CollectionsJVMKt.listOf(proto.getSetterValueParameter()), proto, AnnotatedCallableKind.PROPERTY_SETTER);
                setter.initialize(CollectionsKt___CollectionsKt.single((List<? extends ValueParameterDescriptor>)valueParameters));
                defaultSetter = setter;
            }
            else {
                Intrinsics.checkExpressionValueIsNotNull(defaultSetter = DescriptorFactory.createDefaultSetter(property, annotations2, Annotations.Companion.getEMPTY()), "DescriptorFactory.create\u2026ptor */\n                )");
            }
        }
        else {
            defaultSetter = null;
        }
        final PropertySetterDescriptorImpl setter2 = defaultSetter;
        final Boolean value16 = Flags.HAS_CONSTANT.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value16, "Flags.HAS_CONSTANT.get(flags)");
        if (value16) {
            property.setCompileTimeInitializer(this.c.getStorageManager().createNullableLazyValue((Function0<? extends ConstantValue<?>>)new MemberDeserializer$loadProperty.MemberDeserializer$loadProperty$3(this, proto, property)));
        }
        property.initialize(getter2, setter2, new FieldDescriptorImpl(this.getPropertyFieldAnnotations(proto, false), property), new FieldDescriptorImpl(this.getPropertyFieldAnnotations(proto, true), property), this.checkExperimentalCoroutine(property, local.getTypeDeserializer()));
        return property;
    }
    
    private final DeserializedMemberDescriptor.CoroutinesCompatibilityMode checkExperimentalCoroutine(@NotNull final DeserializedMemberDescriptor $this$checkExperimentalCoroutine, final TypeDeserializer typeDeserializer) {
        if (!this.versionAndReleaseCoroutinesMismatch($this$checkExperimentalCoroutine)) {
            return DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
        }
        this.forceUpperBoundsComputation(typeDeserializer);
        return typeDeserializer.getExperimentalSuspendFunctionTypeEncountered() ? DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE : DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
    }
    
    private final void forceUpperBoundsComputation(final TypeDeserializer typeDeserializer) {
        final Iterable $this$forEach$iv = typeDeserializer.getOwnTypeParameters();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final TypeParameterDescriptor it = (TypeParameterDescriptor)element$iv;
            final int n = 0;
            it.getUpperBounds();
        }
    }
    
    private final void initializeWithCoroutinesExperimentalityStatus(@NotNull final DeserializedSimpleFunctionDescriptor $this$initializeWithCoroutinesExperimentalityStatus, final ReceiverParameterDescriptor extensionReceiverParameter, final ReceiverParameterDescriptor dispatchReceiverParameter, final List<? extends TypeParameterDescriptor> typeParameters, final List<? extends ValueParameterDescriptor> unsubstitutedValueParameters, final KotlinType unsubstitutedReturnType, final Modality modality, final Visibility visibility, final Map<? extends CallableDescriptor.UserDataKey<?>, ?> userDataMap, final boolean isSuspend) {
        $this$initializeWithCoroutinesExperimentalityStatus.initialize(extensionReceiverParameter, dispatchReceiverParameter, typeParameters, unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility, userDataMap, this.computeExperimentalityModeForFunctions($this$initializeWithCoroutinesExperimentalityStatus, extensionReceiverParameter, unsubstitutedValueParameters, typeParameters, unsubstitutedReturnType, isSuspend));
    }
    
    private final DeserializedMemberDescriptor.CoroutinesCompatibilityMode computeExperimentalityModeForFunctions(@NotNull final DeserializedCallableMemberDescriptor $this$computeExperimentalityModeForFunctions, final ReceiverParameterDescriptor extensionReceiverParameter, final Collection<? extends ValueParameterDescriptor> parameters, final Collection<? extends TypeParameterDescriptor> typeParameters, final KotlinType returnType, final boolean isSuspend) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* $this$computeExperimentalityModeForFunctions */
        //     2: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;
        //     5: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.versionAndReleaseCoroutinesMismatch:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;)Z
        //     8: ifne            15
        //    11: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //    14: areturn        
        //    15: aload_1         /* $this$computeExperimentalityModeForFunctions */
        //    16: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    19: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.fqNameOrNull:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    22: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    25: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    28: ifeq            35
        //    31: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //    34: areturn        
        //    35: aload_3         /* parameters */
        //    36: checkcast       Ljava/lang/Iterable;
        //    39: astore          $this$map$iv
        //    41: iconst_0       
        //    42: istore          $i$f$map
        //    44: aload           $this$map$iv
        //    46: astore          10
        //    48: new             Ljava/util/ArrayList;
        //    51: dup            
        //    52: aload           $this$map$iv
        //    54: bipush          10
        //    56: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    59: invokespecial   java/util/ArrayList.<init>:(I)V
        //    62: checkcast       Ljava/util/Collection;
        //    65: astore          destination$iv$iv
        //    67: iconst_0       
        //    68: istore          $i$f$mapTo
        //    70: aload           $this$mapTo$iv$iv
        //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    77: astore          13
        //    79: aload           13
        //    81: invokeinterface java/util/Iterator.hasNext:()Z
        //    86: ifeq            134
        //    89: aload           13
        //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    96: astore          item$iv$iv
        //    98: aload           destination$iv$iv
        //   100: aload           item$iv$iv
        //   102: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   105: astore          15
        //   107: astore          24
        //   109: iconst_0       
        //   110: istore          $i$a$-map-MemberDeserializer$computeExperimentalityModeForFunctions$types$1
        //   112: aload           it
        //   114: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   119: astore          25
        //   121: aload           24
        //   123: aload           25
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            79
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: checkcast       Ljava/util/Collection;
        //   142: aload_2         /* extensionReceiverParameter */
        //   143: dup            
        //   144: ifnull          155
        //   147: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   152: goto            157
        //   155: pop            
        //   156: aconst_null    
        //   157: invokestatic    kotlin/collections/CollectionsKt.listOfNotNull:(Ljava/lang/Object;)Ljava/util/List;
        //   160: checkcast       Ljava/lang/Iterable;
        //   163: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   166: astore          types
        //   168: aload           returnType
        //   170: dup            
        //   171: ifnull          186
        //   174: aload_0         /* this */
        //   175: swap           
        //   176: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.containsSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   179: iconst_1       
        //   180: if_icmpne       194
        //   183: goto            190
        //   186: pop            
        //   187: goto            194
        //   190: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   193: areturn        
        //   194: aload           typeParameters
        //   196: checkcast       Ljava/lang/Iterable;
        //   199: astore          $this$any$iv
        //   201: iconst_0       
        //   202: istore          $i$f$any
        //   204: aload           $this$any$iv
        //   206: instanceof      Ljava/util/Collection;
        //   209: ifeq            229
        //   212: aload           $this$any$iv
        //   214: checkcast       Ljava/util/Collection;
        //   217: invokeinterface java/util/Collection.isEmpty:()Z
        //   222: ifeq            229
        //   225: iconst_0       
        //   226: goto            382
        //   229: aload           $this$any$iv
        //   231: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   236: astore          10
        //   238: aload           10
        //   240: invokeinterface java/util/Iterator.hasNext:()Z
        //   245: ifeq            381
        //   248: aload           10
        //   250: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   255: astore          element$iv
        //   257: aload           element$iv
        //   259: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   262: astore          typeParameter
        //   264: iconst_0       
        //   265: istore          $i$a$-any-MemberDeserializer$computeExperimentalityModeForFunctions$1
        //   267: aload           typeParameter
        //   269: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   274: dup            
        //   275: ldc_w           "typeParameter.upperBounds"
        //   278: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   281: checkcast       Ljava/lang/Iterable;
        //   284: astore          $this$any$iv
        //   286: iconst_0       
        //   287: istore          $i$f$any
        //   289: aload           $this$any$iv
        //   291: instanceof      Ljava/util/Collection;
        //   294: ifeq            314
        //   297: aload           $this$any$iv
        //   299: checkcast       Ljava/util/Collection;
        //   302: invokeinterface java/util/Collection.isEmpty:()Z
        //   307: ifeq            314
        //   310: iconst_0       
        //   311: goto            373
        //   314: aload           $this$any$iv
        //   316: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   321: astore          16
        //   323: aload           16
        //   325: invokeinterface java/util/Iterator.hasNext:()Z
        //   330: ifeq            372
        //   333: aload           16
        //   335: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   340: astore          element$iv
        //   342: aload           element$iv
        //   344: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   347: astore          it
        //   349: iconst_0       
        //   350: istore          $i$a$-any-MemberDeserializer$computeExperimentalityModeForFunctions$1$1
        //   352: aload_0         /* this */
        //   353: aload           it
        //   355: dup            
        //   356: ldc_w           "it"
        //   359: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   362: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.containsSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   365: ifeq            323
        //   368: iconst_1       
        //   369: goto            373
        //   372: iconst_0       
        //   373: nop            
        //   374: ifeq            238
        //   377: iconst_1       
        //   378: goto            382
        //   381: iconst_0       
        //   382: ifeq            389
        //   385: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   388: areturn        
        //   389: aload           types
        //   391: checkcast       Ljava/lang/Iterable;
        //   394: astore          $this$map$iv
        //   396: iconst_0       
        //   397: istore          $i$f$map
        //   399: aload           $this$map$iv
        //   401: astore          11
        //   403: new             Ljava/util/ArrayList;
        //   406: dup            
        //   407: aload           $this$map$iv
        //   409: bipush          10
        //   411: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   414: invokespecial   java/util/ArrayList.<init>:(I)V
        //   417: checkcast       Ljava/util/Collection;
        //   420: astore          destination$iv$iv
        //   422: iconst_0       
        //   423: istore          $i$f$mapTo
        //   425: aload           $this$mapTo$iv$iv
        //   427: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   432: astore          14
        //   434: aload           14
        //   436: invokeinterface java/util/Iterator.hasNext:()Z
        //   441: ifeq            647
        //   444: aload           14
        //   446: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   451: astore          item$iv$iv
        //   453: aload           destination$iv$iv
        //   455: aload           item$iv$iv
        //   457: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   460: astore          16
        //   462: astore          24
        //   464: iconst_0       
        //   465: istore          $i$a$-map-MemberDeserializer$computeExperimentalityModeForFunctions$maxFromParameters$1
        //   467: nop            
        //   468: aload           type
        //   470: dup            
        //   471: ldc_w           "type"
        //   474: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   477: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.isSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   480: ifeq            614
        //   483: aload           type
        //   485: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   488: invokeinterface java/util/List.size:()I
        //   493: iconst_3       
        //   494: if_icmpgt       614
        //   497: aload           type
        //   499: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   502: checkcast       Ljava/lang/Iterable;
        //   505: astore          $this$any$iv
        //   507: iconst_0       
        //   508: istore          $i$f$any
        //   510: aload           $this$any$iv
        //   512: instanceof      Ljava/util/Collection;
        //   515: ifeq            535
        //   518: aload           $this$any$iv
        //   520: checkcast       Ljava/util/Collection;
        //   523: invokeinterface java/util/Collection.isEmpty:()Z
        //   528: ifeq            535
        //   531: iconst_0       
        //   532: goto            599
        //   535: aload           $this$any$iv
        //   537: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   542: astore          20
        //   544: aload           20
        //   546: invokeinterface java/util/Iterator.hasNext:()Z
        //   551: ifeq            598
        //   554: aload           20
        //   556: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   561: astore          element$iv
        //   563: aload           element$iv
        //   565: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   568: astore          it
        //   570: iconst_0       
        //   571: istore          $i$a$-any-MemberDeserializer$computeExperimentalityModeForFunctions$maxFromParameters$1$1
        //   573: aload_0         /* this */
        //   574: aload           it
        //   576: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   581: dup            
        //   582: ldc_w           "it.type"
        //   585: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   588: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.containsSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   591: ifeq            544
        //   594: iconst_1       
        //   595: goto            599
        //   598: iconst_0       
        //   599: ifeq            608
        //   602: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   605: goto            632
        //   608: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.NEEDS_WRAPPER:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   611: goto            632
        //   614: aload_0         /* this */
        //   615: aload           type
        //   617: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.containsSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   620: ifeq            629
        //   623: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   626: goto            632
        //   629: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   632: astore          25
        //   634: aload           24
        //   636: aload           25
        //   638: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   643: pop            
        //   644: goto            434
        //   647: aload           destination$iv$iv
        //   649: checkcast       Ljava/util/List;
        //   652: checkcast       Ljava/lang/Iterable;
        //   655: invokestatic    kotlin/collections/CollectionsKt.max:(Ljava/lang/Iterable;)Ljava/lang/Comparable;
        //   658: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   661: dup            
        //   662: ifnull          668
        //   665: goto            672
        //   668: pop            
        //   669: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   672: astore          maxFromParameters
        //   674: iload           isSuspend
        //   676: ifeq            685
        //   679: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.NEEDS_WRAPPER:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   682: goto            688
        //   685: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   688: checkcast       Ljava/lang/Comparable;
        //   691: aload           maxFromParameters
        //   693: checkcast       Ljava/lang/Comparable;
        //   696: invokestatic    kotlin/comparisons/ComparisonsKt.maxOf:(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;
        //   699: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   702: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedCallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //    StackMapTable: 00 20 0F FF 00 13 00 07 07 00 02 00 07 01 05 07 02 0D 07 02 0D 07 01 01 01 00 00 FF 00 2B 00 0E 07 00 02 00 07 01 05 00 07 02 0D 07 01 01 01 00 00 00 00 07 02 0D 00 07 01 F3 00 00 F9 00 36 FF 00 14 00 07 07 00 02 00 00 00 07 02 0D 07 01 01 01 00 02 07 02 0D 07 01 05 FF 00 01 00 07 07 00 02 00 00 00 07 02 0D 07 01 01 01 00 02 07 02 0D 07 01 01 FF 00 1C 00 08 07 00 02 00 00 00 07 02 0D 00 01 07 01 03 00 01 07 01 01 FF 00 03 00 00 00 00 FF 00 03 00 08 07 00 02 00 00 00 07 02 0D 00 01 07 01 03 00 00 FF 00 22 00 09 07 00 02 00 00 00 00 00 01 07 01 03 07 01 ED 00 00 FF 00 08 00 0B 07 00 02 00 00 00 00 00 01 07 01 03 00 00 07 01 F3 00 00 FF 00 4B 00 0F 07 00 02 00 00 00 00 00 01 07 01 03 00 00 07 01 F3 00 00 00 07 01 ED 00 00 FF 00 08 00 11 07 00 02 00 00 00 00 00 01 07 01 03 00 00 07 01 F3 00 00 00 00 00 07 01 F3 00 00 FF 00 30 00 0B 07 00 02 00 00 00 00 00 01 07 01 03 00 00 07 01 F3 00 00 40 01 F8 00 07 40 01 06 FF 00 2C 00 0F 07 00 02 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 07 01 F3 00 00 FF 00 64 00 19 07 00 02 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 07 01 F3 00 00 00 07 01 ED 00 00 00 00 00 07 02 0D 00 00 FF 00 08 00 19 07 00 02 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 07 01 F3 00 00 00 00 00 07 01 F3 00 00 00 07 02 0D 00 00 FF 00 35 00 19 07 00 02 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 07 01 F3 00 00 00 00 00 00 00 00 00 07 02 0D 00 00 40 01 08 FF 00 05 00 19 07 00 02 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 07 01 F3 00 07 01 01 00 00 00 00 00 00 00 07 02 0D 00 00 FF 00 0E 00 19 07 00 02 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 07 01 F3 00 00 00 00 00 00 00 00 00 07 02 0D 00 00 42 07 01 D9 FF 00 0E 00 0D 00 00 00 00 00 00 01 00 00 00 00 00 07 02 0D 00 00 FF 00 14 00 07 00 00 00 00 00 00 01 00 01 07 01 D9 43 07 01 D9 FF 00 0C 00 09 00 00 00 00 00 00 00 00 07 01 D9 00 00 42 07 01 D9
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
    
    private final boolean containsSuspendFunctionType(@NotNull final KotlinType $this$containsSuspendFunctionType) {
        return TypeUtilsKt.contains($this$containsSuspendFunctionType, MemberDeserializer$containsSuspendFunctionType$1.INSTANCE);
    }
    
    private final boolean versionAndReleaseCoroutinesMismatch(@NotNull final DeserializedMemberDescriptor $this$versionAndReleaseCoroutinesMismatch) {
        if (this.c.getComponents().getConfiguration().getReleaseCoroutines()) {
            final Iterable $this$none$iv = $this$versionAndReleaseCoroutinesMismatch.getVersionRequirements();
            final int $i$f$none = 0;
            boolean b = false;
            Label_0137: {
                if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                    b = true;
                }
                else {
                    for (final Object element$iv : $this$none$iv) {
                        final VersionRequirement it = (VersionRequirement)element$iv;
                        final int n = 0;
                        if (Intrinsics.areEqual(it.getVersion(), new VersionRequirement.Version(1, 3, 0, 4, null)) && it.getKind() == ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION) {
                            b = false;
                            break Label_0137;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    private final int loadOldFlags(final int oldFlags) {
        final int lowSixBits = oldFlags & 0x3F;
        final int rest = oldFlags >> 8 << 6;
        return lowSixBits + rest;
    }
    
    @NotNull
    public final SimpleFunctionDescriptor loadFunction(@NotNull final ProtoBuf.Function proto) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final int flags = proto.hasFlags() ? proto.getFlags() : this.loadOldFlags(proto.getOldFlags());
        final Annotations annotations = this.getAnnotations(proto, flags, AnnotatedCallableKind.FUNCTION);
        final Annotations receiverAnnotations = ProtoTypeTableUtilKt.hasReceiver(proto) ? this.getReceiverParameterAnnotations(proto, AnnotatedCallableKind.FUNCTION) : Annotations.Companion.getEMPTY();
        final VersionRequirementTable versionRequirementTable = Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(this.c.getContainingDeclaration()).child(NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName())), SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME) ? VersionRequirementTable.Companion.getEMPTY() : this.c.getVersionRequirementTable();
        final DeserializedSimpleFunctionDescriptor function = new DeserializedSimpleFunctionDescriptor(this.c.getContainingDeclaration(), null, annotations, NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName()), ProtoEnumFlags.INSTANCE.memberKind(Flags.MEMBER_KIND.get(flags)), proto, this.c.getNameResolver(), this.c.getTypeTable(), versionRequirementTable, this.c.getContainerSource(), null, 1024, null);
        final DeserializationContext c = this.c;
        final DeclarationDescriptor declarationDescriptor = function;
        final List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        Intrinsics.checkExpressionValueIsNotNull(typeParameterList, "proto.typeParameterList");
        final DeserializationContext local = DeserializationContext.childContext$default(c, declarationDescriptor, typeParameterList, null, null, null, null, 60, null);
        MemberDeserializer memberDeserializer = this;
        final DeserializedSimpleFunctionDescriptor $this$initializeWithCoroutinesExperimentalityStatus = function;
        final ProtoBuf.Type receiverType2 = ProtoTypeTableUtilKt.receiverType(proto, this.c.getTypeTable());
        ReceiverParameterDescriptor extensionReceiverParameter = null;
        Label_0340: {
            if (receiverType2 != null) {
                final ProtoBuf.Type type = receiverType2;
                final TypeDeserializer typeDeserializer = local.getTypeDeserializer();
                final ProtoBuf.Type p1 = type;
                final int n = 0;
                final KotlinType type2 = typeDeserializer.type(p1);
                memberDeserializer = this;
                final KotlinType kotlinType = type2;
                if (kotlinType != null) {
                    final KotlinType receiverType = kotlinType;
                    final int n2 = 0;
                    final ReceiverParameterDescriptor extensionReceiverParameterForCallable = DescriptorFactory.createExtensionReceiverParameterForCallable(function, receiverType, receiverAnnotations);
                    memberDeserializer = this;
                    extensionReceiverParameter = extensionReceiverParameterForCallable;
                    break Label_0340;
                }
            }
            extensionReceiverParameter = null;
        }
        final ReceiverParameterDescriptor dispatchReceiverParameter = this.getDispatchReceiverParameter();
        final List<TypeParameterDescriptor> ownTypeParameters = local.getTypeDeserializer().getOwnTypeParameters();
        final MemberDeserializer memberDeserializer2 = local.getMemberDeserializer();
        final List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        Intrinsics.checkExpressionValueIsNotNull(valueParameterList, "proto.valueParameterList");
        final List<ValueParameterDescriptor> valueParameters = memberDeserializer2.valueParameters(valueParameterList, proto, AnnotatedCallableKind.FUNCTION);
        final KotlinType type3 = local.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(proto, this.c.getTypeTable()));
        final Modality modality = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(flags));
        final Visibility visibility = ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(flags));
        final Map<? extends CallableDescriptor.UserDataKey<?>, ?> emptyMap = MapsKt__MapsKt.emptyMap();
        final Boolean value = Flags.IS_SUSPEND.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_SUSPEND.get(flags)");
        memberDeserializer.initializeWithCoroutinesExperimentalityStatus($this$initializeWithCoroutinesExperimentalityStatus, extensionReceiverParameter, dispatchReceiverParameter, ownTypeParameters, valueParameters, type3, modality, visibility, emptyMap, value);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor = function;
        final Boolean value2 = Flags.IS_OPERATOR.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value2, "Flags.IS_OPERATOR.get(flags)");
        deserializedSimpleFunctionDescriptor.setOperator(value2);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor2 = function;
        final Boolean value3 = Flags.IS_INFIX.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value3, "Flags.IS_INFIX.get(flags)");
        deserializedSimpleFunctionDescriptor2.setInfix(value3);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor3 = function;
        final Boolean value4 = Flags.IS_EXTERNAL_FUNCTION.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value4, "Flags.IS_EXTERNAL_FUNCTION.get(flags)");
        deserializedSimpleFunctionDescriptor3.setExternal(value4);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor4 = function;
        final Boolean value5 = Flags.IS_INLINE.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value5, "Flags.IS_INLINE.get(flags)");
        deserializedSimpleFunctionDescriptor4.setInline(value5);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor5 = function;
        final Boolean value6 = Flags.IS_TAILREC.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value6, "Flags.IS_TAILREC.get(flags)");
        deserializedSimpleFunctionDescriptor5.setTailrec(value6);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor6 = function;
        final Boolean value7 = Flags.IS_SUSPEND.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value7, "Flags.IS_SUSPEND.get(flags)");
        deserializedSimpleFunctionDescriptor6.setSuspend(value7);
        final DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor7 = function;
        final Boolean value8 = Flags.IS_EXPECT_FUNCTION.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(value8, "Flags.IS_EXPECT_FUNCTION.get(flags)");
        deserializedSimpleFunctionDescriptor7.setExpect(value8);
        final Pair mapValueForContract = this.c.getComponents().getContractDeserializer().deserializeContractFromFunction(proto, function, this.c.getTypeTable(), this.c.getTypeDeserializer());
        if (mapValueForContract != null) {
            function.putInUserDataMap(mapValueForContract.getFirst(), mapValueForContract.getSecond());
        }
        return function;
    }
    
    @NotNull
    public final TypeAliasDescriptor loadTypeAlias(@NotNull final ProtoBuf.TypeAlias proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //     9: aload_1         /* proto */
        //    10: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getAnnotationList:()Ljava/util/List;
        //    13: dup            
        //    14: ldc_w           "proto.annotationList"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore_3       
        //    24: astore          12
        //    26: iconst_0       
        //    27: istore          $i$f$map
        //    29: aload_3         /* $this$map$iv */
        //    30: astore          5
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: aload_3         /* $this$map$iv */
        //    37: bipush          10
        //    39: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    42: invokespecial   java/util/ArrayList.<init>:(I)V
        //    45: checkcast       Ljava/util/Collection;
        //    48: astore          destination$iv$iv
        //    50: iconst_0       
        //    51: istore          $i$f$mapTo
        //    53: aload           $this$mapTo$iv$iv
        //    55: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    60: astore          8
        //    62: aload           8
        //    64: invokeinterface java/util/Iterator.hasNext:()Z
        //    69: ifeq            133
        //    72: aload           8
        //    74: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    79: astore          item$iv$iv
        //    81: aload           destination$iv$iv
        //    83: aload           item$iv$iv
        //    85: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    88: astore          10
        //    90: astore          13
        //    92: iconst_0       
        //    93: istore          $i$a$-map-MemberDeserializer$loadTypeAlias$annotations$1
        //    95: aload_0         /* this */
        //    96: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.annotationDeserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //    99: aload           it
        //   101: dup            
        //   102: ldc_w           "it"
        //   105: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   108: aload_0         /* this */
        //   109: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   112: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   115: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   118: astore          14
        //   120: aload           13
        //   122: aload           14
        //   124: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   129: pop            
        //   130: goto            62
        //   133: aload           destination$iv$iv
        //   135: checkcast       Ljava/util/List;
        //   138: astore          13
        //   140: aload           12
        //   142: aload           13
        //   144: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   147: astore_2        /* annotations */
        //   148: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   151: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   154: aload_1         /* proto */
        //   155: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getFlags:()I
        //   158: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   161: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //   164: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.visibility:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;)Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   167: astore_3        /* visibility */
        //   168: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeAliasDescriptor;
        //   171: dup            
        //   172: aload_0         /* this */
        //   173: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   176: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   179: aload_0         /* this */
        //   180: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   183: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   186: aload_2         /* annotations */
        //   187: aload_0         /* this */
        //   188: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   194: aload_1         /* proto */
        //   195: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getName:()I
        //   198: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   201: aload_3         /* visibility */
        //   202: aload_1         /* proto */
        //   203: aload_0         /* this */
        //   204: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   207: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   210: aload_0         /* this */
        //   211: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   214: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   217: aload_0         /* this */
        //   218: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   221: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getVersionRequirementTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;
        //   224: aload_0         /* this */
        //   225: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   228: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainerSource:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;
        //   231: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeAliasDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;)V
        //   234: astore          typeAlias
        //   236: aload_0         /* this */
        //   237: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   240: aload           typeAlias
        //   242: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   245: aload_1         /* proto */
        //   246: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getTypeParameterList:()Ljava/util/List;
        //   249: dup            
        //   250: ldc             "proto.typeParameterList"
        //   252: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   255: aconst_null    
        //   256: aconst_null    
        //   257: aconst_null    
        //   258: aconst_null    
        //   259: bipush          60
        //   261: aconst_null    
        //   262: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.childContext$default:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   265: astore          local
        //   267: aload           typeAlias
        //   269: aload           local
        //   271: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   274: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.getOwnTypeParameters:()Ljava/util/List;
        //   277: aload           local
        //   279: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   282: aload_1         /* proto */
        //   283: aload_0         /* this */
        //   284: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   287: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   290: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.underlyingType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   293: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   296: aload           local
        //   298: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   301: aload_1         /* proto */
        //   302: aload_0         /* this */
        //   303: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   306: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   309: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.expandedType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   312: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   315: aload_0         /* this */
        //   316: aload           typeAlias
        //   318: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;
        //   321: aload           local
        //   323: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   326: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.checkExperimentalCoroutine:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
        //   329: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeAliasDescriptor.initialize:(Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor$CoroutinesCompatibilityMode;)V
        //   332: aload           typeAlias
        //   334: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   337: areturn        
        //    StackMapTable: 00 02 FF 00 3E 00 0D 07 00 02 07 03 5E 00 00 00 00 07 02 0D 00 07 01 F3 00 00 00 07 00 DB 00 00 FF 00 46 00 0D 07 00 02 07 03 5E 00 00 00 00 07 02 0D 00 00 00 00 00 07 00 DB 00 00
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
    
    private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
        DeclarationDescriptor containingDeclaration;
        if (!((containingDeclaration = this.c.getContainingDeclaration()) instanceof ClassDescriptor)) {
            containingDeclaration = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
        return (classDescriptor != null) ? classDescriptor.getThisAsReceiverParameter() : null;
    }
    
    @NotNull
    public final ClassConstructorDescriptor loadConstructor(@NotNull final ProtoBuf.Constructor proto, final boolean isPrimary) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        if (containingDeclaration == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
        final DeserializedClassConstructorDescriptor descriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, this.getAnnotations(proto, proto.getFlags(), AnnotatedCallableKind.FUNCTION), isPrimary, CallableMemberDescriptor.Kind.DECLARATION, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource(), null, 1024, null);
        final DeserializationContext local = DeserializationContext.childContext$default(this.c, descriptor, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, 60, null);
        final DeserializedClassConstructorDescriptor deserializedClassConstructorDescriptor = descriptor;
        final MemberDeserializer memberDeserializer = local.getMemberDeserializer();
        final List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        Intrinsics.checkExpressionValueIsNotNull(valueParameterList, "proto.valueParameterList");
        deserializedClassConstructorDescriptor.initialize(memberDeserializer.valueParameters(valueParameterList, proto, AnnotatedCallableKind.FUNCTION), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(proto.getFlags())));
        descriptor.setReturnType(classDescriptor.getDefaultType());
        DeclarationDescriptor containingDeclaration2;
        if (!((containingDeclaration2 = this.c.getContainingDeclaration()) instanceof DeserializedClassDescriptor)) {
            containingDeclaration2 = null;
        }
        final DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor)containingDeclaration2;
        boolean b = false;
        Label_0268: {
            if (deserializedClassDescriptor != null) {
                final DeserializationContext c = deserializedClassDescriptor.getC();
                if (c != null) {
                    final TypeDeserializer typeDeserializer = c.getTypeDeserializer();
                    if (typeDeserializer != null) {
                        if (typeDeserializer.getExperimentalSuspendFunctionTypeEncountered() && this.versionAndReleaseCoroutinesMismatch(descriptor)) {
                            b = true;
                            break Label_0268;
                        }
                    }
                }
            }
            b = false;
        }
        final boolean doesClassContainIncompatibility = b;
        final DeserializedClassConstructorDescriptor deserializedClassConstructorDescriptor2 = descriptor;
        Enum<DeserializedMemberDescriptor.CoroutinesCompatibilityMode> coroutinesExperimentalCompatibilityMode$deserialization;
        if (doesClassContainIncompatibility) {
            coroutinesExperimentalCompatibilityMode$deserialization = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
        }
        else {
            final DeserializedCallableMemberDescriptor $this$computeExperimentalityModeForFunctions = descriptor;
            final ReceiverParameterDescriptor extensionReceiverParameter = null;
            final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters, "descriptor.valueParameters");
            final Collection parameters = valueParameters;
            final List<TypeParameterDescriptor> typeParameters = descriptor.getTypeParameters();
            Intrinsics.checkExpressionValueIsNotNull(typeParameters, "descriptor.typeParameters");
            coroutinesExperimentalCompatibilityMode$deserialization = this.computeExperimentalityModeForFunctions($this$computeExperimentalityModeForFunctions, extensionReceiverParameter, parameters, typeParameters, descriptor.getReturnType(), false);
        }
        deserializedClassConstructorDescriptor2.setCoroutinesExperimentalCompatibilityMode$deserialization((DeserializedMemberDescriptor.CoroutinesCompatibilityMode)coroutinesExperimentalCompatibilityMode$deserialization);
        return descriptor;
    }
    
    private final Annotations getAnnotations(final MessageLite proto, final int flags, final AnnotatedCallableKind kind) {
        if (!Flags.HAS_ANNOTATIONS.get(flags)) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0<? extends List<? extends AnnotationDescriptor>>)new MemberDeserializer$getAnnotations.MemberDeserializer$getAnnotations$1(this, proto, kind));
    }
    
    private final Annotations getPropertyFieldAnnotations(final ProtoBuf.Property proto, final boolean isDelegate) {
        if (!Flags.HAS_ANNOTATIONS.get(proto.getFlags())) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0<? extends List<? extends AnnotationDescriptor>>)new MemberDeserializer$getPropertyFieldAnnotations.MemberDeserializer$getPropertyFieldAnnotations$1(this, isDelegate, proto));
    }
    
    private final Annotations getReceiverParameterAnnotations(final MessageLite proto, final AnnotatedCallableKind kind) {
        return new DeserializedAnnotations(this.c.getStorageManager(), (Function0<? extends List<? extends AnnotationDescriptor>>)new MemberDeserializer$getReceiverParameterAnnotations.MemberDeserializer$getReceiverParameterAnnotations$1(this, proto, kind));
    }
    
    private final List<ValueParameterDescriptor> valueParameters(final List<ProtoBuf.ValueParameter> valueParameters, final MessageLite callable, final AnnotatedCallableKind kind) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //     7: dup            
        //     8: ifnonnull       22
        //    11: new             Lkotlin/TypeCastException;
        //    14: dup            
        //    15: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"
        //    18: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    21: athrow         
        //    22: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    25: astore          callableDescriptor
        //    27: aload_0         /* this */
        //    28: aload           callableDescriptor
        //    30: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    35: dup            
        //    36: ldc_w           "callableDescriptor.containingDeclaration"
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.asProtoContainer:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;
        //    45: astore          containerOfCallable
        //    47: aload_1         /* valueParameters */
        //    48: checkcast       Ljava/lang/Iterable;
        //    51: astore          $this$mapIndexed$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapIndexed
        //    56: aload           $this$mapIndexed$iv
        //    58: astore          8
        //    60: new             Ljava/util/ArrayList;
        //    63: dup            
        //    64: aload           $this$mapIndexed$iv
        //    66: bipush          10
        //    68: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    71: invokespecial   java/util/ArrayList.<init>:(I)V
        //    74: checkcast       Ljava/util/Collection;
        //    77: astore          destination$iv$iv
        //    79: iconst_0       
        //    80: istore          $i$f$mapIndexedTo
        //    82: iconst_0       
        //    83: istore          index$iv$iv
        //    85: aload           $this$mapIndexedTo$iv$iv
        //    87: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    92: astore          12
        //    94: aload           12
        //    96: invokeinterface java/util/Iterator.hasNext:()Z
        //   101: ifeq            514
        //   104: aload           12
        //   106: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   111: astore          item$iv$iv
        //   113: aload           destination$iv$iv
        //   115: iload           index$iv$iv
        //   117: iinc            index$iv$iv, 1
        //   120: istore          14
        //   122: astore          15
        //   124: iconst_0       
        //   125: istore          16
        //   127: iload           14
        //   129: ifge            135
        //   132: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   135: iload           14
        //   137: istore          17
        //   139: aload           15
        //   141: iload           17
        //   143: aload           item$iv$iv
        //   145: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //   148: astore          18
        //   150: istore          19
        //   152: astore          40
        //   154: iconst_0       
        //   155: istore          $i$a$-mapIndexed-MemberDeserializer$valueParameters$1
        //   157: aload           proto
        //   159: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.hasFlags:()Z
        //   162: ifeq            173
        //   165: aload           proto
        //   167: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.getFlags:()I
        //   170: goto            174
        //   173: iconst_0       
        //   174: istore          flags
        //   176: aload           containerOfCallable
        //   178: ifnull          243
        //   181: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.HAS_ANNOTATIONS:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   184: iload           flags
        //   186: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   189: dup            
        //   190: ldc_w           "Flags.HAS_ANNOTATIONS.get(flags)"
        //   193: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   196: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   199: ifeq            243
        //   202: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/NonEmptyDeserializedAnnotations;
        //   205: dup            
        //   206: aload_0         /* this */
        //   207: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   210: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   213: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$valueParameters$$inlined$mapIndexed$lambda$1;
        //   216: dup            
        //   217: iload           i
        //   219: aload           proto
        //   221: aload_0         /* this */
        //   222: aload           containerOfCallable
        //   224: aload_2         /* callable */
        //   225: aload_3         /* kind */
        //   226: aload           callableDescriptor
        //   228: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$valueParameters$$inlined$mapIndexed$lambda$1.<init>:(ILkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)V
        //   231: checkcast       Lkotlin/jvm/functions/Function0;
        //   234: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/NonEmptyDeserializedAnnotations.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/jvm/functions/Function0;)V
        //   237: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   240: goto            249
        //   243: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   246: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   249: astore          annotations
        //   251: aload           callableDescriptor
        //   253: aconst_null    
        //   254: iload           i
        //   256: aload           annotations
        //   258: aload_0         /* this */
        //   259: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   262: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   265: aload           proto
        //   267: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.getName:()I
        //   270: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   273: aload_0         /* this */
        //   274: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   277: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   280: aload           proto
        //   282: aload_0         /* this */
        //   283: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   286: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   289: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   292: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   295: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.DECLARES_DEFAULT_VALUE:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   298: iload           flags
        //   300: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   303: dup            
        //   304: ldc_w           "Flags.DECLARES_DEFAULT_VALUE.get(flags)"
        //   307: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   310: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   313: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_CROSSINLINE:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   316: iload           flags
        //   318: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   321: dup            
        //   322: ldc_w           "Flags.IS_CROSSINLINE.get(flags)"
        //   325: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   328: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   331: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_NOINLINE:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   334: iload           flags
        //   336: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   339: dup            
        //   340: ldc_w           "Flags.IS_NOINLINE.get(flags)"
        //   343: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   346: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   349: aload           proto
        //   351: aload_0         /* this */
        //   352: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   355: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   358: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.varargElementType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   361: dup            
        //   362: ifnull          435
        //   365: astore          23
        //   367: istore          24
        //   369: istore          25
        //   371: istore          26
        //   373: astore          27
        //   375: astore          28
        //   377: astore          29
        //   379: istore          30
        //   381: astore          31
        //   383: astore          32
        //   385: iconst_0       
        //   386: istore          35
        //   388: iconst_0       
        //   389: istore          36
        //   391: aload           23
        //   393: astore          it
        //   395: iconst_0       
        //   396: istore          $i$a$-let-MemberDeserializer$valueParameters$1$1
        //   398: aload_0         /* this */
        //   399: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   402: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   405: aload           it
        //   407: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   410: astore          39
        //   412: aload           32
        //   414: aload           31
        //   416: iload           30
        //   418: aload           29
        //   420: aload           28
        //   422: aload           27
        //   424: iload           26
        //   426: iload           25
        //   428: iload           24
        //   430: aload           39
        //   432: goto            437
        //   435: pop            
        //   436: aconst_null    
        //   437: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   440: dup            
        //   441: ldc_w           "SourceElement.NO_SOURCE"
        //   444: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   447: astore          42
        //   449: astore          43
        //   451: istore          44
        //   453: istore          45
        //   455: istore          46
        //   457: astore          47
        //   459: astore          48
        //   461: astore          49
        //   463: istore          50
        //   465: astore          51
        //   467: astore          52
        //   469: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   472: dup            
        //   473: aload           52
        //   475: aload           51
        //   477: iload           50
        //   479: aload           49
        //   481: aload           48
        //   483: aload           47
        //   485: iload           46
        //   487: iload           45
        //   489: iload           44
        //   491: aload           43
        //   493: aload           42
        //   495: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   498: nop            
        //   499: astore          41
        //   501: aload           40
        //   503: aload           41
        //   505: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   510: pop            
        //   511: goto            94
        //   514: aload           destination$iv$iv
        //   516: checkcast       Ljava/util/List;
        //   519: checkcast       Ljava/lang/Iterable;
        //   522: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   525: areturn        
        //    Signature:
        //  (Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;>;Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 0A 56 07 00 B7 FF 00 47 00 0D 07 00 02 00 07 00 39 07 00 3B 07 00 F9 07 03 F0 00 00 00 07 02 0D 00 01 07 01 F3 00 00 FE 00 28 07 00 04 01 07 02 0D FF 00 25 00 29 07 00 02 00 07 00 39 07 00 3B 07 00 F9 07 03 F0 00 00 00 07 02 0D 00 01 07 01 F3 00 00 00 00 00 07 03 F6 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 02 0D 00 00 40 01 FF 00 44 00 29 07 00 02 00 07 00 39 07 00 3B 07 00 F9 07 03 F0 00 00 00 07 02 0D 00 01 07 01 F3 00 00 00 00 00 07 03 F6 01 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 02 0D 00 00 45 07 00 D5 FF 00 B9 00 29 07 00 02 00 07 00 39 07 00 3B 07 00 F9 07 03 F0 00 00 00 07 02 0D 00 01 07 01 F3 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 02 0D 00 0A 07 00 F9 05 01 07 00 D5 07 04 15 07 01 01 01 01 01 07 04 17 FF 00 01 00 29 07 00 02 00 07 00 39 07 00 3B 07 00 F9 07 03 F0 00 00 00 07 02 0D 00 01 07 01 F3 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 02 0D 00 0A 07 00 F9 05 01 07 00 D5 07 04 15 07 01 01 01 01 01 07 01 01 FF 00 4C 00 0A 00 00 00 00 00 00 00 00 00 07 02 0D 00 00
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
    
    private final ProtoContainer asProtoContainer(@NotNull final DeclarationDescriptor $this$asProtoContainer) {
        return ($this$asProtoContainer instanceof PackageFragmentDescriptor) ? new ProtoContainer.Package(((PackageFragmentDescriptor)$this$asProtoContainer).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), this.c.getContainerSource()) : (($this$asProtoContainer instanceof DeserializedClassDescriptor) ? ((ProtoContainer)((DeserializedClassDescriptor)$this$asProtoContainer).getThisAsProtoContainer$deserialization()) : null);
    }
    
    public MemberDeserializer(@NotNull final DeserializationContext c) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        this.c = c;
        this.annotationDeserializer = new AnnotationDeserializer(this.c.getComponents().getModuleDescriptor(), this.c.getComponents().getNotFoundClasses());
    }
}
