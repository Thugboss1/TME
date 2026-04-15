// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import kotlin.Function;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003¨\u0006\u0004" }, d2 = { "reflect", "Lkotlin/reflect/KFunction;", "R", "Lkotlin/Function;", "kotlin-reflection" })
public final class ReflectLambdaKt
{
    @Nullable
    public static final <R> KFunction<R> reflect(@NotNull final Function<? extends R> $this$reflect) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$reflect"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$reflect */
        //     7: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    10: ldc             Lkotlin/Metadata;.class
        //    12: invokevirtual   java/lang/Class.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
        //    15: checkcast       Lkotlin/Metadata;
        //    18: dup            
        //    19: ifnull          25
        //    22: goto            28
        //    25: pop            
        //    26: aconst_null    
        //    27: areturn        
        //    28: astore_1        /* annotation */
        //    29: aload_1         /* annotation */
        //    30: invokeinterface kotlin/Metadata.d1:()[Ljava/lang/String;
        //    35: astore_3       
        //    36: iconst_0       
        //    37: istore          4
        //    39: iconst_0       
        //    40: istore          5
        //    42: aload_3        
        //    43: astore          p1
        //    45: iconst_0       
        //    46: istore          $i$a$-unknown-ReflectLambdaKt$reflect$data$1
        //    48: aload           p1
        //    50: astore          8
        //    52: iconst_0       
        //    53: istore          9
        //    55: aload           8
        //    57: arraylength    
        //    58: ifne            65
        //    61: iconst_1       
        //    62: goto            66
        //    65: iconst_0       
        //    66: ifne            73
        //    69: aload_3        
        //    70: goto            74
        //    73: aconst_null    
        //    74: dup            
        //    75: ifnull          81
        //    78: goto            84
        //    81: pop            
        //    82: aconst_null    
        //    83: areturn        
        //    84: astore_2        /* data */
        //    85: aload_2         /* data */
        //    86: aload_1         /* annotation */
        //    87: invokeinterface kotlin/Metadata.d2:()[Ljava/lang/String;
        //    92: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.readFunctionDataFrom:([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;
        //    95: astore          5
        //    97: aload           5
        //    99: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   102: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;
        //   105: astore_3       
        //   106: aload           5
        //   108: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   111: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //   114: astore          proto
        //   116: new             Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   119: dup            
        //   120: aload_1         /* annotation */
        //   121: invokeinterface kotlin/Metadata.mv:()[I
        //   126: aload_1         /* annotation */
        //   127: invokeinterface kotlin/Metadata.xi:()I
        //   132: bipush          8
        //   134: iand           
        //   135: ifeq            142
        //   138: iconst_1       
        //   139: goto            143
        //   142: iconst_0       
        //   143: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion.<init>:([IZ)V
        //   146: astore          metadataVersion
        //   148: aload_0         /* $this$reflect */
        //   149: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   152: aload           proto
        //   154: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   157: aload_3         /* nameResolver */
        //   158: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   161: new             Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   164: dup            
        //   165: aload           proto
        //   167: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
        //   170: dup            
        //   171: ldc             "proto.typeTable"
        //   173: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   176: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.<init>:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;)V
        //   179: aload           metadataVersion
        //   181: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;
        //   184: getstatic       kotlin/reflect/jvm/ReflectLambdaKt$reflect$descriptor$1.INSTANCE:Lkotlin/reflect/jvm/ReflectLambdaKt$reflect$descriptor$1;
        //   187: checkcast       Lkotlin/jvm/functions/Function2;
        //   190: invokestatic    kotlin/reflect/jvm/internal/UtilKt.deserializeToDescriptor:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   193: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   196: dup            
        //   197: ifnull          203
        //   200: goto            206
        //   203: pop            
        //   204: aconst_null    
        //   205: areturn        
        //   206: astore          descriptor
        //   208: new             Lkotlin/reflect/jvm/internal/KFunctionImpl;
        //   211: dup            
        //   212: getstatic       kotlin/reflect/jvm/internal/EmptyContainerForLocal.INSTANCE:Lkotlin/reflect/jvm/internal/EmptyContainerForLocal;
        //   215: checkcast       Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   218: aload           descriptor
        //   220: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   223: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.<init>:(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)V
        //   226: checkcast       Lkotlin/reflect/KFunction;
        //   229: areturn        
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lkotlin/Function<+TR;>;)Lkotlin/reflect/KFunction<TR;>;
        //    StackMapTable: 00 0C FF 00 19 00 00 00 01 07 00 29 FF 00 02 00 01 07 00 31 00 01 07 00 29 FE 00 24 07 00 29 00 07 00 36 40 01 F9 00 06 40 07 00 36 FF 00 06 00 00 00 01 07 00 36 FF 00 02 00 02 07 00 31 07 00 29 00 01 07 00 36 FF 00 39 00 05 07 00 31 00 00 07 00 46 07 00 4B 00 03 08 00 74 08 00 74 07 00 56 FF 00 00 00 05 07 00 31 00 00 07 00 46 07 00 4B 00 04 08 00 74 08 00 74 07 00 56 01 FF 00 3B 00 00 00 01 07 00 7C 42 07 00 7C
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
}
