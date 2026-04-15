// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;

public final class TypeTable
{
    @NotNull
    private final List<ProtoBuf.Type> types;
    
    @NotNull
    public final ProtoBuf.Type get(final int index) {
        return this.types.get(index);
    }
    
    public TypeTable(@NotNull final ProtoBuf.TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "typeTable"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_0         /* this */
        //    12: astore_2       
        //    13: astore          26
        //    15: iconst_0       
        //    16: istore_3       
        //    17: iconst_0       
        //    18: istore          4
        //    20: aload_2        
        //    21: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //    24: astore          $this$run
        //    26: iconst_0       
        //    27: istore          $i$a$-run-TypeTable$types$1
        //    29: aload_1         /* typeTable */
        //    30: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.getTypeList:()Ljava/util/List;
        //    33: astore          originalTypes
        //    35: aload_1         /* typeTable */
        //    36: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.hasFirstNullable:()Z
        //    39: ifeq            214
        //    42: aload_1         /* typeTable */
        //    43: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.getFirstNullable:()I
        //    46: istore          firstNullable
        //    48: aload_1         /* typeTable */
        //    49: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.getTypeList:()Ljava/util/List;
        //    52: dup            
        //    53: ldc             "typeTable.typeList"
        //    55: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    58: checkcast       Ljava/lang/Iterable;
        //    61: astore          $this$mapIndexed$iv
        //    63: iconst_0       
        //    64: istore          $i$f$mapIndexed
        //    66: aload           $this$mapIndexed$iv
        //    68: astore          11
        //    70: new             Ljava/util/ArrayList;
        //    73: dup            
        //    74: aload           $this$mapIndexed$iv
        //    76: bipush          10
        //    78: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    81: invokespecial   java/util/ArrayList.<init>:(I)V
        //    84: checkcast       Ljava/util/Collection;
        //    87: astore          destination$iv$iv
        //    89: iconst_0       
        //    90: istore          $i$f$mapIndexedTo
        //    92: iconst_0       
        //    93: istore          index$iv$iv
        //    95: aload           $this$mapIndexedTo$iv$iv
        //    97: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   102: astore          15
        //   104: aload           15
        //   106: invokeinterface java/util/Iterator.hasNext:()Z
        //   111: ifeq            206
        //   114: aload           15
        //   116: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   121: astore          item$iv$iv
        //   123: aload           destination$iv$iv
        //   125: iload           index$iv$iv
        //   127: iinc            index$iv$iv, 1
        //   130: istore          17
        //   132: astore          18
        //   134: iconst_0       
        //   135: istore          19
        //   137: iload           17
        //   139: ifge            145
        //   142: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   145: iload           17
        //   147: istore          20
        //   149: aload           18
        //   151: iload           20
        //   153: aload           item$iv$iv
        //   155: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   158: astore          21
        //   160: istore          22
        //   162: astore          23
        //   164: iconst_0       
        //   165: istore          $i$a$-mapIndexed-TypeTable$types$1$1
        //   167: iload           i
        //   169: iload           firstNullable
        //   171: if_icmplt       189
        //   174: aload           type
        //   176: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
        //   179: iconst_1       
        //   180: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.setNullable:(Z)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
        //   183: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.build:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   186: goto            191
        //   189: aload           type
        //   191: astore          25
        //   193: aload           23
        //   195: aload           25
        //   197: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   202: pop            
        //   203: goto            104
        //   206: aload           destination$iv$iv
        //   208: checkcast       Ljava/util/List;
        //   211: goto            222
        //   214: aload           originalTypes
        //   216: dup            
        //   217: ldc             "originalTypes"
        //   219: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: nop            
        //   223: astore          27
        //   225: aload           26
        //   227: aload           27
        //   229: putfield        kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.types:Ljava/util/List;
        //   232: return         
        //    StackMapTable: 00 07 FF 00 68 00 1B 00 00 00 00 00 00 00 00 01 00 00 00 07 00 47 00 01 07 00 4D 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 28 00 1B 00 00 00 00 00 00 00 00 01 00 00 00 07 00 47 00 01 07 00 4D 07 00 04 01 07 00 47 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 2B 00 1B 00 00 00 00 00 00 00 00 01 00 00 00 07 00 47 00 01 07 00 4D 00 00 00 00 00 07 00 14 00 07 00 47 00 00 07 00 02 00 00 FF 00 01 00 1B 00 00 00 00 00 00 00 00 01 00 00 00 07 00 47 00 01 07 00 4D 00 00 00 00 00 00 00 07 00 47 00 00 07 00 02 00 01 07 00 14 FF 00 0E 00 1B 00 00 00 00 00 00 00 00 00 00 00 00 07 00 47 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 07 00 1B 00 00 00 00 00 00 00 07 00 0F 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 07 00 1B 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 0F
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
