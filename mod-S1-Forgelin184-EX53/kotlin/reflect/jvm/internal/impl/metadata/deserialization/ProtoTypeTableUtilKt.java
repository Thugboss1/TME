// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeOrBuilder;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class ProtoTypeTableUtilKt
{
    @NotNull
    public static final List<ProtoBuf.Type> supertypes(@NotNull final ProtoBuf.Class $this$supertypes, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$supertypes"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$supertypes */
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getSupertypeList:()Ljava/util/List;
        //    16: astore_2       
        //    17: iconst_0       
        //    18: istore_3       
        //    19: iconst_0       
        //    20: istore          4
        //    22: aload_2        
        //    23: checkcast       Ljava/util/Collection;
        //    26: astore          p1
        //    28: iconst_0       
        //    29: istore          $i$a$-unknown-ProtoTypeTableUtilKt$supertypes$1
        //    31: aload           p1
        //    33: astore          7
        //    35: iconst_0       
        //    36: istore          8
        //    38: aload           7
        //    40: invokeinterface java/util/Collection.isEmpty:()Z
        //    45: ifne            52
        //    48: iconst_1       
        //    49: goto            53
        //    52: iconst_0       
        //    53: ifeq            60
        //    56: aload_2        
        //    57: goto            61
        //    60: aconst_null    
        //    61: dup            
        //    62: ifnull          68
        //    65: goto            186
        //    68: pop            
        //    69: aload_0         /* $this$supertypes */
        //    70: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getSupertypeIdList:()Ljava/util/List;
        //    73: dup            
        //    74: ldc             "supertypeIdList"
        //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: checkcast       Ljava/lang/Iterable;
        //    82: astore_2        /* $this$map$iv */
        //    83: iconst_0       
        //    84: istore_3        /* $i$f$map */
        //    85: aload_2         /* $this$map$iv */
        //    86: astore          4
        //    88: new             Ljava/util/ArrayList;
        //    91: dup            
        //    92: aload_2         /* $this$map$iv */
        //    93: bipush          10
        //    95: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    98: invokespecial   java/util/ArrayList.<init>:(I)V
        //   101: checkcast       Ljava/util/Collection;
        //   104: astore          destination$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$mapTo
        //   109: aload           $this$mapTo$iv$iv
        //   111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   116: astore          7
        //   118: aload           7
        //   120: invokeinterface java/util/Iterator.hasNext:()Z
        //   125: ifeq            181
        //   128: aload           7
        //   130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   135: astore          item$iv$iv
        //   137: aload           destination$iv$iv
        //   139: aload           item$iv$iv
        //   141: checkcast       Ljava/lang/Integer;
        //   144: astore          9
        //   146: astore          11
        //   148: iconst_0       
        //   149: istore          $i$a$-map-ProtoTypeTableUtilKt$supertypes$2
        //   151: aload_1         /* typeTable */
        //   152: aload           it
        //   154: dup            
        //   155: ldc             "it"
        //   157: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   160: invokevirtual   java/lang/Integer.intValue:()I
        //   163: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   166: astore          12
        //   168: aload           11
        //   170: aload           12
        //   172: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   177: pop            
        //   178: goto            118
        //   181: aload           destination$iv$iv
        //   183: checkcast       Ljava/util/List;
        //   186: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 08 FC 00 34 07 00 20 40 01 FA 00 06 40 07 00 20 46 07 00 20 FF 00 31 00 08 00 07 00 3C 00 00 00 07 00 1A 00 07 00 3E 00 00 FF 00 3E 00 06 00 00 00 00 00 07 00 1A 00 00 FF 00 04 00 00 00 01 07 00 20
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
    public static final ProtoBuf.Type type(@NotNull final ProtoBuf.Type.Argument $this$type, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$type, "$this$type");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$type.hasType() ? $this$type.getType() : ($this$type.hasTypeId() ? typeTable.get($this$type.getTypeId()) : null));
    }
    
    @Nullable
    public static final ProtoBuf.Type flexibleUpperBound(@NotNull final ProtoBuf.Type $this$flexibleUpperBound, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$flexibleUpperBound, "$this$flexibleUpperBound");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$flexibleUpperBound.hasFlexibleUpperBound() ? $this$flexibleUpperBound.getFlexibleUpperBound() : ($this$flexibleUpperBound.hasFlexibleUpperBoundId() ? typeTable.get($this$flexibleUpperBound.getFlexibleUpperBoundId()) : null));
    }
    
    @NotNull
    public static final List<ProtoBuf.Type> upperBounds(@NotNull final ProtoBuf.TypeParameter $this$upperBounds, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$upperBounds"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$upperBounds */
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getUpperBoundList:()Ljava/util/List;
        //    16: astore_2       
        //    17: iconst_0       
        //    18: istore_3       
        //    19: iconst_0       
        //    20: istore          4
        //    22: aload_2        
        //    23: checkcast       Ljava/util/Collection;
        //    26: astore          p1
        //    28: iconst_0       
        //    29: istore          $i$a$-unknown-ProtoTypeTableUtilKt$upperBounds$1
        //    31: aload           p1
        //    33: astore          7
        //    35: iconst_0       
        //    36: istore          8
        //    38: aload           7
        //    40: invokeinterface java/util/Collection.isEmpty:()Z
        //    45: ifne            52
        //    48: iconst_1       
        //    49: goto            53
        //    52: iconst_0       
        //    53: ifeq            60
        //    56: aload_2        
        //    57: goto            61
        //    60: aconst_null    
        //    61: dup            
        //    62: ifnull          68
        //    65: goto            186
        //    68: pop            
        //    69: aload_0         /* $this$upperBounds */
        //    70: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getUpperBoundIdList:()Ljava/util/List;
        //    73: dup            
        //    74: ldc             "upperBoundIdList"
        //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: checkcast       Ljava/lang/Iterable;
        //    82: astore_2        /* $this$map$iv */
        //    83: iconst_0       
        //    84: istore_3        /* $i$f$map */
        //    85: aload_2         /* $this$map$iv */
        //    86: astore          4
        //    88: new             Ljava/util/ArrayList;
        //    91: dup            
        //    92: aload_2         /* $this$map$iv */
        //    93: bipush          10
        //    95: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    98: invokespecial   java/util/ArrayList.<init>:(I)V
        //   101: checkcast       Ljava/util/Collection;
        //   104: astore          destination$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$mapTo
        //   109: aload           $this$mapTo$iv$iv
        //   111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   116: astore          7
        //   118: aload           7
        //   120: invokeinterface java/util/Iterator.hasNext:()Z
        //   125: ifeq            181
        //   128: aload           7
        //   130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   135: astore          item$iv$iv
        //   137: aload           destination$iv$iv
        //   139: aload           item$iv$iv
        //   141: checkcast       Ljava/lang/Integer;
        //   144: astore          9
        //   146: astore          11
        //   148: iconst_0       
        //   149: istore          $i$a$-map-ProtoTypeTableUtilKt$upperBounds$2
        //   151: aload_1         /* typeTable */
        //   152: aload           it
        //   154: dup            
        //   155: ldc             "it"
        //   157: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   160: invokevirtual   java/lang/Integer.intValue:()I
        //   163: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   166: astore          12
        //   168: aload           11
        //   170: aload           12
        //   172: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   177: pop            
        //   178: goto            118
        //   181: aload           destination$iv$iv
        //   183: checkcast       Ljava/util/List;
        //   186: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 08 FC 00 34 07 00 20 40 01 FA 00 06 40 07 00 20 46 07 00 20 FF 00 31 00 08 00 07 00 3C 00 00 00 07 00 1A 00 07 00 3E 00 00 FF 00 3E 00 06 00 00 00 00 00 07 00 1A 00 00 FF 00 04 00 00 00 01 07 00 20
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
    public static final ProtoBuf.Type returnType(@NotNull final ProtoBuf.Function $this$returnType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$returnType, "$this$returnType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        ProtoBuf$TypeOrBuilder protoBuf$TypeOrBuilder;
        if ($this$returnType.hasReturnType()) {
            Intrinsics.checkExpressionValueIsNotNull(protoBuf$TypeOrBuilder = $this$returnType.getReturnType(), "returnType");
        }
        else {
            if (!$this$returnType.hasReturnTypeId()) {
                throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
            }
            protoBuf$TypeOrBuilder = typeTable.get($this$returnType.getReturnTypeId());
        }
        return (ProtoBuf.Type)protoBuf$TypeOrBuilder;
    }
    
    public static final boolean hasReceiver(@NotNull final ProtoBuf.Function $this$hasReceiver) {
        Intrinsics.checkParameterIsNotNull($this$hasReceiver, "$this$hasReceiver");
        return $this$hasReceiver.hasReceiverType() || $this$hasReceiver.hasReceiverTypeId();
    }
    
    @Nullable
    public static final ProtoBuf.Type receiverType(@NotNull final ProtoBuf.Function $this$receiverType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$receiverType, "$this$receiverType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$receiverType.hasReceiverType() ? $this$receiverType.getReceiverType() : ($this$receiverType.hasReceiverTypeId() ? typeTable.get($this$receiverType.getReceiverTypeId()) : null));
    }
    
    @NotNull
    public static final ProtoBuf.Type returnType(@NotNull final ProtoBuf.Property $this$returnType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$returnType, "$this$returnType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        ProtoBuf$TypeOrBuilder protoBuf$TypeOrBuilder;
        if ($this$returnType.hasReturnType()) {
            Intrinsics.checkExpressionValueIsNotNull(protoBuf$TypeOrBuilder = $this$returnType.getReturnType(), "returnType");
        }
        else {
            if (!$this$returnType.hasReturnTypeId()) {
                throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
            }
            protoBuf$TypeOrBuilder = typeTable.get($this$returnType.getReturnTypeId());
        }
        return (ProtoBuf.Type)protoBuf$TypeOrBuilder;
    }
    
    public static final boolean hasReceiver(@NotNull final ProtoBuf.Property $this$hasReceiver) {
        Intrinsics.checkParameterIsNotNull($this$hasReceiver, "$this$hasReceiver");
        return $this$hasReceiver.hasReceiverType() || $this$hasReceiver.hasReceiverTypeId();
    }
    
    @Nullable
    public static final ProtoBuf.Type receiverType(@NotNull final ProtoBuf.Property $this$receiverType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$receiverType, "$this$receiverType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$receiverType.hasReceiverType() ? $this$receiverType.getReceiverType() : ($this$receiverType.hasReceiverTypeId() ? typeTable.get($this$receiverType.getReceiverTypeId()) : null));
    }
    
    @NotNull
    public static final ProtoBuf.Type type(@NotNull final ProtoBuf.ValueParameter $this$type, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$type, "$this$type");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        ProtoBuf$TypeOrBuilder protoBuf$TypeOrBuilder;
        if ($this$type.hasType()) {
            Intrinsics.checkExpressionValueIsNotNull(protoBuf$TypeOrBuilder = $this$type.getType(), "type");
        }
        else {
            if (!$this$type.hasTypeId()) {
                throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
            }
            protoBuf$TypeOrBuilder = typeTable.get($this$type.getTypeId());
        }
        return (ProtoBuf.Type)protoBuf$TypeOrBuilder;
    }
    
    @Nullable
    public static final ProtoBuf.Type varargElementType(@NotNull final ProtoBuf.ValueParameter $this$varargElementType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$varargElementType, "$this$varargElementType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$varargElementType.hasVarargElementType() ? $this$varargElementType.getVarargElementType() : ($this$varargElementType.hasVarargElementTypeId() ? typeTable.get($this$varargElementType.getVarargElementTypeId()) : null));
    }
    
    @Nullable
    public static final ProtoBuf.Type outerType(@NotNull final ProtoBuf.Type $this$outerType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$outerType, "$this$outerType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$outerType.hasOuterType() ? $this$outerType.getOuterType() : ($this$outerType.hasOuterTypeId() ? typeTable.get($this$outerType.getOuterTypeId()) : null));
    }
    
    @Nullable
    public static final ProtoBuf.Type abbreviatedType(@NotNull final ProtoBuf.Type $this$abbreviatedType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$abbreviatedType, "$this$abbreviatedType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        return (ProtoBuf.Type)($this$abbreviatedType.hasAbbreviatedType() ? $this$abbreviatedType.getAbbreviatedType() : ($this$abbreviatedType.hasAbbreviatedTypeId() ? typeTable.get($this$abbreviatedType.getAbbreviatedTypeId()) : null));
    }
    
    @NotNull
    public static final ProtoBuf.Type underlyingType(@NotNull final ProtoBuf.TypeAlias $this$underlyingType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$underlyingType, "$this$underlyingType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        ProtoBuf$TypeOrBuilder protoBuf$TypeOrBuilder;
        if ($this$underlyingType.hasUnderlyingType()) {
            Intrinsics.checkExpressionValueIsNotNull(protoBuf$TypeOrBuilder = $this$underlyingType.getUnderlyingType(), "underlyingType");
        }
        else {
            if (!$this$underlyingType.hasUnderlyingTypeId()) {
                throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
            }
            protoBuf$TypeOrBuilder = typeTable.get($this$underlyingType.getUnderlyingTypeId());
        }
        return (ProtoBuf.Type)protoBuf$TypeOrBuilder;
    }
    
    @NotNull
    public static final ProtoBuf.Type expandedType(@NotNull final ProtoBuf.TypeAlias $this$expandedType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkParameterIsNotNull($this$expandedType, "$this$expandedType");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        ProtoBuf$TypeOrBuilder protoBuf$TypeOrBuilder;
        if ($this$expandedType.hasExpandedType()) {
            Intrinsics.checkExpressionValueIsNotNull(protoBuf$TypeOrBuilder = $this$expandedType.getExpandedType(), "expandedType");
        }
        else {
            if (!$this$expandedType.hasExpandedTypeId()) {
                throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
            }
            protoBuf$TypeOrBuilder = typeTable.get($this$expandedType.getExpandedTypeId());
        }
        return (ProtoBuf.Type)protoBuf$TypeOrBuilder;
    }
}
