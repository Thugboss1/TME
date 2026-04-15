// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;

public final class JvmProtoBufUtil
{
    @NotNull
    private static final ExtensionRegistryLite EXTENSION_REGISTRY;
    public static final JvmProtoBufUtil INSTANCE;
    
    @NotNull
    public final ExtensionRegistryLite getEXTENSION_REGISTRY() {
        return JvmProtoBufUtil.EXTENSION_REGISTRY;
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Class> readClassDataFrom(@NotNull final String[] data, @NotNull final String[] strings) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        final byte[] decodeBytes = BitEncoding.decodeBytes(data);
        Intrinsics.checkExpressionValueIsNotNull(decodeBytes, "BitEncoding.decodeBytes(data)");
        return readClassDataFrom(decodeBytes, strings);
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Class> readClassDataFrom(@NotNull final byte[] bytes, @NotNull final String[] strings) {
        Intrinsics.checkParameterIsNotNull(bytes, "bytes");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        final ByteArrayInputStream input = new ByteArrayInputStream(bytes);
        return new Pair<JvmNameResolver, ProtoBuf.Class>(JvmProtoBufUtil.INSTANCE.readNameResolver(input, strings), ProtoBuf.Class.parseFrom(input, JvmProtoBufUtil.EXTENSION_REGISTRY));
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Package> readPackageDataFrom(@NotNull final String[] data, @NotNull final String[] strings) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        final byte[] decodeBytes = BitEncoding.decodeBytes(data);
        Intrinsics.checkExpressionValueIsNotNull(decodeBytes, "BitEncoding.decodeBytes(data)");
        return readPackageDataFrom(decodeBytes, strings);
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Package> readPackageDataFrom(@NotNull final byte[] bytes, @NotNull final String[] strings) {
        Intrinsics.checkParameterIsNotNull(bytes, "bytes");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        final ByteArrayInputStream input = new ByteArrayInputStream(bytes);
        return new Pair<JvmNameResolver, ProtoBuf.Package>(JvmProtoBufUtil.INSTANCE.readNameResolver(input, strings), ProtoBuf.Package.parseFrom(input, JvmProtoBufUtil.EXTENSION_REGISTRY));
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Function> readFunctionDataFrom(@NotNull final String[] data, @NotNull final String[] strings) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        final ByteArrayInputStream input = new ByteArrayInputStream(BitEncoding.decodeBytes(data));
        return new Pair<JvmNameResolver, ProtoBuf.Function>(JvmProtoBufUtil.INSTANCE.readNameResolver(input, strings), ProtoBuf.Function.parseFrom(input, JvmProtoBufUtil.EXTENSION_REGISTRY));
    }
    
    private final JvmNameResolver readNameResolver(@NotNull final InputStream $this$readNameResolver, final String[] strings) {
        final JvmProtoBuf.StringTableTypes delimited = JvmProtoBuf.StringTableTypes.parseDelimitedFrom($this$readNameResolver, JvmProtoBufUtil.EXTENSION_REGISTRY);
        Intrinsics.checkExpressionValueIsNotNull(delimited, "JvmProtoBuf.StringTableT\u2026this, EXTENSION_REGISTRY)");
        return new JvmNameResolver(delimited, strings);
    }
    
    @Nullable
    public final JvmMemberSignature.Method getJvmMethodSignature(@NotNull final ProtoBuf.Function proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable) {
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
        //    12: aload_3         /* typeTable */
        //    13: ldc             "typeTable"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_1         /* proto */
        //    19: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;
        //    22: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.methodSignature:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    25: dup            
        //    26: ldc             "JvmProtoBuf.methodSignature"
        //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoBufUtilKt.getExtensionOrNull:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    34: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
        //    37: astore          signature
        //    39: aload           signature
        //    41: ifnull          60
        //    44: aload           signature
        //    46: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasName:()Z
        //    49: ifeq            60
        //    52: aload           signature
        //    54: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getName:()I
        //    57: goto            64
        //    60: aload_1         /* proto */
        //    61: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //    64: istore          name
        //    66: aload           signature
        //    68: ifnull          93
        //    71: aload           signature
        //    73: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasDesc:()Z
        //    76: ifeq            93
        //    79: aload_2         /* nameResolver */
        //    80: aload           signature
        //    82: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getDesc:()I
        //    85: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //    90: goto            426
        //    93: aload_1         /* proto */
        //    94: aload_3         /* typeTable */
        //    95: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.receiverType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //    98: invokestatic    kotlin/collections/CollectionsKt.listOfNotNull:(Ljava/lang/Object;)Ljava/util/List;
        //   101: checkcast       Ljava/util/Collection;
        //   104: aload_1         /* proto */
        //   105: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getValueParameterList:()Ljava/util/List;
        //   108: dup            
        //   109: ldc             "proto.valueParameterList"
        //   111: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   114: checkcast       Ljava/lang/Iterable;
        //   117: astore          8
        //   119: astore          18
        //   121: iconst_0       
        //   122: istore          $i$f$map
        //   124: aload           $this$map$iv
        //   126: astore          10
        //   128: new             Ljava/util/ArrayList;
        //   131: dup            
        //   132: aload           $this$map$iv
        //   134: bipush          10
        //   136: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   139: invokespecial   java/util/ArrayList.<init>:(I)V
        //   142: checkcast       Ljava/util/Collection;
        //   145: astore          destination$iv$iv
        //   147: iconst_0       
        //   148: istore          $i$f$mapTo
        //   150: aload           $this$mapTo$iv$iv
        //   152: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   157: astore          13
        //   159: aload           13
        //   161: invokeinterface java/util/Iterator.hasNext:()Z
        //   166: ifeq            219
        //   169: aload           13
        //   171: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   176: astore          item$iv$iv
        //   178: aload           destination$iv$iv
        //   180: aload           item$iv$iv
        //   182: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //   185: astore          15
        //   187: astore          19
        //   189: iconst_0       
        //   190: istore          $i$a$-map-JvmProtoBufUtil$getJvmMethodSignature$desc$parameterTypes$1
        //   192: aload           it
        //   194: dup            
        //   195: ldc             "it"
        //   197: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   200: aload_3         /* typeTable */
        //   201: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   204: astore          20
        //   206: aload           19
        //   208: aload           20
        //   210: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   215: pop            
        //   216: goto            159
        //   219: aload           destination$iv$iv
        //   221: checkcast       Ljava/util/List;
        //   224: astore          19
        //   226: aload           18
        //   228: aload           19
        //   230: checkcast       Ljava/lang/Iterable;
        //   233: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   236: astore          parameterTypes
        //   238: aload           parameterTypes
        //   240: checkcast       Ljava/lang/Iterable;
        //   243: astore          $this$map$iv
        //   245: iconst_0       
        //   246: istore          $i$f$map
        //   248: aload           $this$map$iv
        //   250: astore          11
        //   252: new             Ljava/util/ArrayList;
        //   255: dup            
        //   256: aload           $this$map$iv
        //   258: bipush          10
        //   260: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   263: invokespecial   java/util/ArrayList.<init>:(I)V
        //   266: checkcast       Ljava/util/Collection;
        //   269: astore          destination$iv$iv
        //   271: iconst_0       
        //   272: istore          $i$f$mapTo
        //   274: aload           $this$mapTo$iv$iv
        //   276: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   281: astore          14
        //   283: aload           14
        //   285: invokeinterface java/util/Iterator.hasNext:()Z
        //   290: ifeq            350
        //   293: aload           14
        //   295: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   300: astore          item$iv$iv
        //   302: aload           destination$iv$iv
        //   304: aload           item$iv$iv
        //   306: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   309: astore          16
        //   311: astore          18
        //   313: iconst_0       
        //   314: istore          $i$a$-map-JvmProtoBufUtil$getJvmMethodSignature$desc$parametersDesc$1
        //   316: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.INSTANCE:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil;
        //   319: aload           it
        //   321: aload_2         /* nameResolver */
        //   322: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.mapTypeDefault:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/String;
        //   325: dup            
        //   326: ifnull          332
        //   329: goto            335
        //   332: pop            
        //   333: aconst_null    
        //   334: areturn        
        //   335: astore          19
        //   337: aload           18
        //   339: aload           19
        //   341: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   346: pop            
        //   347: goto            283
        //   350: aload           destination$iv$iv
        //   352: checkcast       Ljava/util/List;
        //   355: astore          parametersDesc
        //   357: aload_0         /* this */
        //   358: aload_1         /* proto */
        //   359: aload_3         /* typeTable */
        //   360: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.returnType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   363: aload_2         /* nameResolver */
        //   364: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.mapTypeDefault:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/String;
        //   367: dup            
        //   368: ifnull          374
        //   371: goto            377
        //   374: pop            
        //   375: aconst_null    
        //   376: areturn        
        //   377: astore          returnTypeDesc
        //   379: new             Ljava/lang/StringBuilder;
        //   382: dup            
        //   383: invokespecial   java/lang/StringBuilder.<init>:()V
        //   386: aload           parametersDesc
        //   388: checkcast       Ljava/lang/Iterable;
        //   391: ldc             ""
        //   393: checkcast       Ljava/lang/CharSequence;
        //   396: ldc             "("
        //   398: checkcast       Ljava/lang/CharSequence;
        //   401: ldc             ")"
        //   403: checkcast       Ljava/lang/CharSequence;
        //   406: iconst_0       
        //   407: aconst_null    
        //   408: aconst_null    
        //   409: bipush          56
        //   411: aconst_null    
        //   412: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   415: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   418: aload           returnTypeDesc
        //   420: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   423: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   426: astore          desc
        //   428: new             Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method;
        //   431: dup            
        //   432: aload_2         /* nameResolver */
        //   433: iload           name
        //   435: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //   440: aload           desc
        //   442: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   445: areturn        
        //    StackMapTable: 00 0C FC 00 3C 07 00 81 43 01 FF 00 1C 00 06 07 00 02 07 00 54 07 00 92 07 00 98 00 01 00 00 FF 00 41 00 13 07 00 02 07 00 54 07 00 92 07 00 98 00 01 00 00 00 00 00 07 00 A6 00 07 00 BD 00 00 00 00 07 00 A6 00 00 FF 00 3B 00 13 07 00 02 07 00 54 07 00 92 07 00 98 00 01 00 00 00 00 00 07 00 A6 00 00 00 00 00 00 07 00 A6 00 00 FF 00 3F 00 0F 07 00 02 07 00 54 07 00 92 07 00 98 00 01 00 00 00 00 00 00 07 00 A6 00 07 00 BD 00 00 FF 00 30 00 00 00 01 07 00 DE FF 00 02 00 13 07 00 02 07 00 54 07 00 92 07 00 98 00 01 00 00 00 00 00 00 07 00 A6 00 07 00 BD 00 00 00 07 00 A6 00 01 07 00 DE FF 00 0E 00 0D 07 00 02 07 00 54 07 00 92 07 00 98 00 01 00 00 00 00 00 00 07 00 A6 00 00 FF 00 17 00 00 00 01 07 00 DE FF 00 02 00 09 00 00 07 00 92 00 00 01 00 00 07 00 D2 00 01 07 00 DE FF 00 30 00 06 00 00 07 00 92 00 00 01 00 01 07 00 DE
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
    public final JvmMemberSignature.Method getJvmConstructorSignature(@NotNull final ProtoBuf.Constructor proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable) {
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
        //    12: aload_3         /* typeTable */
        //    13: ldc             "typeTable"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_1         /* proto */
        //    19: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;
        //    22: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.constructorSignature:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    25: dup            
        //    26: ldc_w           "JvmProtoBuf.constructorSignature"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoBufUtilKt.getExtensionOrNull:(Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    35: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
        //    38: astore          signature
        //    40: aload           signature
        //    42: ifnull          67
        //    45: aload           signature
        //    47: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasName:()Z
        //    50: ifeq            67
        //    53: aload_2         /* nameResolver */
        //    54: aload           signature
        //    56: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getName:()I
        //    59: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //    64: goto            70
        //    67: ldc_w           "<init>"
        //    70: astore          name
        //    72: aload           signature
        //    74: ifnull          99
        //    77: aload           signature
        //    79: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasDesc:()Z
        //    82: ifeq            99
        //    85: aload_2         /* nameResolver */
        //    86: aload           signature
        //    88: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getDesc:()I
        //    91: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //    96: goto            262
        //    99: aload_1         /* proto */
        //   100: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getValueParameterList:()Ljava/util/List;
        //   103: dup            
        //   104: ldc             "proto.valueParameterList"
        //   106: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   109: checkcast       Ljava/lang/Iterable;
        //   112: astore          $this$map$iv
        //   114: iconst_0       
        //   115: istore          $i$f$map
        //   117: aload           $this$map$iv
        //   119: astore          9
        //   121: new             Ljava/util/ArrayList;
        //   124: dup            
        //   125: aload           $this$map$iv
        //   127: bipush          10
        //   129: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   132: invokespecial   java/util/ArrayList.<init>:(I)V
        //   135: checkcast       Ljava/util/Collection;
        //   138: astore          destination$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$mapTo
        //   143: aload           $this$mapTo$iv$iv
        //   145: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   150: astore          12
        //   152: aload           12
        //   154: invokeinterface java/util/Iterator.hasNext:()Z
        //   159: ifeq            229
        //   162: aload           12
        //   164: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   169: astore          item$iv$iv
        //   171: aload           destination$iv$iv
        //   173: aload           item$iv$iv
        //   175: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //   178: astore          14
        //   180: astore          16
        //   182: iconst_0       
        //   183: istore          $i$a$-map-JvmProtoBufUtil$getJvmConstructorSignature$desc$1
        //   185: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.INSTANCE:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil;
        //   188: aload           it
        //   190: dup            
        //   191: ldc             "it"
        //   193: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   196: aload_3         /* typeTable */
        //   197: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   200: aload_2         /* nameResolver */
        //   201: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.mapTypeDefault:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/String;
        //   204: dup            
        //   205: ifnull          211
        //   208: goto            214
        //   211: pop            
        //   212: aconst_null    
        //   213: areturn        
        //   214: astore          17
        //   216: aload           16
        //   218: aload           17
        //   220: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   225: pop            
        //   226: goto            152
        //   229: aload           destination$iv$iv
        //   231: checkcast       Ljava/util/List;
        //   234: checkcast       Ljava/lang/Iterable;
        //   237: ldc             ""
        //   239: checkcast       Ljava/lang/CharSequence;
        //   242: ldc             "("
        //   244: checkcast       Ljava/lang/CharSequence;
        //   247: ldc_w           ")V"
        //   250: checkcast       Ljava/lang/CharSequence;
        //   253: iconst_0       
        //   254: aconst_null    
        //   255: aconst_null    
        //   256: bipush          56
        //   258: aconst_null    
        //   259: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   262: astore          desc
        //   264: new             Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method;
        //   267: dup            
        //   268: aload           name
        //   270: aload           desc
        //   272: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   275: areturn        
        //    StackMapTable: 00 08 FF 00 43 00 05 00 07 01 22 07 00 92 07 00 98 07 00 81 00 00 42 07 00 DE FF 00 1C 00 06 00 07 01 22 07 00 92 07 00 98 00 07 00 DE 00 00 FF 00 34 00 0D 00 00 07 00 92 07 00 98 00 07 00 DE 00 00 00 00 07 00 A6 00 07 00 BD 00 00 FF 00 3A 00 00 00 01 07 00 DE FF 00 02 00 11 00 00 07 00 92 07 00 98 00 07 00 DE 00 00 00 00 07 00 A6 00 07 00 BD 00 00 00 07 00 A6 00 01 07 00 DE FF 00 0E 00 0B 00 00 00 00 00 07 00 DE 00 00 00 00 07 00 A6 00 00 FF 00 20 00 06 00 00 00 00 00 07 00 DE 00 01 07 00 DE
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
    public final JvmMemberSignature.Field getJvmFieldSignature(@NotNull final ProtoBuf.Property proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, final boolean requireHasFieldFlag) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)proto;
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
        Intrinsics.checkExpressionValueIsNotNull(propertySignature, "JvmProtoBuf.propertySignature");
        final JvmProtoBuf.JvmPropertySignature jvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        final JvmProtoBuf.JvmPropertySignature signature = jvmPropertySignature;
        final JvmProtoBuf.JvmFieldSignature field = signature.hasField() ? signature.getField() : null;
        if (field == null && requireHasFieldFlag) {
            return null;
        }
        final int name = (field != null && field.hasName()) ? field.getName() : proto.getName();
        String s;
        if (field != null && field.hasDesc()) {
            s = nameResolver.getString(field.getDesc());
        }
        else if ((s = this.mapTypeDefault(ProtoTypeTableUtilKt.returnType(proto, typeTable), nameResolver)) == null) {
            return null;
        }
        final String desc = s;
        return new JvmMemberSignature.Field(nameResolver.getString(name), desc);
    }
    
    private final String mapTypeDefault(final ProtoBuf.Type type, final NameResolver nameResolver) {
        return type.hasClassName() ? ClassMapperLite.mapClass(nameResolver.getQualifiedClassName(type.getClassName())) : null;
    }
    
    @JvmStatic
    public static final boolean isMovedFromInterfaceCompanion(@NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final Flags.BooleanFlagField is_MOVED_FROM_INTERFACE_COMPANION = JvmFlags.INSTANCE.getIS_MOVED_FROM_INTERFACE_COMPANION();
        final Integer extension = proto.getExtension(JvmProtoBuf.flags);
        Intrinsics.checkExpressionValueIsNotNull(extension, "proto.getExtension(JvmProtoBuf.flags)");
        final Boolean value = is_MOVED_FROM_INTERFACE_COMPANION.get(extension.intValue());
        Intrinsics.checkExpressionValueIsNotNull(value, "JvmFlags.IS_MOVED_FROM_I\u2026nsion(JvmProtoBuf.flags))");
        return value;
    }
    
    private JvmProtoBufUtil() {
    }
    
    static {
        INSTANCE = new JvmProtoBufUtil();
        final ExtensionRegistryLite p1 = ExtensionRegistryLite.newInstance();
        final int n = 0;
        JvmProtoBuf.registerAllExtensions(p1);
        final ExtensionRegistryLite extensionRegistryLite = p1;
        Intrinsics.checkExpressionValueIsNotNull(extensionRegistryLite, "ExtensionRegistryLite.ne\u2026f::registerAllExtensions)");
        EXTENSION_REGISTRY = extensionRegistryLite;
    }
}
