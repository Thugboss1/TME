// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>>
{
    private final AnnotationDeserializer deserializer;
    private final SerializerExtensionProtocol protocol;
    
    @NotNull
    @Override
    public List<AnnotationDescriptor> loadClassAnnotations(@NotNull final ProtoContainer.Class container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* container */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer$Class.getClassProto:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //    10: aload_0         /* this */
        //    11: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getClassAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    20: checkcast       Ljava/util/List;
        //    23: astore_3       
        //    24: iconst_0       
        //    25: istore          4
        //    27: aload_3        
        //    28: dup            
        //    29: ifnull          35
        //    32: goto            39
        //    35: pop            
        //    36: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    39: astore_2        /* annotations */
        //    40: aload_2         /* annotations */
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore_3        /* $this$map$iv */
        //    45: iconst_0       
        //    46: istore          $i$f$map
        //    48: aload_3         /* $this$map$iv */
        //    49: astore          5
        //    51: new             Ljava/util/ArrayList;
        //    54: dup            
        //    55: aload_3         /* $this$map$iv */
        //    56: bipush          10
        //    58: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    61: invokespecial   java/util/ArrayList.<init>:(I)V
        //    64: checkcast       Ljava/util/Collection;
        //    67: astore          destination$iv$iv
        //    69: iconst_0       
        //    70: istore          $i$f$mapTo
        //    72: aload           $this$mapTo$iv$iv
        //    74: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    79: astore          8
        //    81: aload           8
        //    83: invokeinterface java/util/Iterator.hasNext:()Z
        //    88: ifeq            142
        //    91: aload           8
        //    93: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    98: astore          item$iv$iv
        //   100: aload           destination$iv$iv
        //   102: aload           item$iv$iv
        //   104: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   107: astore          10
        //   109: astore          12
        //   111: iconst_0       
        //   112: istore          $i$a$-map-AnnotationAndConstantLoaderImpl$loadClassAnnotations$1
        //   114: aload_0         /* this */
        //   115: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.deserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //   118: aload           proto
        //   120: aload_1         /* container */
        //   121: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer$Class.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   124: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   127: astore          13
        //   129: aload           12
        //   131: aload           13
        //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   138: pop            
        //   139: goto            81
        //   142: aload           destination$iv$iv
        //   144: checkcast       Ljava/util/List;
        //   147: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer$Class;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 04 63 07 00 2D 43 07 00 2D FF 00 29 00 09 07 00 02 07 00 19 00 00 00 00 07 00 41 00 07 00 47 00 00 FF 00 3C 00 07 00 00 00 00 00 00 07 00 41 00 00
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
    public List<AnnotationDescriptor> loadCallableAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* kind */
        //    13: ldc             "kind"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_2         /* proto */
        //    19: astore          5
        //    21: aload           5
        //    23: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //    26: ifeq            49
        //    29: aload_2         /* proto */
        //    30: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //    33: aload_0         /* this */
        //    34: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    37: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getConstructorAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    40: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    43: checkcast       Ljava/util/List;
        //    46: goto            243
        //    49: aload           5
        //    51: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //    54: ifeq            77
        //    57: aload_2         /* proto */
        //    58: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //    61: aload_0         /* this */
        //    62: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getFunctionAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    68: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    71: checkcast       Ljava/util/List;
        //    74: goto            243
        //    77: aload           5
        //    79: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //    82: ifeq            203
        //    85: aload_3         /* kind */
        //    86: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl$WhenMappings.$EnumSwitchMapping$0:[I
        //    89: swap           
        //    90: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.ordinal:()I
        //    93: iaload         
        //    94: tableswitch {
        //                2: 120
        //                3: 140
        //                4: 160
        //          default: 180
        //        }
        //   120: aload_2         /* proto */
        //   121: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   124: aload_0         /* this */
        //   125: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   128: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   131: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   134: checkcast       Ljava/util/List;
        //   137: goto            243
        //   140: aload_2         /* proto */
        //   141: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   144: aload_0         /* this */
        //   145: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   148: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyGetterAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   151: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   154: checkcast       Ljava/util/List;
        //   157: goto            243
        //   160: aload_2         /* proto */
        //   161: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   164: aload_0         /* this */
        //   165: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   168: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertySetterAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   171: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   174: checkcast       Ljava/util/List;
        //   177: goto            243
        //   180: ldc             "Unsupported callable kind with property proto"
        //   182: astore          6
        //   184: iconst_0       
        //   185: istore          7
        //   187: new             Ljava/lang/IllegalStateException;
        //   190: dup            
        //   191: aload           6
        //   193: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   196: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   199: checkcast       Ljava/lang/Throwable;
        //   202: athrow         
        //   203: new             Ljava/lang/StringBuilder;
        //   206: dup            
        //   207: invokespecial   java/lang/StringBuilder.<init>:()V
        //   210: ldc             "Unknown message: "
        //   212: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   215: aload_2         /* proto */
        //   216: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   219: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   222: astore          6
        //   224: iconst_0       
        //   225: istore          7
        //   227: new             Ljava/lang/IllegalStateException;
        //   230: dup            
        //   231: aload           6
        //   233: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   236: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   239: checkcast       Ljava/lang/Throwable;
        //   242: athrow         
        //   243: astore          5
        //   245: iconst_0       
        //   246: istore          6
        //   248: aload           5
        //   250: dup            
        //   251: ifnull          257
        //   254: goto            261
        //   257: pop            
        //   258: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   261: astore          annotations
        //   263: aload           annotations
        //   265: checkcast       Ljava/lang/Iterable;
        //   268: astore          $this$map$iv
        //   270: iconst_0       
        //   271: istore          $i$f$map
        //   273: aload           $this$map$iv
        //   275: astore          7
        //   277: new             Ljava/util/ArrayList;
        //   280: dup            
        //   281: aload           $this$map$iv
        //   283: bipush          10
        //   285: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   288: invokespecial   java/util/ArrayList.<init>:(I)V
        //   291: checkcast       Ljava/util/Collection;
        //   294: astore          destination$iv$iv
        //   296: iconst_0       
        //   297: istore          $i$f$mapTo
        //   299: aload           $this$mapTo$iv$iv
        //   301: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   306: astore          10
        //   308: aload           10
        //   310: invokeinterface java/util/Iterator.hasNext:()Z
        //   315: ifeq            369
        //   318: aload           10
        //   320: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   325: astore          item$iv$iv
        //   327: aload           destination$iv$iv
        //   329: aload           item$iv$iv
        //   331: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   334: astore          12
        //   336: astore          14
        //   338: iconst_0       
        //   339: istore          $i$a$-map-AnnotationAndConstantLoaderImpl$loadCallableAnnotations$1
        //   341: aload_0         /* this */
        //   342: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.deserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //   345: aload           annotationProto
        //   347: aload_1         /* container */
        //   348: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   351: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   354: astore          15
        //   356: aload           14
        //   358: aload           15
        //   360: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   365: pop            
        //   366: goto            308
        //   369: aload           destination$iv$iv
        //   371: checkcast       Ljava/util/List;
        //   374: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 0C FD 00 31 00 07 00 80 1B F8 00 2A 13 13 F8 00 13 FE 00 16 00 00 07 00 80 FF 00 27 00 02 07 00 02 07 00 BC 00 01 07 00 2D 4D 07 00 2D 43 07 00 2D FF 00 2E 00 0B 07 00 02 07 00 BC 00 00 00 00 00 00 07 00 41 00 07 00 47 00 00 FF 00 3C 00 09 00 00 00 00 00 00 00 00 07 00 41 00 00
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
    public List<AnnotationDescriptor> loadPropertyBackingFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<AnnotationDescriptor> loadPropertyDelegateFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<AnnotationDescriptor> loadEnumEntryAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.EnumEntry proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* proto */
        //    13: aload_0         /* this */
        //    14: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getEnumEntryAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    23: checkcast       Ljava/util/List;
        //    26: astore          4
        //    28: iconst_0       
        //    29: istore          5
        //    31: aload           4
        //    33: dup            
        //    34: ifnull          40
        //    37: goto            44
        //    40: pop            
        //    41: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    44: astore_3        /* annotations */
        //    45: aload_3         /* annotations */
        //    46: checkcast       Ljava/lang/Iterable;
        //    49: astore          $this$map$iv
        //    51: iconst_0       
        //    52: istore          $i$f$map
        //    54: aload           $this$map$iv
        //    56: astore          6
        //    58: new             Ljava/util/ArrayList;
        //    61: dup            
        //    62: aload           $this$map$iv
        //    64: bipush          10
        //    66: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    69: invokespecial   java/util/ArrayList.<init>:(I)V
        //    72: checkcast       Ljava/util/Collection;
        //    75: astore          destination$iv$iv
        //    77: iconst_0       
        //    78: istore          $i$f$mapTo
        //    80: aload           $this$mapTo$iv$iv
        //    82: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    87: astore          9
        //    89: aload           9
        //    91: invokeinterface java/util/Iterator.hasNext:()Z
        //    96: ifeq            150
        //    99: aload           9
        //   101: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   106: astore          item$iv$iv
        //   108: aload           destination$iv$iv
        //   110: aload           item$iv$iv
        //   112: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   115: astore          11
        //   117: astore          13
        //   119: iconst_0       
        //   120: istore          $i$a$-map-AnnotationAndConstantLoaderImpl$loadEnumEntryAnnotations$1
        //   122: aload_0         /* this */
        //   123: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.deserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //   126: aload           annotationProto
        //   128: aload_1         /* container */
        //   129: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   132: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   135: astore          14
        //   137: aload           13
        //   139: aload           14
        //   141: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   146: pop            
        //   147: goto            89
        //   150: aload           destination$iv$iv
        //   152: checkcast       Ljava/util/List;
        //   155: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 04 FF 00 28 00 02 07 00 02 07 00 BC 00 01 07 00 2D 43 07 00 2D FF 00 2C 00 0A 07 00 02 07 00 BC 00 00 00 00 00 07 00 41 00 07 00 47 00 00 FF 00 3C 00 08 00 00 00 00 00 00 00 07 00 41 00 00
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
    public List<AnnotationDescriptor> loadValueParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite callableProto, @NotNull final AnnotatedCallableKind kind, final int parameterIndex, @NotNull final ProtoBuf.ValueParameter proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* callableProto */
        //     7: ldc             "callableProto"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* kind */
        //    13: ldc             "kind"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           proto
        //    20: ldc             "proto"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           proto
        //    27: aload_0         /* this */
        //    28: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getParameterAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    34: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    37: checkcast       Ljava/util/List;
        //    40: astore          7
        //    42: iconst_0       
        //    43: istore          8
        //    45: aload           7
        //    47: dup            
        //    48: ifnull          54
        //    51: goto            58
        //    54: pop            
        //    55: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    58: astore          annotations
        //    60: aload           annotations
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore          $this$map$iv
        //    67: iconst_0       
        //    68: istore          $i$f$map
        //    70: aload           $this$map$iv
        //    72: astore          9
        //    74: new             Ljava/util/ArrayList;
        //    77: dup            
        //    78: aload           $this$map$iv
        //    80: bipush          10
        //    82: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    85: invokespecial   java/util/ArrayList.<init>:(I)V
        //    88: checkcast       Ljava/util/Collection;
        //    91: astore          destination$iv$iv
        //    93: iconst_0       
        //    94: istore          $i$f$mapTo
        //    96: aload           $this$mapTo$iv$iv
        //    98: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   103: astore          12
        //   105: aload           12
        //   107: invokeinterface java/util/Iterator.hasNext:()Z
        //   112: ifeq            166
        //   115: aload           12
        //   117: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   122: astore          item$iv$iv
        //   124: aload           destination$iv$iv
        //   126: aload           item$iv$iv
        //   128: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   131: astore          14
        //   133: astore          16
        //   135: iconst_0       
        //   136: istore          $i$a$-map-AnnotationAndConstantLoaderImpl$loadValueParameterAnnotations$1
        //   138: aload_0         /* this */
        //   139: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.deserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //   142: aload           annotationProto
        //   144: aload_1         /* container */
        //   145: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   148: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   151: astore          17
        //   153: aload           16
        //   155: aload           17
        //   157: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   162: pop            
        //   163: goto            105
        //   166: aload           destination$iv$iv
        //   168: checkcast       Ljava/util/List;
        //   171: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;ILkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 04 FF 00 36 00 02 07 00 02 07 00 BC 00 01 07 00 2D 43 07 00 2D FF 00 2E 00 0D 07 00 02 07 00 BC 00 00 00 00 00 00 00 00 07 00 41 00 07 00 47 00 00 FF 00 3C 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 41 00 00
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
    public List<AnnotationDescriptor> loadExtensionReceiverParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<AnnotationDescriptor> loadTypeAnnotations(@NotNull final ProtoBuf.Type proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc             "nameResolver"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* proto */
        //    13: aload_0         /* this */
        //    14: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getTypeAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    23: checkcast       Ljava/util/List;
        //    26: astore_3       
        //    27: iconst_0       
        //    28: istore          4
        //    30: aload_3        
        //    31: dup            
        //    32: ifnull          38
        //    35: goto            42
        //    38: pop            
        //    39: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore_3        /* $this$map$iv */
        //    46: iconst_0       
        //    47: istore          $i$f$map
        //    49: aload_3         /* $this$map$iv */
        //    50: astore          5
        //    52: new             Ljava/util/ArrayList;
        //    55: dup            
        //    56: aload_3         /* $this$map$iv */
        //    57: bipush          10
        //    59: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    62: invokespecial   java/util/ArrayList.<init>:(I)V
        //    65: checkcast       Ljava/util/Collection;
        //    68: astore          destination$iv$iv
        //    70: iconst_0       
        //    71: istore          $i$f$mapTo
        //    73: aload           $this$mapTo$iv$iv
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          8
        //    82: aload           8
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            140
        //    92: aload           8
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          item$iv$iv
        //   101: aload           destination$iv$iv
        //   103: aload           item$iv$iv
        //   105: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   108: astore          10
        //   110: astore          12
        //   112: iconst_0       
        //   113: istore          $i$a$-map-AnnotationAndConstantLoaderImpl$loadTypeAnnotations$1
        //   115: aload_0         /* this */
        //   116: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.deserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //   119: aload           it
        //   121: aload_2         /* nameResolver */
        //   122: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   125: astore          13
        //   127: aload           12
        //   129: aload           13
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            82
        //   140: aload           destination$iv$iv
        //   142: checkcast       Ljava/util/List;
        //   145: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 04 FF 00 26 00 03 07 00 02 00 07 00 EA 00 01 07 00 2D 43 07 00 2D FF 00 27 00 09 07 00 02 00 07 00 EA 00 00 00 07 00 41 00 07 00 47 00 00 FF 00 39 00 07 00 00 00 00 00 00 07 00 41 00 00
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
    public List<AnnotationDescriptor> loadTypeParameterAnnotations(@NotNull final ProtoBuf.TypeParameter proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc             "nameResolver"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* proto */
        //    13: aload_0         /* this */
        //    14: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.protocol:Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getTypeParameterAnnotation:()Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getExtension:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    23: checkcast       Ljava/util/List;
        //    26: astore_3       
        //    27: iconst_0       
        //    28: istore          4
        //    30: aload_3        
        //    31: dup            
        //    32: ifnull          38
        //    35: goto            42
        //    38: pop            
        //    39: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore_3        /* $this$map$iv */
        //    46: iconst_0       
        //    47: istore          $i$f$map
        //    49: aload_3         /* $this$map$iv */
        //    50: astore          5
        //    52: new             Ljava/util/ArrayList;
        //    55: dup            
        //    56: aload_3         /* $this$map$iv */
        //    57: bipush          10
        //    59: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    62: invokespecial   java/util/ArrayList.<init>:(I)V
        //    65: checkcast       Ljava/util/Collection;
        //    68: astore          destination$iv$iv
        //    70: iconst_0       
        //    71: istore          $i$f$mapTo
        //    73: aload           $this$mapTo$iv$iv
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          8
        //    82: aload           8
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            140
        //    92: aload           8
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          item$iv$iv
        //   101: aload           destination$iv$iv
        //   103: aload           item$iv$iv
        //   105: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   108: astore          10
        //   110: astore          12
        //   112: iconst_0       
        //   113: istore          $i$a$-map-AnnotationAndConstantLoaderImpl$loadTypeParameterAnnotations$1
        //   115: aload_0         /* this */
        //   116: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.deserializer:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //   119: aload           it
        //   121: aload_2         /* nameResolver */
        //   122: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   125: astore          13
        //   127: aload           12
        //   129: aload           13
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            82
        //   140: aload           destination$iv$iv
        //   142: checkcast       Ljava/util/List;
        //   145: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 04 FF 00 26 00 03 07 00 02 00 07 00 EA 00 01 07 00 2D 43 07 00 2D FF 00 27 00 09 07 00 02 00 07 00 EA 00 00 00 07 00 41 00 07 00 47 00 00 FF 00 39 00 07 00 00 00 00 00 00 07 00 41 00 00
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
    public ConstantValue<?> loadPropertyConstant(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto, @NotNull final KotlinType expectedType) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(expectedType, "expectedType");
        final ProtoBuf.Annotation.Argument.Value value2 = ProtoBufUtilKt.getExtensionOrNull((GeneratedMessageLite.ExtendableMessage<ProtoBuf.Property>)proto, this.protocol.getCompileTimeValue());
        if (value2 != null) {
            final ProtoBuf.Annotation.Argument.Value value = value2;
            return this.deserializer.resolveValue(expectedType, value, container.getNameResolver());
        }
        return null;
    }
    
    public AnnotationAndConstantLoaderImpl(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses, @NotNull final SerializerExtensionProtocol protocol) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(notFoundClasses, "notFoundClasses");
        Intrinsics.checkParameterIsNotNull(protocol, "protocol");
        this.protocol = protocol;
        this.deserializer = new AnnotationDeserializer(module, notFoundClasses);
    }
}
