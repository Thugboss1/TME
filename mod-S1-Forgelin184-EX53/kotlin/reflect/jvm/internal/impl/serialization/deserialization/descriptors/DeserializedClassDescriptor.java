// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;

public final class DeserializedClassDescriptor extends AbstractClassDescriptor
{
    private final ClassId classId;
    private final Modality modality;
    private final Visibility visibility;
    private final ClassKind kind;
    @NotNull
    private final DeserializationContext c;
    private final MemberScopeImpl staticScope;
    private final DeserializedClassTypeConstructor typeConstructor;
    private final DeserializedClassMemberScope memberScope;
    private final EnumEntryClassDescriptors enumEntries;
    private final DeclarationDescriptor containingDeclaration;
    private final NullableLazyValue<ClassConstructorDescriptor> primaryConstructor;
    private final NotNullLazyValue<Collection<ClassConstructorDescriptor>> constructors;
    private final NullableLazyValue<ClassDescriptor> companionObjectDescriptor;
    private final NotNullLazyValue<Collection<ClassDescriptor>> sealedSubclasses;
    @NotNull
    private final ProtoContainer.Class thisAsProtoContainer;
    @NotNull
    private final Annotations annotations;
    @NotNull
    private final ProtoBuf.Class classProto;
    @NotNull
    private final BinaryVersion metadataVersion;
    private final SourceElement sourceElement;
    
    @NotNull
    public final DeserializationContext getC() {
        return this.c;
    }
    
    @NotNull
    public final ProtoContainer.Class getThisAsProtoContainer$deserialization() {
        return this.thisAsProtoContainer;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return this.containingDeclaration;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        return this.kind;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return this.modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        return this.visibility;
    }
    
    @Override
    public boolean isInner() {
        final Boolean value = Flags.IS_INNER.get(this.classProto.getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_INNER.get(classProto.flags)");
        return value;
    }
    
    @Override
    public boolean isData() {
        final Boolean value = Flags.IS_DATA.get(this.classProto.getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_DATA.get(classProto.flags)");
        return value;
    }
    
    @Override
    public boolean isInline() {
        final Boolean value = Flags.IS_INLINE_CLASS.get(this.classProto.getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_INLINE_CLASS.get(classProto.flags)");
        return value;
    }
    
    @Override
    public boolean isExpect() {
        final Boolean value = Flags.IS_EXPECT_CLASS.get(this.classProto.getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_EXPECT_CLASS.get(classProto.flags)");
        return value;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public boolean isExternal() {
        final Boolean value = Flags.IS_EXTERNAL_CLASS.get(this.classProto.getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_EXTERNAL_CLASS.get(classProto.flags)");
        return value;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        return this.memberScope;
    }
    
    @NotNull
    @Override
    public MemberScopeImpl getStaticScope() {
        return this.staticScope;
    }
    
    @Override
    public boolean isCompanionObject() {
        return Flags.CLASS_KIND.get(this.classProto.getFlags()) == ProtoBuf.Class.Kind.COMPANION_OBJECT;
    }
    
    private final ClassConstructorDescriptor computePrimaryConstructor() {
        if (this.kind.isSingleton()) {
            final ClassConstructorDescriptorImpl $this$apply = DescriptorFactory.createPrimaryConstructorForObject(this, SourceElement.NO_SOURCE);
            final int n = 0;
            $this$apply.setReturnType(this.getDefaultType());
            return $this$apply;
        }
        final List<ProtoBuf.Constructor> constructorList = this.classProto.getConstructorList();
        Intrinsics.checkExpressionValueIsNotNull(constructorList, "classProto.constructorList");
        final Iterable $this$firstOrNull$iv = constructorList;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object element$iv : $this$firstOrNull$iv) {
                final ProtoBuf.Constructor it = (ProtoBuf.Constructor)element$iv;
                final int n2 = 0;
                final Flags.BooleanFlagField is_SECONDARY = Flags.IS_SECONDARY;
                final ProtoBuf.Constructor value = it;
                Intrinsics.checkExpressionValueIsNotNull(value, "it");
                if (!is_SECONDARY.get(value.getFlags())) {
                    final Object o = element$iv;
                    final ProtoBuf.Constructor constructor = (ProtoBuf.Constructor)o;
                    ClassConstructorDescriptor loadConstructor;
                    if (constructor != null) {
                        final ProtoBuf.Constructor constructorProto = constructor;
                        final int n3 = 0;
                        loadConstructor = this.c.getMemberDeserializer().loadConstructor(constructorProto, true);
                    }
                    else {
                        loadConstructor = null;
                    }
                    return loadConstructor;
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.primaryConstructor.invoke();
    }
    
    private final Collection<ClassConstructorDescriptor> computeConstructors() {
        return (Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)CollectionsKt___CollectionsKt.plus((Collection<?>)this.computeSecondaryConstructors(), (Iterable<?>)CollectionsKt__CollectionsKt.listOfNotNull(this.getUnsubstitutedPrimaryConstructor())), (Iterable<?>)this.c.getComponents().getAdditionalClassPartsProvider().getConstructors(this));
    }
    
    private final List<ClassConstructorDescriptor> computeSecondaryConstructors() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.classProto:Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getConstructorList:()Ljava/util/List;
        //     7: dup            
        //     8: ldc             "classProto.constructorList"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_1        /* $this$filter$iv */
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$filter */
        //    19: aload_1         /* $this$filter$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: invokespecial   java/util/ArrayList.<init>:()V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$filterTo
        //    36: aload_3         /* $this$filterTo$iv$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          6
        //    44: aload           6
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            116
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          element$iv$iv
        //    63: aload           element$iv$iv
        //    65: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //    68: astore          it
        //    70: iconst_0       
        //    71: istore          $i$a$-filter-DeserializedClassDescriptor$computeSecondaryConstructors$1
        //    73: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_SECONDARY:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //    76: aload           it
        //    78: dup            
        //    79: ldc             "it"
        //    81: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    84: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getFlags:()I
        //    87: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //    90: dup            
        //    91: ldc_w           "Flags.IS_SECONDARY.get(it.flags)"
        //    94: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    97: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   100: ifeq            44
        //   103: aload           destination$iv$iv
        //   105: aload           element$iv$iv
        //   107: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   112: pop            
        //   113: goto            44
        //   116: aload           destination$iv$iv
        //   118: checkcast       Ljava/util/List;
        //   121: checkcast       Ljava/lang/Iterable;
        //   124: astore_1        /* $this$map$iv */
        //   125: iconst_0       
        //   126: istore_2        /* $i$f$map */
        //   127: aload_1         /* $this$map$iv */
        //   128: astore_3       
        //   129: new             Ljava/util/ArrayList;
        //   132: dup            
        //   133: aload_1         /* $this$map$iv */
        //   134: bipush          10
        //   136: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   139: invokespecial   java/util/ArrayList.<init>:(I)V
        //   142: checkcast       Ljava/util/Collection;
        //   145: astore          destination$iv$iv
        //   147: iconst_0       
        //   148: istore          $i$f$mapTo
        //   150: aload_3         /* $this$mapTo$iv$iv */
        //   151: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   156: astore          6
        //   158: aload           6
        //   160: invokeinterface java/util/Iterator.hasNext:()Z
        //   165: ifeq            225
        //   168: aload           6
        //   170: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   175: astore          item$iv$iv
        //   177: aload           destination$iv$iv
        //   179: aload           item$iv$iv
        //   181: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //   184: astore          8
        //   186: astore          10
        //   188: iconst_0       
        //   189: istore          $i$a$-map-DeserializedClassDescriptor$computeSecondaryConstructors$2
        //   191: aload_0         /* this */
        //   192: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   195: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
        //   198: aload           it
        //   200: dup            
        //   201: ldc             "it"
        //   203: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   206: iconst_0       
        //   207: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadConstructor:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;Z)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   210: astore          11
        //   212: aload           10
        //   214: aload           11
        //   216: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   221: pop            
        //   222: goto            158
        //   225: aload           destination$iv$iv
        //   227: checkcast       Ljava/util/List;
        //   230: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;>;
        //    StackMapTable: 00 04 FF 00 2C 00 07 07 00 02 00 00 00 07 01 27 00 07 00 ED 00 00 F9 00 47 FD 00 29 00 07 00 ED FF 00 42 00 05 00 00 00 00 07 01 27 00 00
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
    public Collection<ClassConstructorDescriptor> getConstructors() {
        return this.constructors.invoke();
    }
    
    private final ClassDescriptor computeCompanionObjectDescriptor() {
        if (!this.classProto.hasCompanionObjectName()) {
            return null;
        }
        final Name companionObjectName = NameResolverUtilKt.getName(this.c.getNameResolver(), this.classProto.getCompanionObjectName());
        ClassifierDescriptor contributedClassifier;
        if (!((contributedClassifier = this.memberScope.getContributedClassifier(companionObjectName, NoLookupLocation.FROM_DESERIALIZATION)) instanceof ClassDescriptor)) {
            contributedClassifier = null;
        }
        return (ClassDescriptor)contributedClassifier;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return this.companionObjectDescriptor.invoke();
    }
    
    public final boolean hasNestedClass$deserialization(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return this.memberScope.getClassNames$deserialization().contains(name);
    }
    
    private final Collection<ClassDescriptor> computeSubclassesForSealedClass() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.modality:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //     4: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Modality.SEALED:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //     7: if_acmpeq       17
        //    10: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    13: checkcast       Ljava/util/Collection;
        //    16: areturn        
        //    17: aload_0         /* this */
        //    18: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.classProto:Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getSealedSubclassFqNameList:()Ljava/util/List;
        //    24: astore_1        /* fqNames */
        //    25: aload_1         /* fqNames */
        //    26: dup            
        //    27: ldc_w           "fqNames"
        //    30: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore_2       
        //    37: iconst_0       
        //    38: istore_3       
        //    39: aload_2        
        //    40: invokeinterface java/util/Collection.isEmpty:()Z
        //    45: ifne            52
        //    48: iconst_1       
        //    49: goto            53
        //    52: iconst_0       
        //    53: ifeq            212
        //    56: aload_1         /* fqNames */
        //    57: checkcast       Ljava/lang/Iterable;
        //    60: astore_2        /* $this$mapNotNull$iv */
        //    61: iconst_0       
        //    62: istore_3        /* $i$f$mapNotNull */
        //    63: aload_2         /* $this$mapNotNull$iv */
        //    64: astore          4
        //    66: new             Ljava/util/ArrayList;
        //    69: dup            
        //    70: invokespecial   java/util/ArrayList.<init>:()V
        //    73: checkcast       Ljava/util/Collection;
        //    76: astore          destination$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$mapNotNullTo
        //    81: aload           $this$mapNotNullTo$iv$iv
        //    83: astore          $this$forEach$iv$iv$iv
        //    85: iconst_0       
        //    86: istore          $i$f$forEach
        //    88: aload           $this$forEach$iv$iv$iv
        //    90: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    95: astore          9
        //    97: aload           9
        //    99: invokeinterface java/util/Iterator.hasNext:()Z
        //   104: ifeq            202
        //   107: aload           9
        //   109: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   114: astore          element$iv$iv$iv
        //   116: aload           element$iv$iv$iv
        //   118: astore          element$iv$iv
        //   120: iconst_0       
        //   121: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   123: aload           element$iv$iv
        //   125: checkcast       Ljava/lang/Integer;
        //   128: astore          index
        //   130: iconst_0       
        //   131: istore          $i$a$-mapNotNull-DeserializedClassDescriptor$computeSubclassesForSealedClass$1
        //   133: aload_0         /* this */
        //   134: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   137: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   140: aload_0         /* this */
        //   141: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   144: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   147: aload           index
        //   149: dup            
        //   150: ldc_w           "index"
        //   153: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   156: invokevirtual   java/lang/Integer.intValue:()I
        //   159: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   162: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.deserializeClass:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   165: dup            
        //   166: ifnull          197
        //   169: astore          15
        //   171: iconst_0       
        //   172: istore          16
        //   174: iconst_0       
        //   175: istore          17
        //   177: aload           15
        //   179: astore          it$iv$iv
        //   181: iconst_0       
        //   182: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   184: aload           destination$iv$iv
        //   186: aload           it$iv$iv
        //   188: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   193: pop            
        //   194: goto            198
        //   197: pop            
        //   198: nop            
        //   199: goto            97
        //   202: nop            
        //   203: aload           destination$iv$iv
        //   205: checkcast       Ljava/util/List;
        //   208: checkcast       Ljava/util/Collection;
        //   211: areturn        
        //   212: aload_0         /* this */
        //   213: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   216: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.computeSealedSubclasses:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection;
        //   219: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;>;
        //    StackMapTable: 00 08 11 FC 00 22 07 01 51 40 01 FF 00 2B 00 0A 07 00 02 00 00 00 00 07 01 27 00 00 00 07 00 ED 00 00 F7 00 63 07 00 C6 00 FF 00 03 00 06 00 00 00 00 00 07 01 27 00 00 FF 00 09 00 01 07 00 02 00 00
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
    public Collection<ClassDescriptor> getSealedSubclasses() {
        return this.sealedSubclasses.invoke();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "deserialized class " + this.getName();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        return this.sourceElement;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.c.getTypeDeserializer().getOwnTypeParameters();
    }
    
    @NotNull
    public final ProtoBuf.Class getClassProto() {
        return this.classProto;
    }
    
    @NotNull
    public final BinaryVersion getMetadataVersion() {
        return this.metadataVersion;
    }
    
    public DeserializedClassDescriptor(@NotNull final DeserializationContext outerContext, @NotNull final ProtoBuf.Class classProto, @NotNull final NameResolver nameResolver, @NotNull final BinaryVersion metadataVersion, @NotNull final SourceElement sourceElement) {
        Intrinsics.checkParameterIsNotNull(outerContext, "outerContext");
        Intrinsics.checkParameterIsNotNull(classProto, "classProto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        Intrinsics.checkParameterIsNotNull(sourceElement, "sourceElement");
        super(outerContext.getStorageManager(), NameResolverUtilKt.getClassId(nameResolver, classProto.getFqName()).getShortClassName());
        this.classProto = classProto;
        this.metadataVersion = metadataVersion;
        this.sourceElement = sourceElement;
        this.classId = NameResolverUtilKt.getClassId(nameResolver, this.classProto.getFqName());
        this.modality = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(this.classProto.getFlags()));
        this.visibility = ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(this.classProto.getFlags()));
        this.kind = ProtoEnumFlags.INSTANCE.classKind(Flags.CLASS_KIND.get(this.classProto.getFlags()));
        final DeclarationDescriptor descriptor = this;
        final List<ProtoBuf.TypeParameter> typeParameterList = this.classProto.getTypeParameterList();
        Intrinsics.checkExpressionValueIsNotNull(typeParameterList, "classProto.typeParameterList");
        final ProtoBuf.TypeTable typeTable = this.classProto.getTypeTable();
        Intrinsics.checkExpressionValueIsNotNull(typeTable, "classProto.typeTable");
        final TypeTable typeTable2 = new TypeTable(typeTable);
        final VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
        final ProtoBuf.VersionRequirementTable versionRequirementTable = this.classProto.getVersionRequirementTable();
        Intrinsics.checkExpressionValueIsNotNull(versionRequirementTable, "classProto.versionRequirementTable");
        this.c = outerContext.childContext(descriptor, typeParameterList, nameResolver, typeTable2, companion.create(versionRequirementTable), this.metadataVersion);
        this.staticScope = ((this.kind == ClassKind.ENUM_CLASS) ? new StaticScopeForKotlinEnum(this.c.getStorageManager(), this) : ((MemberScopeImpl)MemberScope.Empty.INSTANCE));
        this.typeConstructor = new DeserializedClassTypeConstructor();
        this.memberScope = new DeserializedClassMemberScope();
        this.enumEntries = ((this.kind == ClassKind.ENUM_CLASS) ? new EnumEntryClassDescriptors() : null);
        this.containingDeclaration = outerContext.getContainingDeclaration();
        this.primaryConstructor = this.c.getStorageManager().createNullableLazyValue((Function0<? extends ClassConstructorDescriptor>)new DeserializedClassDescriptor$primaryConstructor.DeserializedClassDescriptor$primaryConstructor$1(this));
        this.constructors = this.c.getStorageManager().createLazyValue((Function0<? extends Collection<ClassConstructorDescriptor>>)new DeserializedClassDescriptor$constructors.DeserializedClassDescriptor$constructors$1(this));
        this.companionObjectDescriptor = this.c.getStorageManager().createNullableLazyValue((Function0<? extends ClassDescriptor>)new DeserializedClassDescriptor$companionObjectDescriptor.DeserializedClassDescriptor$companionObjectDescriptor$1(this));
        this.sealedSubclasses = this.c.getStorageManager().createLazyValue((Function0<? extends Collection<ClassDescriptor>>)new DeserializedClassDescriptor$sealedSubclasses.DeserializedClassDescriptor$sealedSubclasses$1(this));
        final ProtoBuf.Class classProto2 = this.classProto;
        final NameResolver nameResolver2 = this.c.getNameResolver();
        final TypeTable typeTable3 = this.c.getTypeTable();
        final SourceElement sourceElement2 = this.sourceElement;
        DeclarationDescriptor containingDeclaration;
        if (!((containingDeclaration = this.containingDeclaration) instanceof DeserializedClassDescriptor)) {
            containingDeclaration = null;
        }
        final DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor)containingDeclaration;
        this.thisAsProtoContainer = new ProtoContainer.Class(classProto2, nameResolver2, typeTable3, sourceElement2, (deserializedClassDescriptor != null) ? deserializedClassDescriptor.thisAsProtoContainer : null);
        this.annotations = (Flags.HAS_ANNOTATIONS.get(this.classProto.getFlags()) ? new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0<? extends List<? extends AnnotationDescriptor>>)new DeserializedClassDescriptor$annotations.DeserializedClassDescriptor$annotations$1(this)) : Annotations.Companion.getEMPTY());
    }
    
    public static final /* synthetic */ EnumEntryClassDescriptors access$getEnumEntries$p(final DeserializedClassDescriptor $this) {
        return $this.enumEntries;
    }
    
    public static final /* synthetic */ ClassId access$getClassId$p(final DeserializedClassDescriptor $this) {
        return $this.classId;
    }
    
    private final class DeserializedClassTypeConstructor extends AbstractClassTypeConstructor
    {
        private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
        
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //     7: aload_0         /* this */
            //     8: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
            //    17: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.supertypes:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
            //    20: checkcast       Ljava/lang/Iterable;
            //    23: astore_2        /* $this$map$iv */
            //    24: iconst_0       
            //    25: istore_3        /* $i$f$map */
            //    26: aload_2         /* $this$map$iv */
            //    27: astore          4
            //    29: new             Ljava/util/ArrayList;
            //    32: dup            
            //    33: aload_2         /* $this$map$iv */
            //    34: bipush          10
            //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    39: invokespecial   java/util/ArrayList.<init>:(I)V
            //    42: checkcast       Ljava/util/Collection;
            //    45: astore          destination$iv$iv
            //    47: iconst_0       
            //    48: istore          $i$f$mapTo
            //    50: aload           $this$mapTo$iv$iv
            //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    57: astore          7
            //    59: aload           7
            //    61: invokeinterface java/util/Iterator.hasNext:()Z
            //    66: ifeq            122
            //    69: aload           7
            //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    76: astore          item$iv$iv
            //    78: aload           destination$iv$iv
            //    80: aload           item$iv$iv
            //    82: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
            //    85: astore          9
            //    87: astore          21
            //    89: iconst_0       
            //    90: istore          $i$a$-map-DeserializedClassDescriptor$DeserializedClassTypeConstructor$computeSupertypes$result$1
            //    92: aload_0         /* this */
            //    93: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    96: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    99: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
            //   102: aload           supertypeProto
            //   104: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   107: astore          22
            //   109: aload           21
            //   111: aload           22
            //   113: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   118: pop            
            //   119: goto            59
            //   122: aload           destination$iv$iv
            //   124: checkcast       Ljava/util/List;
            //   127: checkcast       Ljava/util/Collection;
            //   130: aload_0         /* this */
            //   131: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   134: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   137: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   140: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getAdditionalClassPartsProvider:()Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;
            //   143: aload_0         /* this */
            //   144: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   147: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   150: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider.getSupertypes:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection;
            //   155: checkcast       Ljava/lang/Iterable;
            //   158: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
            //   161: astore_1        /* result */
            //   162: aload_1         /* result */
            //   163: checkcast       Ljava/lang/Iterable;
            //   166: astore_3        /* $this$mapNotNull$iv */
            //   167: iconst_0       
            //   168: istore          $i$f$mapNotNull
            //   170: aload_3         /* $this$mapNotNull$iv */
            //   171: astore          5
            //   173: new             Ljava/util/ArrayList;
            //   176: dup            
            //   177: invokespecial   java/util/ArrayList.<init>:()V
            //   180: checkcast       Ljava/util/Collection;
            //   183: astore          destination$iv$iv
            //   185: iconst_0       
            //   186: istore          $i$f$mapNotNullTo
            //   188: aload           $this$mapNotNullTo$iv$iv
            //   190: astore          $this$forEach$iv$iv$iv
            //   192: iconst_0       
            //   193: istore          $i$f$forEach
            //   195: aload           $this$forEach$iv$iv$iv
            //   197: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   202: astore          10
            //   204: aload           10
            //   206: invokeinterface java/util/Iterator.hasNext:()Z
            //   211: ifeq            299
            //   214: aload           10
            //   216: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   221: astore          element$iv$iv$iv
            //   223: aload           element$iv$iv$iv
            //   225: astore          element$iv$iv
            //   227: iconst_0       
            //   228: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   230: aload           element$iv$iv
            //   232: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   235: astore          supertype
            //   237: iconst_0       
            //   238: istore          $i$a$-mapNotNull-DeserializedClassDescriptor$DeserializedClassTypeConstructor$computeSupertypes$unresolved$1
            //   240: aload           supertype
            //   242: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   245: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   250: dup            
            //   251: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   254: ifne            259
            //   257: pop            
            //   258: aconst_null    
            //   259: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   262: dup            
            //   263: ifnull          294
            //   266: astore          16
            //   268: iconst_0       
            //   269: istore          17
            //   271: iconst_0       
            //   272: istore          18
            //   274: aload           16
            //   276: astore          it$iv$iv
            //   278: iconst_0       
            //   279: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   281: aload           destination$iv$iv
            //   283: aload           it$iv$iv
            //   285: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   290: pop            
            //   291: goto            295
            //   294: pop            
            //   295: nop            
            //   296: goto            204
            //   299: nop            
            //   300: aload           destination$iv$iv
            //   302: checkcast       Ljava/util/List;
            //   305: astore_2        /* unresolved */
            //   306: aload_2         /* unresolved */
            //   307: checkcast       Ljava/util/Collection;
            //   310: astore_3       
            //   311: iconst_0       
            //   312: istore          4
            //   314: aload_3        
            //   315: invokeinterface java/util/Collection.isEmpty:()Z
            //   320: ifne            327
            //   323: iconst_1       
            //   324: goto            328
            //   327: iconst_0       
            //   328: ifeq            500
            //   331: aload_0         /* this */
            //   332: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   335: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   338: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   341: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getErrorReporter:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
            //   344: aload_0         /* this */
            //   345: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   348: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   351: aload_2         /* unresolved */
            //   352: checkcast       Ljava/lang/Iterable;
            //   355: astore_3       
            //   356: astore          22
            //   358: astore          21
            //   360: iconst_0       
            //   361: istore          $i$f$map
            //   363: aload_3         /* $this$map$iv */
            //   364: astore          5
            //   366: new             Ljava/util/ArrayList;
            //   369: dup            
            //   370: aload_3         /* $this$map$iv */
            //   371: bipush          10
            //   373: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   376: invokespecial   java/util/ArrayList.<init>:(I)V
            //   379: checkcast       Ljava/util/Collection;
            //   382: astore          destination$iv$iv
            //   384: iconst_0       
            //   385: istore          $i$f$mapTo
            //   387: aload           $this$mapTo$iv$iv
            //   389: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   394: astore          8
            //   396: aload           8
            //   398: invokeinterface java/util/Iterator.hasNext:()Z
            //   403: ifeq            482
            //   406: aload           8
            //   408: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   413: astore          item$iv$iv
            //   415: aload           destination$iv$iv
            //   417: aload           item$iv$iv
            //   419: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   422: astore          10
            //   424: astore          23
            //   426: iconst_0       
            //   427: istore          $i$a$-map-DeserializedClassDescriptor$DeserializedClassTypeConstructor$computeSupertypes$1
            //   429: aload           it
            //   431: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   434: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getClassId:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   437: dup            
            //   438: ifnull          458
            //   441: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   444: dup            
            //   445: ifnull          458
            //   448: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
            //   451: dup            
            //   452: ifnull          458
            //   455: goto            467
            //   458: pop            
            //   459: aload           it
            //   461: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   464: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
            //   467: astore          24
            //   469: aload           23
            //   471: aload           24
            //   473: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   478: pop            
            //   479: goto            396
            //   482: aload           destination$iv$iv
            //   484: checkcast       Ljava/util/List;
            //   487: astore          23
            //   489: aload           21
            //   491: aload           22
            //   493: aload           23
            //   495: invokeinterface kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.reportIncompleteHierarchy:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)V
            //   500: aload_1         /* result */
            //   501: checkcast       Ljava/lang/Iterable;
            //   504: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   507: checkcast       Ljava/util/Collection;
            //   510: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 0E FF 00 3B 00 08 07 00 02 00 00 00 00 07 00 38 00 07 00 3E 00 00 F9 00 3E FF 00 51 00 0B 07 00 02 07 00 58 00 00 00 00 07 00 38 00 00 00 07 00 3E 00 00 76 07 00 81 62 07 00 7F 00 FF 00 03 00 07 07 00 02 07 00 58 00 00 00 00 07 00 38 00 00 FF 00 1B 00 03 07 00 02 07 00 58 07 00 58 00 00 40 01 FF 00 43 00 17 00 07 00 58 00 00 00 00 07 00 38 00 07 00 3E 00 00 00 00 00 00 00 00 00 00 00 00 07 00 8A 07 00 64 00 00 FF 00 3D 00 18 00 07 00 58 00 00 00 00 07 00 38 00 07 00 3E 00 07 00 7F 00 00 00 00 00 00 00 00 00 00 07 00 8A 07 00 64 07 00 38 00 01 07 00 9E FF 00 08 00 18 00 07 00 58 00 00 00 00 07 00 38 00 07 00 3E 00 00 00 00 00 00 00 00 00 00 00 00 07 00 8A 07 00 64 07 00 38 00 01 07 00 A7 FF 00 0E 00 17 00 07 00 58 00 00 00 00 07 00 38 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 8A 07 00 64 00 00 FF 00 11 00 02 00 07 00 58 00 00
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
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            return this.parameters.invoke();
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public DeserializedClassDescriptor getDeclarationDescriptor() {
            return DeserializedClassDescriptor.this;
        }
        
        @NotNull
        @Override
        public String toString() {
            final String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "name.toString()");
            return string;
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return SupertypeLoopChecker.EMPTY.INSTANCE;
        }
        
        public DeserializedClassTypeConstructor() {
            super(DeserializedClassDescriptor.this.getC().getStorageManager());
            this.parameters = DeserializedClassDescriptor.this.getC().getStorageManager().createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)new DeserializedClassDescriptor$DeserializedClassTypeConstructor$parameters.DeserializedClassDescriptor$DeserializedClassTypeConstructor$parameters$1(this));
        }
    }
    
    private final class DeserializedClassMemberScope extends DeserializedMemberScope
    {
        private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
        final /* synthetic */ DeserializedClassDescriptor this$0;
        
        private final DeserializedClassDescriptor getClassDescriptor() {
            return this.this$0;
        }
        
        @NotNull
        @Override
        public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
            Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
            return this.allDescriptors.invoke();
        }
        
        @NotNull
        @Override
        public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(location, "location");
            this.recordLookup(name, location);
            return super.getContributedFunctions(name, location);
        }
        
        @NotNull
        @Override
        public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(location, "location");
            this.recordLookup(name, location);
            return super.getContributedVariables(name, location);
        }
        
        @Override
        protected void computeNonDeclaredFunctions(@NotNull final Name name, @NotNull final Collection<SimpleFunctionDescriptor> functions) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(functions, "functions");
            final ArrayList fromSupertypes = new ArrayList();
            for (final KotlinType supertype : this.getClassDescriptor().getTypeConstructor().getSupertypes()) {
                fromSupertypes.addAll(supertype.getMemberScope().getContributedFunctions(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            CollectionsKt__MutableCollectionsKt.retainAll((Iterable<?>)functions, (Function1<? super Object, Boolean>)new DeserializedClassDescriptor$DeserializedClassMemberScope$computeNonDeclaredFunctions.DeserializedClassDescriptor$DeserializedClassMemberScope$computeNonDeclaredFunctions$1(this));
            functions.addAll((Collection<?>)this.getC().getComponents().getAdditionalClassPartsProvider().getFunctions(name, this.this$0));
            this.generateFakeOverrides(name, fromSupertypes, (Collection<CallableMemberDescriptor>)functions);
        }
        
        @Override
        protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final Collection<PropertyDescriptor> descriptors) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
            final ArrayList fromSupertypes = new ArrayList();
            for (final KotlinType supertype : this.getClassDescriptor().getTypeConstructor().getSupertypes()) {
                fromSupertypes.addAll(supertype.getMemberScope().getContributedVariables(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            this.generateFakeOverrides(name, fromSupertypes, (Collection<CallableMemberDescriptor>)descriptors);
        }
        
        private final <D extends CallableMemberDescriptor> void generateFakeOverrides(final Name name, final Collection<? extends D> fromSupertypes, final Collection<D> result) {
            final ArrayList fromCurrent = new ArrayList((Collection<? extends E>)result);
            OverridingUtil.generateOverridesInFunctionGroup(name, fromSupertypes, fromCurrent, this.getClassDescriptor(), (OverridingStrategy)new DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides.DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides$1((Collection)result));
        }
        
        @NotNull
        @Override
        protected Set<Name> getNonDeclaredFunctionNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getClassDescriptor:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.access$getTypeConstructor$p:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor;
            //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.getSupertypes:()Ljava/util/List;
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore_1       
            //    14: new             Ljava/util/LinkedHashSet;
            //    17: dup            
            //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    21: checkcast       Ljava/util/Collection;
            //    24: astore_2        /* destination$iv */
            //    25: iconst_0       
            //    26: istore_3        /* $i$f$flatMapTo */
            //    27: aload_1         /* $this$flatMapTo$iv */
            //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    33: astore          4
            //    35: aload           4
            //    37: invokeinterface java/util/Iterator.hasNext:()Z
            //    42: ifeq            89
            //    45: aload           4
            //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    52: astore          element$iv
            //    54: aload           element$iv
            //    56: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    59: astore          it
            //    61: iconst_0       
            //    62: istore          $i$a$-flatMapTo-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredFunctionNames$1
            //    64: aload           it
            //    66: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    69: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
            //    74: checkcast       Ljava/lang/Iterable;
            //    77: astore          list$iv
            //    79: aload_2         /* destination$iv */
            //    80: aload           list$iv
            //    82: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    85: pop            
            //    86: goto            35
            //    89: aload_2         /* destination$iv */
            //    90: astore_1        /* $this$flatMapTo$iv */
            //    91: iconst_0       
            //    92: istore_2       
            //    93: iconst_0       
            //    94: istore_3       
            //    95: aload_1        
            //    96: checkcast       Ljava/util/LinkedHashSet;
            //    99: astore          $this$apply
            //   101: iconst_0       
            //   102: istore          $i$a$-apply-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredFunctionNames$2
            //   104: aload           $this$apply
            //   106: aload_0         /* this */
            //   107: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   110: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   113: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getAdditionalClassPartsProvider:()Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;
            //   116: aload_0         /* this */
            //   117: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   120: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   123: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider.getFunctionsNames:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection;
            //   128: invokevirtual   java/util/LinkedHashSet.addAll:(Ljava/util/Collection;)Z
            //   131: pop            
            //   132: aload_1        
            //   133: checkcast       Ljava/util/Set;
            //   136: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 02 FF 00 23 00 05 07 00 02 00 07 00 30 00 07 00 5F 00 00 F9 00 35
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
        @Override
        protected Set<Name> getNonDeclaredVariableNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getClassDescriptor:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.access$getTypeConstructor$p:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor;
            //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.getSupertypes:()Ljava/util/List;
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore_1       
            //    14: new             Ljava/util/LinkedHashSet;
            //    17: dup            
            //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    21: checkcast       Ljava/util/Collection;
            //    24: astore_2        /* destination$iv */
            //    25: iconst_0       
            //    26: istore_3        /* $i$f$flatMapTo */
            //    27: aload_1         /* $this$flatMapTo$iv */
            //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    33: astore          4
            //    35: aload           4
            //    37: invokeinterface java/util/Iterator.hasNext:()Z
            //    42: ifeq            89
            //    45: aload           4
            //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    52: astore          element$iv
            //    54: aload           element$iv
            //    56: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    59: astore          it
            //    61: iconst_0       
            //    62: istore          $i$a$-flatMapTo-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredVariableNames$1
            //    64: aload           it
            //    66: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    69: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getVariableNames:()Ljava/util/Set;
            //    74: checkcast       Ljava/lang/Iterable;
            //    77: astore          list$iv
            //    79: aload_2         /* destination$iv */
            //    80: aload           list$iv
            //    82: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    85: pop            
            //    86: goto            35
            //    89: aload_2         /* destination$iv */
            //    90: checkcast       Ljava/util/Set;
            //    93: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 02 FF 00 23 00 05 00 00 07 00 30 00 07 00 5F 00 00 F9 00 35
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
        
        @Nullable
        @Override
        public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(location, "location");
            this.recordLookup(name, location);
            final EnumEntryClassDescriptors access$getEnumEntries$p = DeserializedClassDescriptor.access$getEnumEntries$p(this.getClassDescriptor());
            if (access$getEnumEntries$p != null) {
                final ClassDescriptor enumEntry = access$getEnumEntries$p.findEnumEntry(name);
                if (enumEntry != null) {
                    final ClassDescriptor it = enumEntry;
                    final int n = 0;
                    return it;
                }
            }
            return super.getContributedClassifier(name, location);
        }
        
        @NotNull
        @Override
        protected ClassId createClassId(@NotNull final Name name) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            final ClassId nestedClassId = DeserializedClassDescriptor.access$getClassId$p(this.this$0).createNestedClassId(name);
            Intrinsics.checkExpressionValueIsNotNull(nestedClassId, "classId.createNestedClassId(name)");
            return nestedClassId;
        }
        
        @Override
        protected void addEnumEntryDescriptors(@NotNull final Collection<DeclarationDescriptor> result, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
            final EnumEntryClassDescriptors access$getEnumEntries$p = DeserializedClassDescriptor.access$getEnumEntries$p(this.getClassDescriptor());
            Collection<ClassDescriptor> collection;
            if ((collection = ((access$getEnumEntries$p != null) ? access$getEnumEntries$p.all() : null)) == null) {
                collection = (Collection)CollectionsKt__CollectionsKt.emptyList();
            }
            result.addAll(collection);
        }
        
        @Override
        public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(location, "location");
            UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.getClassDescriptor(), name);
        }
        
        public DeserializedClassMemberScope(final DeserializedClassDescriptor $outer) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* $outer */
            //     2: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     5: aload_0         /* this */
            //     6: aload_1         /* $outer */
            //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    10: aload_1         /* $outer */
            //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFunctionList:()Ljava/util/List;
            //    17: dup            
            //    18: ldc_w           "classProto.functionList"
            //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    24: checkcast       Ljava/util/Collection;
            //    27: aload_1         /* $outer */
            //    28: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getPropertyList:()Ljava/util/List;
            //    34: dup            
            //    35: ldc_w           "classProto.propertyList"
            //    38: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    41: checkcast       Ljava/util/Collection;
            //    44: aload_1         /* $outer */
            //    45: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    48: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getTypeAliasList:()Ljava/util/List;
            //    51: dup            
            //    52: ldc_w           "classProto.typeAliasList"
            //    55: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    58: checkcast       Ljava/util/Collection;
            //    61: aload_1         /* $outer */
            //    62: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getNestedClassNameList:()Ljava/util/List;
            //    68: dup            
            //    69: ldc_w           "classProto.nestedClassNameList"
            //    72: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    75: checkcast       Ljava/lang/Iterable;
            //    78: astore_2       
            //    79: aload_1         /* $outer */
            //    80: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    83: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //    86: astore_3       
            //    87: astore          16
            //    89: astore          15
            //    91: astore          14
            //    93: astore          13
            //    95: astore          12
            //    97: iconst_0       
            //    98: istore          $i$f$map
            //   100: aload_2         /* $this$map$iv */
            //   101: astore          5
            //   103: new             Ljava/util/ArrayList;
            //   106: dup            
            //   107: aload_2         /* $this$map$iv */
            //   108: bipush          10
            //   110: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   113: invokespecial   java/util/ArrayList.<init>:(I)V
            //   116: checkcast       Ljava/util/Collection;
            //   119: astore          destination$iv$iv
            //   121: iconst_0       
            //   122: istore          $i$f$mapTo
            //   124: aload           $this$mapTo$iv$iv
            //   126: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   131: astore          8
            //   133: aload           8
            //   135: invokeinterface java/util/Iterator.hasNext:()Z
            //   140: ifeq            190
            //   143: aload           8
            //   145: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   150: astore          item$iv$iv
            //   152: aload           destination$iv$iv
            //   154: aload           item$iv$iv
            //   156: checkcast       Ljava/lang/Number;
            //   159: invokevirtual   java/lang/Number.intValue:()I
            //   162: istore          10
            //   164: astore          17
            //   166: iconst_0       
            //   167: istore          $i$a$-unknown-DeserializedClassDescriptor$DeserializedClassMemberScope$1
            //   169: aload_3        
            //   170: iload           p1
            //   172: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   175: astore          18
            //   177: aload           17
            //   179: aload           18
            //   181: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   186: pop            
            //   187: goto            133
            //   190: aload           destination$iv$iv
            //   192: checkcast       Ljava/util/List;
            //   195: astore          17
            //   197: aload           12
            //   199: aload           13
            //   201: aload           14
            //   203: aload           15
            //   205: aload           16
            //   207: aload           17
            //   209: astore_2       
            //   210: astore          16
            //   212: astore          15
            //   214: astore          14
            //   216: astore          13
            //   218: astore          12
            //   220: iconst_0       
            //   221: istore_3       
            //   222: iconst_0       
            //   223: istore          4
            //   225: aload_2        
            //   226: astore          it
            //   228: iconst_0       
            //   229: istore          $i$a$-let-DeserializedClassDescriptor$DeserializedClassMemberScope$2
            //   231: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$2$1;
            //   234: dup            
            //   235: aload           it
            //   237: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$2$1.<init>:(Ljava/util/List;)V
            //   240: checkcast       Lkotlin/jvm/functions/Function0;
            //   243: astore          17
            //   245: aload           12
            //   247: aload           13
            //   249: aload           14
            //   251: aload           15
            //   253: aload           16
            //   255: aload           17
            //   257: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/jvm/functions/Function0;)V
            //   260: aload_0         /* this */
            //   261: aload_0         /* this */
            //   262: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   265: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   268: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$allDescriptors$1;
            //   271: dup            
            //   272: aload_0         /* this */
            //   273: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$allDescriptors$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope;)V
            //   276: checkcast       Lkotlin/jvm/functions/Function0;
            //   279: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   284: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.allDescriptors:Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   287: return         
            //    Signature:
            //  ()V
            //    StackMapTable: 00 02 FF 00 85 00 11 06 00 00 07 01 4B 00 00 07 00 30 00 07 00 5F 00 00 00 06 07 00 8E 07 00 30 07 00 30 07 00 30 00 00 FF 00 38 00 11 06 00 00 00 00 00 07 00 30 00 00 00 00 00 06 07 00 8E 07 00 30 07 00 30 07 00 30 00 00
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    }
    
    private final class EnumEntryClassDescriptors
    {
        private final Map<Name, ProtoBuf.EnumEntry> enumEntryProtos;
        private final MemoizedFunctionToNullable<Name, ClassDescriptor> enumEntryByName;
        private final NotNullLazyValue<Set<Name>> enumMemberNames;
        
        @Nullable
        public final ClassDescriptor findEnumEntry(@NotNull final Name name) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            return this.enumEntryByName.invoke(name);
        }
        
        private final Set<Name> computeEnumMemberNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: dup            
            //     4: invokespecial   java/util/HashSet.<init>:()V
            //     7: astore_1        /* result */
            //     8: aload_0         /* this */
            //     9: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    12: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    15: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
            //    20: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    25: astore_3       
            //    26: aload_3        
            //    27: invokeinterface java/util/Iterator.hasNext:()Z
            //    32: ifeq            119
            //    35: aload_3        
            //    36: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    41: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    44: astore_2        /* supertype */
            //    45: aload_2         /* supertype */
            //    46: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    49: aconst_null    
            //    50: aconst_null    
            //    51: iconst_3       
            //    52: aconst_null    
            //    53: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
            //    56: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    61: astore          5
            //    63: aload           5
            //    65: invokeinterface java/util/Iterator.hasNext:()Z
            //    70: ifeq            116
            //    73: aload           5
            //    75: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    83: astore          descriptor
            //    85: aload           descriptor
            //    87: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
            //    90: ifne            101
            //    93: aload           descriptor
            //    95: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //    98: ifeq            113
            //   101: aload_1         /* result */
            //   102: aload           descriptor
            //   104: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   109: invokevirtual   java/util/HashSet.add:(Ljava/lang/Object;)Z
            //   112: pop            
            //   113: goto            63
            //   116: goto            26
            //   119: aload_0         /* this */
            //   120: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   123: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //   126: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFunctionList:()Ljava/util/List;
            //   129: dup            
            //   130: ldc             "classProto.functionList"
            //   132: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   135: checkcast       Ljava/lang/Iterable;
            //   138: astore_2        /* $this$mapTo$iv */
            //   139: iconst_0       
            //   140: istore_3        /* $i$f$mapTo */
            //   141: aload_2         /* $this$mapTo$iv */
            //   142: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   147: astore          4
            //   149: aload           4
            //   151: invokeinterface java/util/Iterator.hasNext:()Z
            //   156: ifeq            223
            //   159: aload           4
            //   161: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   166: astore          item$iv
            //   168: aload_1         /* result */
            //   169: checkcast       Ljava/util/Collection;
            //   172: aload           item$iv
            //   174: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //   177: astore          6
            //   179: astore          8
            //   181: iconst_0       
            //   182: istore          $i$a$-mapTo-DeserializedClassDescriptor$EnumEntryClassDescriptors$computeEnumMemberNames$1
            //   184: aload_0         /* this */
            //   185: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   188: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   194: aload           it
            //   196: dup            
            //   197: ldc             "it"
            //   199: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   202: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
            //   205: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   208: astore          9
            //   210: aload           8
            //   212: aload           9
            //   214: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   219: pop            
            //   220: goto            149
            //   223: aload_1         /* result */
            //   224: checkcast       Ljava/util/Collection;
            //   227: checkcast       Ljava/util/Set;
            //   230: aload_0         /* this */
            //   231: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   234: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //   237: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getPropertyList:()Ljava/util/List;
            //   240: dup            
            //   241: ldc             "classProto.propertyList"
            //   243: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   246: checkcast       Ljava/lang/Iterable;
            //   249: astore_2       
            //   250: astore          8
            //   252: iconst_0       
            //   253: istore_3        /* $i$f$mapTo */
            //   254: aload_2         /* $this$mapTo$iv */
            //   255: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   260: astore          4
            //   262: aload           4
            //   264: invokeinterface java/util/Iterator.hasNext:()Z
            //   269: ifeq            336
            //   272: aload           4
            //   274: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   279: astore          item$iv
            //   281: aload_1         /* result */
            //   282: checkcast       Ljava/util/Collection;
            //   285: aload           item$iv
            //   287: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   290: astore          6
            //   292: astore          9
            //   294: iconst_0       
            //   295: istore          $i$a$-mapTo-DeserializedClassDescriptor$EnumEntryClassDescriptors$computeEnumMemberNames$2
            //   297: aload_0         /* this */
            //   298: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   301: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   304: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   307: aload           it
            //   309: dup            
            //   310: ldc             "it"
            //   312: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   315: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getName:()I
            //   318: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   321: astore          10
            //   323: aload           9
            //   325: aload           10
            //   327: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   332: pop            
            //   333: goto            262
            //   336: aload_1         /* result */
            //   337: checkcast       Ljava/util/Collection;
            //   340: astore          9
            //   342: aload           8
            //   344: aload           9
            //   346: checkcast       Ljava/lang/Iterable;
            //   349: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
            //   352: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 0A FE 00 1A 07 00 34 00 07 00 4C FD 00 24 00 07 00 4C FF 00 25 00 06 07 00 02 07 00 34 00 07 00 4C 07 00 62 07 00 4C 00 00 FF 00 0B 00 06 07 00 02 07 00 34 00 07 00 4C 00 07 00 4C 00 00 F9 00 02 F9 00 02 FE 00 1D 00 00 07 00 4C F8 00 49 FF 00 26 00 09 07 00 02 07 00 34 00 00 07 00 4C 00 00 00 07 00 99 00 00 FF 00 49 00 09 00 07 00 34 00 00 00 00 00 00 07 00 99 00 00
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
        public final Collection<ClassDescriptor> all() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumEntryProtos:Ljava/util/Map;
            //     4: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
            //     9: checkcast       Ljava/lang/Iterable;
            //    12: astore_1        /* $this$mapNotNull$iv */
            //    13: iconst_0       
            //    14: istore_2        /* $i$f$mapNotNull */
            //    15: aload_1         /* $this$mapNotNull$iv */
            //    16: astore_3       
            //    17: new             Ljava/util/ArrayList;
            //    20: dup            
            //    21: invokespecial   java/util/ArrayList.<init>:()V
            //    24: checkcast       Ljava/util/Collection;
            //    27: astore          destination$iv$iv
            //    29: iconst_0       
            //    30: istore          $i$f$mapNotNullTo
            //    32: aload_3         /* $this$mapNotNullTo$iv$iv */
            //    33: astore          $this$forEach$iv$iv$iv
            //    35: iconst_0       
            //    36: istore          $i$f$forEach
            //    38: aload           $this$forEach$iv$iv$iv
            //    40: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    45: astore          8
            //    47: aload           8
            //    49: invokeinterface java/util/Iterator.hasNext:()Z
            //    54: ifeq            126
            //    57: aload           8
            //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    64: astore          element$iv$iv$iv
            //    66: aload           element$iv$iv$iv
            //    68: astore          element$iv$iv
            //    70: iconst_0       
            //    71: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //    73: aload           element$iv$iv
            //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
            //    78: astore          name
            //    80: iconst_0       
            //    81: istore          $i$a$-mapNotNull-DeserializedClassDescriptor$EnumEntryClassDescriptors$all$1
            //    83: aload_0         /* this */
            //    84: aload           name
            //    86: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.findEnumEntry:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    89: dup            
            //    90: ifnull          121
            //    93: astore          14
            //    95: iconst_0       
            //    96: istore          15
            //    98: iconst_0       
            //    99: istore          16
            //   101: aload           14
            //   103: astore          it$iv$iv
            //   105: iconst_0       
            //   106: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   108: aload           destination$iv$iv
            //   110: aload           it$iv$iv
            //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   117: pop            
            //   118: goto            122
            //   121: pop            
            //   122: nop            
            //   123: goto            47
            //   126: nop            
            //   127: aload           destination$iv$iv
            //   129: checkcast       Ljava/util/List;
            //   132: checkcast       Ljava/util/Collection;
            //   135: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;>;
            //    StackMapTable: 00 04 FF 00 2F 00 09 07 00 02 00 00 00 07 00 46 00 00 00 07 00 4C 00 00 F7 00 49 07 00 2D 00 FF 00 03 00 05 00 00 00 00 07 00 46 00 00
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
        
        public EnumEntryClassDescriptors(final DeserializedClassDescriptor $outer) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* $outer */
            //     2: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     5: aload_0         /* this */
            //     6: invokespecial   java/lang/Object.<init>:()V
            //     9: aload_0         /* this */
            //    10: aload_1         /* $outer */
            //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getEnumEntryList:()Ljava/util/List;
            //    17: dup            
            //    18: ldc             "classProto.enumEntryList"
            //    20: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    23: checkcast       Ljava/lang/Iterable;
            //    26: astore_2       
            //    27: astore          12
            //    29: iconst_0       
            //    30: istore_3        /* $i$f$associateBy */
            //    31: aload_2         /* $this$associateBy$iv */
            //    32: bipush          10
            //    34: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    37: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
            //    40: bipush          16
            //    42: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
            //    45: istore          capacity$iv
            //    47: aload_2         /* $this$associateBy$iv */
            //    48: astore          5
            //    50: new             Ljava/util/LinkedHashMap;
            //    53: dup            
            //    54: iload           capacity$iv
            //    56: invokespecial   java/util/LinkedHashMap.<init>:(I)V
            //    59: checkcast       Ljava/util/Map;
            //    62: astore          destination$iv$iv
            //    64: iconst_0       
            //    65: istore          $i$f$associateByTo
            //    67: aload           $this$associateByTo$iv$iv
            //    69: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    74: astore          8
            //    76: aload           8
            //    78: invokeinterface java/util/Iterator.hasNext:()Z
            //    83: ifeq            150
            //    86: aload           8
            //    88: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    93: astore          element$iv$iv
            //    95: aload           destination$iv$iv
            //    97: aload           element$iv$iv
            //    99: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry;
            //   102: astore          10
            //   104: astore          13
            //   106: iconst_0       
            //   107: istore          $i$a$-associateBy-DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryProtos$1
            //   109: aload_0         /* this */
            //   110: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   113: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   116: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   119: aload           it
            //   121: dup            
            //   122: ldc             "it"
            //   124: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   127: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.getName:()I
            //   130: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   133: astore          14
            //   135: aload           13
            //   137: aload           14
            //   139: aload           element$iv$iv
            //   141: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   146: pop            
            //   147: goto            76
            //   150: aload           destination$iv$iv
            //   152: nop            
            //   153: astore          13
            //   155: aload           12
            //   157: aload           13
            //   159: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumEntryProtos:Ljava/util/Map;
            //   162: aload_0         /* this */
            //   163: aload_1         /* $outer */
            //   164: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   167: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   170: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1;
            //   173: dup            
            //   174: aload_0         /* this */
            //   175: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors;)V
            //   178: checkcast       Lkotlin/jvm/functions/Function1;
            //   181: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunctionWithNullableValues:(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
            //   186: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumEntryByName:Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
            //   189: aload_0         /* this */
            //   190: aload_1         /* $outer */
            //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   194: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   197: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1;
            //   200: dup            
            //   201: aload_0         /* this */
            //   202: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors;)V
            //   205: checkcast       Lkotlin/jvm/functions/Function0;
            //   208: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   213: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumMemberNames:Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   216: return         
            //    Signature:
            //  ()V
            //    StackMapTable: 00 02 FF 00 4C 00 0D 07 00 02 07 00 0B 00 00 00 00 07 00 BC 00 07 00 4C 00 00 00 07 00 02 00 00 FF 00 49 00 0D 07 00 02 07 00 0B 00 00 00 00 07 00 BC 00 00 00 00 00 07 00 02 00 00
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    }
}
