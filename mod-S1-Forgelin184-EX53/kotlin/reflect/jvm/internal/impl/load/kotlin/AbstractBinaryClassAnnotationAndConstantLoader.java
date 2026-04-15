// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import java.util.Map;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;

public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> implements AnnotationAndConstantLoader<A, C>
{
    private final MemoizedFunctionToNotNull<KotlinJvmBinaryClass, Storage<A, C>> storage;
    private final KotlinClassFinder kotlinClassFinder;
    @NotNull
    private static final Set<ClassId> SPECIAL_ANNOTATIONS;
    public static final Companion Companion;
    
    @Nullable
    protected abstract C loadConstant(@NotNull final String p0, @NotNull final Object p1);
    
    @Nullable
    protected abstract C transformToUnsignedConstant(@NotNull final C p0);
    
    @Nullable
    protected abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(@NotNull final ClassId p0, @NotNull final SourceElement p1, @NotNull final List<A> p2);
    
    @NotNull
    protected abstract A loadTypeAnnotation(@NotNull final ProtoBuf.Annotation p0, @NotNull final NameResolver p1);
    
    private final KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotationIfNotSpecial(final ClassId annotationClassId, final SourceElement source, final List<A> result) {
        if (AbstractBinaryClassAnnotationAndConstantLoader.SPECIAL_ANNOTATIONS.contains(annotationClassId)) {
            return null;
        }
        return this.loadAnnotation(annotationClassId, source, result);
    }
    
    private final KotlinJvmBinaryClass toBinaryClass(@NotNull final ProtoContainer.Class $this$toBinaryClass) {
        SourceElement source;
        if (!((source = $this$toBinaryClass.getSource()) instanceof KotlinJvmBinarySourceElement)) {
            source = null;
        }
        final KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = (KotlinJvmBinarySourceElement)source;
        return (kotlinJvmBinarySourceElement != null) ? kotlinJvmBinarySourceElement.getBinaryClass() : null;
    }
    
    @Nullable
    protected byte[] getCachedFileContent(@NotNull final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkParameterIsNotNull(kotlinClass, "kotlinClass");
        return null;
    }
    
    @NotNull
    @Override
    public List<A> loadClassAnnotations(@NotNull final ProtoContainer.Class container) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        final KotlinJvmBinaryClass binaryClass = this.toBinaryClass(container);
        if (binaryClass != null) {
            final KotlinJvmBinaryClass kotlinClass = binaryClass;
            final ArrayList result = new ArrayList(1);
            kotlinClass.loadClassAnnotations((KotlinJvmBinaryClass.AnnotationVisitor)new AbstractBinaryClassAnnotationAndConstantLoader$loadClassAnnotations.AbstractBinaryClassAnnotationAndConstantLoader$loadClassAnnotations$1(this, result), this.getCachedFileContent(kotlinClass));
            return result;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.debugFqName()).toString());
    }
    
    @NotNull
    @Override
    public List<A> loadCallableAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return this.loadPropertyAnnotations(container, (ProtoBuf.Property)proto, PropertyRelatedElement.PROPERTY);
        }
        final MemberSignature callableSignature$default = getCallableSignature$default(this, proto, container.getNameResolver(), container.getTypeTable(), kind, false, 16, null);
        if (callableSignature$default != null) {
            final MemberSignature signature = callableSignature$default;
            return findClassAndLoadMemberAnnotations$default(this, container, signature, false, false, null, false, 60, null);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<A> loadPropertyBackingFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        return this.loadPropertyAnnotations(container, proto, PropertyRelatedElement.BACKING_FIELD);
    }
    
    @NotNull
    @Override
    public List<A> loadPropertyDelegateFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        return this.loadPropertyAnnotations(container, proto, PropertyRelatedElement.DELEGATE_FIELD);
    }
    
    private final List<A> loadPropertyAnnotations(final ProtoContainer container, final ProtoBuf.Property proto, final PropertyRelatedElement element) {
        final Boolean value = Flags.IS_CONST.get(proto.getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_CONST.get(proto.flags)");
        final boolean isConst = value;
        final boolean isMovedFromInterfaceCompanion = JvmProtoBufUtil.isMovedFromInterfaceCompanion(proto);
        if (element == PropertyRelatedElement.PROPERTY) {
            final MemberSignature propertySignature$default = getPropertySignature$default(this, proto, container.getNameResolver(), container.getTypeTable(), false, true, false, 40, null);
            if (propertySignature$default != null) {
                final MemberSignature syntheticFunctionSignature = propertySignature$default;
                return findClassAndLoadMemberAnnotations$default(this, container, syntheticFunctionSignature, true, false, isConst, isMovedFromInterfaceCompanion, 8, null);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        else {
            final MemberSignature propertySignature$default2 = getPropertySignature$default(this, proto, container.getNameResolver(), container.getTypeTable(), true, false, false, 48, null);
            if (propertySignature$default2 == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            final MemberSignature fieldSignature = propertySignature$default2;
            final boolean isDelegated = StringsKt__StringsKt.contains$default(fieldSignature.getSignature$descriptors_jvm(), "$delegate", false, 2, null);
            if (isDelegated != (element == PropertyRelatedElement.DELEGATE_FIELD)) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return this.findClassAndLoadMemberAnnotations(container, fieldSignature, true, true, isConst, isMovedFromInterfaceCompanion);
        }
    }
    
    @NotNull
    @Override
    public List<A> loadEnumEntryAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.EnumEntry proto) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final MemberSignature.Companion companion = MemberSignature.Companion;
        final String string = container.getNameResolver().getString(proto.getName());
        final String string2 = ((ProtoContainer.Class)container).getClassId().asString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "(container as ProtoConta\u2026Class).classId.asString()");
        final MemberSignature signature = companion.fromFieldNameAndDesc(string, ClassMapperLite.mapClass(string2));
        return findClassAndLoadMemberAnnotations$default(this, container, signature, false, false, null, false, 60, null);
    }
    
    private final List<A> findClassAndLoadMemberAnnotations(final ProtoContainer container, final MemberSignature signature, final boolean property, final boolean field, final Boolean isConst, final boolean isMovedFromInterfaceCompanion) {
        final KotlinJvmBinaryClass classWithAnnotationsAndInitializers = this.findClassWithAnnotationsAndInitializers(container, this.getSpecialCaseContainerClass(container, property, field, isConst, isMovedFromInterfaceCompanion));
        if (classWithAnnotationsAndInitializers != null) {
            final KotlinJvmBinaryClass kotlinClass = classWithAnnotationsAndInitializers;
            List<A> emptyList;
            if ((emptyList = (List)this.storage.invoke(kotlinClass).getMemberAnnotations().get(signature)) == null) {
                emptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return emptyList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    static /* synthetic */ List findClassAndLoadMemberAnnotations$default(final AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader, final ProtoContainer container, final MemberSignature signature, boolean property, boolean field, Boolean isConst, boolean isMovedFromInterfaceCompanion, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((n & 0x4) != 0x0) {
            property = false;
        }
        if ((n & 0x8) != 0x0) {
            field = false;
        }
        if ((n & 0x10) != 0x0) {
            isConst = null;
        }
        if ((n & 0x20) != 0x0) {
            isMovedFromInterfaceCompanion = false;
        }
        return abstractBinaryClassAnnotationAndConstantLoader.findClassAndLoadMemberAnnotations(container, signature, property, field, isConst, isMovedFromInterfaceCompanion);
    }
    
    @NotNull
    @Override
    public List<A> loadValueParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite callableProto, @NotNull final AnnotatedCallableKind kind, final int parameterIndex, @NotNull final ProtoBuf.ValueParameter proto) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(callableProto, "callableProto");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final MemberSignature methodSignature = getCallableSignature$default(this, callableProto, container.getNameResolver(), container.getTypeTable(), kind, false, 16, null);
        if (methodSignature != null) {
            final int index = parameterIndex + this.computeJvmParameterIndexShift(container, callableProto);
            final MemberSignature paramSignature = MemberSignature.Companion.fromMethodSignatureAndParameterIndex(methodSignature, index);
            return findClassAndLoadMemberAnnotations$default(this, container, paramSignature, false, false, null, false, 60, null);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    private final int computeJvmParameterIndexShift(final ProtoContainer container, final MessageLite message) {
        int n;
        if (message instanceof ProtoBuf.Function) {
            n = (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Function)message) ? 1 : 0);
        }
        else if (message instanceof ProtoBuf.Property) {
            n = (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Property)message) ? 1 : 0);
        }
        else {
            if (!(message instanceof ProtoBuf.Constructor)) {
                throw new UnsupportedOperationException("Unsupported message: " + message.getClass());
            }
            if (container == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            }
            n = ((((ProtoContainer.Class)container).getKind() == ProtoBuf.Class.Kind.ENUM_CLASS) ? 2 : (((ProtoContainer.Class)container).isInner() ? 1 : 0));
        }
        return n;
    }
    
    @NotNull
    @Override
    public List<A> loadExtensionReceiverParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        final MemberSignature methodSignature = getCallableSignature$default(this, proto, container.getNameResolver(), container.getTypeTable(), kind, false, 16, null);
        if (methodSignature != null) {
            final MemberSignature paramSignature = MemberSignature.Companion.fromMethodSignatureAndParameterIndex(methodSignature, 0);
            return findClassAndLoadMemberAnnotations$default(this, container, paramSignature, false, false, null, false, 60, null);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<A> loadTypeAnnotations(@NotNull final ProtoBuf.Type proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc_w           "nameResolver"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_1         /* proto */
        //    14: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.typeAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    20: dup            
        //    21: ldc_w           "proto.getExtension(JvmProtoBuf.typeAnnotation)"
        //    24: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: astore_3        /* $this$map$iv */
        //    31: iconst_0       
        //    32: istore          $i$f$map
        //    34: aload_3         /* $this$map$iv */
        //    35: astore          5
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: aload_3         /* $this$map$iv */
        //    42: bipush          10
        //    44: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    47: invokespecial   java/util/ArrayList.<init>:(I)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$mapTo
        //    58: aload           $this$mapTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          8
        //    67: aload           8
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            129
        //    77: aload           8
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          item$iv$iv
        //    86: aload           destination$iv$iv
        //    88: aload           item$iv$iv
        //    90: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    93: astore          10
        //    95: astore          12
        //    97: iconst_0       
        //    98: istore          $i$a$-map-AbstractBinaryClassAnnotationAndConstantLoader$loadTypeAnnotations$1
        //   100: aload_0         /* this */
        //   101: aload           it
        //   103: dup            
        //   104: ldc_w           "it"
        //   107: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: aload_2         /* nameResolver */
        //   111: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationAndConstantLoader.loadTypeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   114: astore          13
        //   116: aload           12
        //   118: aload           13
        //   120: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   125: pop            
        //   126: goto            67
        //   129: aload           destination$iv$iv
        //   131: checkcast       Ljava/util/List;
        //   134: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 02 FF 00 43 00 09 07 00 02 00 07 01 1C 00 00 00 07 01 AB 00 07 01 B1 00 00 FF 00 3D 00 07 00 00 00 00 00 00 07 01 AB 00 00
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
    public List<A> loadTypeParameterAnnotations(@NotNull final ProtoBuf.TypeParameter proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc_w           "nameResolver"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_1         /* proto */
        //    14: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.typeParameterAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    20: dup            
        //    21: ldc_w           "proto.getExtension(JvmPr\u2026.typeParameterAnnotation)"
        //    24: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: astore_3        /* $this$map$iv */
        //    31: iconst_0       
        //    32: istore          $i$f$map
        //    34: aload_3         /* $this$map$iv */
        //    35: astore          5
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: aload_3         /* $this$map$iv */
        //    42: bipush          10
        //    44: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    47: invokespecial   java/util/ArrayList.<init>:(I)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$mapTo
        //    58: aload           $this$mapTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          8
        //    67: aload           8
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            129
        //    77: aload           8
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          item$iv$iv
        //    86: aload           destination$iv$iv
        //    88: aload           item$iv$iv
        //    90: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    93: astore          10
        //    95: astore          12
        //    97: iconst_0       
        //    98: istore          $i$a$-map-AbstractBinaryClassAnnotationAndConstantLoader$loadTypeParameterAnnotations$1
        //   100: aload_0         /* this */
        //   101: aload           it
        //   103: dup            
        //   104: ldc_w           "it"
        //   107: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: aload_2         /* nameResolver */
        //   111: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationAndConstantLoader.loadTypeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   114: astore          13
        //   116: aload           12
        //   118: aload           13
        //   120: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   125: pop            
        //   126: goto            67
        //   129: aload           destination$iv$iv
        //   131: checkcast       Ljava/util/List;
        //   134: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 02 FF 00 43 00 09 07 00 02 00 07 01 1C 00 00 00 07 01 AB 00 07 01 B1 00 00 FF 00 3D 00 07 00 00 00 00 00 00 07 01 AB 00 00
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
    
    @Nullable
    @Override
    public C loadPropertyConstant(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto, @NotNull final KotlinType expectedType) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(expectedType, "expectedType");
        final KotlinJvmBinaryClass specialCase = this.getSpecialCaseContainerClass(container, true, true, Flags.IS_CONST.get(proto.getFlags()), JvmProtoBufUtil.isMovedFromInterfaceCompanion(proto));
        final KotlinJvmBinaryClass classWithAnnotationsAndInitializers = this.findClassWithAnnotationsAndInitializers(container, specialCase);
        if (classWithAnnotationsAndInitializers == null) {
            return null;
        }
        final KotlinJvmBinaryClass kotlinClass = classWithAnnotationsAndInitializers;
        final boolean requireHasFieldFlag = kotlinClass.getClassHeader().getMetadataVersion().isAtLeast(DeserializedDescriptorResolver.Companion.getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm());
        final MemberSignature callableSignature = this.getCallableSignature(proto, container.getNameResolver(), container.getTypeTable(), AnnotatedCallableKind.PROPERTY, requireHasFieldFlag);
        if (callableSignature == null) {
            return null;
        }
        final MemberSignature signature = callableSignature;
        final Object value = this.storage.invoke(kotlinClass).getPropertyConstants().get(signature);
        if (value != null) {
            final Object constant = value;
            return (C)(UnsignedTypes.INSTANCE.isUnsignedType(expectedType) ? this.transformToUnsignedConstant(constant) : constant);
        }
        return null;
    }
    
    private final KotlinJvmBinaryClass findClassWithAnnotationsAndInitializers(final ProtoContainer container, final KotlinJvmBinaryClass specialCase) {
        return (specialCase != null) ? specialCase : ((container instanceof ProtoContainer.Class) ? this.toBinaryClass((ProtoContainer.Class)container) : null);
    }
    
    private final KotlinJvmBinaryClass getSpecialCaseContainerClass(final ProtoContainer container, final boolean property, final boolean field, final Boolean isConst, final boolean isMovedFromInterfaceCompanion) {
        if (property) {
            if (isConst == null) {
                final int n = 0;
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof ProtoContainer.Class && ((ProtoContainer.Class)container).getKind() == ProtoBuf.Class.Kind.INTERFACE) {
                final KotlinClassFinder kotlinClassFinder = this.kotlinClassFinder;
                final ClassId nestedClassId = ((ProtoContainer.Class)container).getClassId().createNestedClassId(Name.identifier("DefaultImpls"));
                Intrinsics.checkExpressionValueIsNotNull(nestedClassId, "container.classId.create\u2026EFAULT_IMPLS_CLASS_NAME))");
                return KotlinClassFinderKt.findKotlinClass(kotlinClassFinder, nestedClassId);
            }
            if (isConst && container instanceof ProtoContainer.Package) {
                SourceElement source;
                if (!((source = container.getSource()) instanceof JvmPackagePartSource)) {
                    source = null;
                }
                final JvmPackagePartSource jvmPackagePartSource2 = (JvmPackagePartSource)source;
                final JvmClassName facadeClassName = (jvmPackagePartSource2 != null) ? jvmPackagePartSource2.getFacadeClassName() : null;
                if (facadeClassName != null) {
                    final KotlinClassFinder kotlinClassFinder2 = this.kotlinClassFinder;
                    final String internalName = facadeClassName.getInternalName();
                    Intrinsics.checkExpressionValueIsNotNull(internalName, "facadeClassName.internalName");
                    final ClassId topLevel = ClassId.topLevel(new FqName(StringsKt__StringsJVMKt.replace$default(internalName, '/', '.', false, 4, null)));
                    Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(FqName(\u2026lName.replace('/', '.')))");
                    return KotlinClassFinderKt.findKotlinClass(kotlinClassFinder2, topLevel);
                }
            }
        }
        if (field && container instanceof ProtoContainer.Class && ((ProtoContainer.Class)container).getKind() == ProtoBuf.Class.Kind.COMPANION_OBJECT) {
            final ProtoContainer.Class outerClass = ((ProtoContainer.Class)container).getOuterClass();
            if (outerClass != null && (outerClass.getKind() == ProtoBuf.Class.Kind.CLASS || outerClass.getKind() == ProtoBuf.Class.Kind.ENUM_CLASS || (isMovedFromInterfaceCompanion && (outerClass.getKind() == ProtoBuf.Class.Kind.INTERFACE || outerClass.getKind() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)))) {
                return this.toBinaryClass(outerClass);
            }
        }
        if (!(container instanceof ProtoContainer.Package) || !(container.getSource() instanceof JvmPackagePartSource)) {
            return null;
        }
        final SourceElement source2 = container.getSource();
        if (source2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
        }
        final JvmPackagePartSource jvmPackagePartSource = (JvmPackagePartSource)source2;
        KotlinJvmBinaryClass kotlinJvmBinaryClass;
        if ((kotlinJvmBinaryClass = jvmPackagePartSource.getKnownJvmBinaryClass()) == null) {
            kotlinJvmBinaryClass = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, jvmPackagePartSource.getClassId());
        }
        return kotlinJvmBinaryClass;
    }
    
    private final Storage<A, C> loadAnnotationsAndInitializers(final KotlinJvmBinaryClass kotlinClass) {
        final HashMap memberAnnotations = new HashMap();
        final HashMap propertyConstants = new HashMap();
        kotlinClass.visitMembers((KotlinJvmBinaryClass.MemberVisitor)new AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1(this, memberAnnotations, propertyConstants), this.getCachedFileContent(kotlinClass));
        return new Storage<A, C>(memberAnnotations, propertyConstants);
    }
    
    private final MemberSignature getPropertySignature(final ProtoBuf.Property proto, final NameResolver nameResolver, final TypeTable typeTable, final boolean field, final boolean synthetic, final boolean requireHasFieldFlagForField) {
        final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)proto;
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
        Intrinsics.checkExpressionValueIsNotNull(propertySignature, "propertySignature");
        final JvmProtoBuf.JvmPropertySignature jvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        final JvmProtoBuf.JvmPropertySignature signature = jvmPropertySignature;
        if (field) {
            final JvmMemberSignature.Field jvmFieldSignature = JvmProtoBufUtil.INSTANCE.getJvmFieldSignature(proto, nameResolver, typeTable, requireHasFieldFlagForField);
            if (jvmFieldSignature != null) {
                final JvmMemberSignature.Field fieldSignature = jvmFieldSignature;
                return MemberSignature.Companion.fromJvmMemberSignature(fieldSignature);
            }
            return null;
        }
        else {
            if (synthetic && signature.hasSyntheticMethod()) {
                final MemberSignature.Companion companion = MemberSignature.Companion;
                final JvmProtoBuf.JvmMethodSignature syntheticMethod = signature.getSyntheticMethod();
                Intrinsics.checkExpressionValueIsNotNull(syntheticMethod, "signature.syntheticMethod");
                return companion.fromMethod(nameResolver, syntheticMethod);
            }
            return null;
        }
    }
    
    static /* synthetic */ MemberSignature getPropertySignature$default(final AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader, final ProtoBuf.Property proto, final NameResolver nameResolver, final TypeTable typeTable, boolean field, boolean synthetic, boolean requireHasFieldFlagForField, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPropertySignature");
        }
        if ((n & 0x8) != 0x0) {
            field = false;
        }
        if ((n & 0x10) != 0x0) {
            synthetic = false;
        }
        if ((n & 0x20) != 0x0) {
            requireHasFieldFlagForField = true;
        }
        return abstractBinaryClassAnnotationAndConstantLoader.getPropertySignature(proto, nameResolver, typeTable, field, synthetic, requireHasFieldFlagForField);
    }
    
    private final MemberSignature getCallableSignature(final MessageLite proto, final NameResolver nameResolver, final TypeTable typeTable, final AnnotatedCallableKind kind, final boolean requireHasFieldFlagForField) {
        MemberSignature memberSignature;
        if (proto instanceof ProtoBuf.Constructor) {
            final MemberSignature.Companion companion = MemberSignature.Companion;
            final JvmMemberSignature.Method jvmConstructorSignature = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)proto, nameResolver, typeTable);
            if (jvmConstructorSignature == null) {
                return null;
            }
            memberSignature = companion.fromJvmMemberSignature(jvmConstructorSignature);
        }
        else if (proto instanceof ProtoBuf.Function) {
            final MemberSignature.Companion companion2 = MemberSignature.Companion;
            final JvmMemberSignature.Method jvmMethodSignature = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)proto, nameResolver, typeTable);
            if (jvmMethodSignature == null) {
                return null;
            }
            memberSignature = companion2.fromJvmMemberSignature(jvmMethodSignature);
        }
        else if (proto instanceof ProtoBuf.Property) {
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)proto;
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
            Intrinsics.checkExpressionValueIsNotNull(propertySignature, "propertySignature");
            final JvmProtoBuf.JvmPropertySignature jvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
            if (jvmPropertySignature == null) {
                return null;
            }
            final JvmProtoBuf.JvmPropertySignature signature = jvmPropertySignature;
            memberSignature = switch (AbstractBinaryClassAnnotationAndConstantLoader$WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1 -> {
                    if (signature.hasGetter()) {
                        final MemberSignature.Companion companion3 = MemberSignature.Companion;
                        final JvmProtoBuf.JvmMethodSignature getter = signature.getGetter();
                        Intrinsics.checkExpressionValueIsNotNull(getter, "signature.getter");
                        yield companion3.fromMethod(nameResolver, getter);
                    }
                    yield null;
                }
                case 2 -> {
                    if (signature.hasSetter()) {
                        final MemberSignature.Companion companion4 = MemberSignature.Companion;
                        final JvmProtoBuf.JvmMethodSignature setter = signature.getSetter();
                        Intrinsics.checkExpressionValueIsNotNull(setter, "signature.setter");
                        yield companion4.fromMethod(nameResolver, setter);
                    }
                    yield null;
                }
                case 3 -> this.getPropertySignature((ProtoBuf.Property)proto, nameResolver, typeTable, true, true, requireHasFieldFlagForField);
                default -> null;
            };
        }
        else {
            memberSignature = null;
        }
        return memberSignature;
    }
    
    static /* synthetic */ MemberSignature getCallableSignature$default(final AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader, final MessageLite proto, final NameResolver nameResolver, final TypeTable typeTable, final AnnotatedCallableKind kind, boolean requireHasFieldFlagForField, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((n & 0x10) != 0x0) {
            requireHasFieldFlagForField = false;
        }
        return abstractBinaryClassAnnotationAndConstantLoader.getCallableSignature(proto, nameResolver, typeTable, kind, requireHasFieldFlagForField);
    }
    
    public AbstractBinaryClassAnnotationAndConstantLoader(@NotNull final StorageManager storageManager, @NotNull final KotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(kotlinClassFinder, "kotlinClassFinder");
        this.kotlinClassFinder = kotlinClassFinder;
        this.storage = storageManager.createMemoizedFunction((Function1<? super KotlinJvmBinaryClass, ? extends Storage<A, C>>)new AbstractBinaryClassAnnotationAndConstantLoader$storage.AbstractBinaryClassAnnotationAndConstantLoader$storage$1(this));
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationAndConstantLoader$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationAndConstantLoader.Companion:Lkotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationAndConstantLoader$Companion;
        //    11: bipush          6
        //    13: anewarray       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    16: dup            
        //    17: iconst_0       
        //    18: getstatic       kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.METADATA_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    21: aastore        
        //    22: dup            
        //    23: iconst_1       
        //    24: getstatic       kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    27: aastore        
        //    28: dup            
        //    29: iconst_2       
        //    30: getstatic       kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    33: aastore        
        //    34: dup            
        //    35: iconst_3       
        //    36: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    39: dup            
        //    40: ldc_w           "java.lang.annotation.Target"
        //    43: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    46: aastore        
        //    47: dup            
        //    48: iconst_4       
        //    49: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    52: dup            
        //    53: ldc_w           "java.lang.annotation.Retention"
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    59: aastore        
        //    60: dup            
        //    61: iconst_5       
        //    62: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    65: dup            
        //    66: ldc_w           "java.lang.annotation.Documented"
        //    69: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    72: aastore        
        //    73: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    76: checkcast       Ljava/lang/Iterable;
        //    79: astore_0        /* $this$map$iv */
        //    80: iconst_0       
        //    81: istore_1        /* $i$f$map */
        //    82: aload_0         /* $this$map$iv */
        //    83: astore_2       
        //    84: new             Ljava/util/ArrayList;
        //    87: dup            
        //    88: aload_0         /* $this$map$iv */
        //    89: bipush          10
        //    91: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    94: invokespecial   java/util/ArrayList.<init>:(I)V
        //    97: checkcast       Ljava/util/Collection;
        //   100: astore_3        /* destination$iv$iv */
        //   101: iconst_0       
        //   102: istore          $i$f$mapTo
        //   104: aload_2         /* $this$mapTo$iv$iv */
        //   105: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   110: astore          5
        //   112: aload           5
        //   114: invokeinterface java/util/Iterator.hasNext:()Z
        //   119: ifeq            164
        //   122: aload           5
        //   124: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   129: astore          item$iv$iv
        //   131: aload_3         /* destination$iv$iv */
        //   132: aload           item$iv$iv
        //   134: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   137: astore          7
        //   139: astore          9
        //   141: iconst_0       
        //   142: istore          $i$a$-unknown-AbstractBinaryClassAnnotationAndConstantLoader$Companion$SPECIAL_ANNOTATIONS$1
        //   144: aload           p1
        //   146: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   149: astore          10
        //   151: aload           9
        //   153: aload           10
        //   155: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   160: pop            
        //   161: goto            112
        //   164: aload_3         /* destination$iv$iv */
        //   165: checkcast       Ljava/util/List;
        //   168: checkcast       Ljava/lang/Iterable;
        //   171: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   174: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationAndConstantLoader.SPECIAL_ANNOTATIONS:Ljava/util/Set;
        //   177: return         
        //    StackMapTable: 00 02 FF 00 70 00 06 00 00 00 07 01 AB 00 07 01 B1 00 00 F9 00 33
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
    
    private enum PropertyRelatedElement
    {
        PROPERTY, 
        BACKING_FIELD, 
        DELEGATE_FIELD;
    }
    
    private static final class Storage<A, C>
    {
        @NotNull
        private final Map<MemberSignature, List<A>> memberAnnotations;
        @NotNull
        private final Map<MemberSignature, C> propertyConstants;
        
        @NotNull
        public final Map<MemberSignature, List<A>> getMemberAnnotations() {
            return this.memberAnnotations;
        }
        
        @NotNull
        public final Map<MemberSignature, C> getPropertyConstants() {
            return this.propertyConstants;
        }
        
        public Storage(@NotNull final Map<MemberSignature, ? extends List<? extends A>> memberAnnotations, @NotNull final Map<MemberSignature, ? extends C> propertyConstants) {
            Intrinsics.checkParameterIsNotNull(memberAnnotations, "memberAnnotations");
            Intrinsics.checkParameterIsNotNull(propertyConstants, "propertyConstants");
            this.memberAnnotations = (Map<MemberSignature, List<A>>)memberAnnotations;
            this.propertyConstants = (Map<MemberSignature, C>)propertyConstants;
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
