// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Map;

public final class ProtoBasedClassDataFinder implements ClassDataFinder
{
    private final Map<ClassId, ProtoBuf.Class> classIdToProto;
    private final NameResolver nameResolver;
    private final BinaryVersion metadataVersion;
    private final Function1<ClassId, SourceElement> classSource;
    
    @NotNull
    public final Collection<ClassId> getAllClassIds() {
        return this.classIdToProto.keySet();
    }
    
    @Nullable
    @Override
    public ClassData findClassData(@NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        final ProtoBuf.Class class1 = this.classIdToProto.get(classId);
        if (class1 != null) {
            final ProtoBuf.Class classProto = class1;
            return new ClassData(this.nameResolver, classProto, this.metadataVersion, this.classSource.invoke(classId));
        }
        return null;
    }
    
    public ProtoBasedClassDataFinder(@NotNull final ProtoBuf.PackageFragment proto, @NotNull final NameResolver nameResolver, @NotNull final BinaryVersion metadataVersion, @NotNull final Function1<? super ClassId, ? extends SourceElement> classSource) {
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
        //    12: aload_3         /* metadataVersion */
        //    13: ldc             "metadataVersion"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           classSource
        //    20: ldc             "classSource"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* this */
        //    26: invokespecial   java/lang/Object.<init>:()V
        //    29: aload_0         /* this */
        //    30: aload_2         /* nameResolver */
        //    31: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.nameResolver:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //    34: aload_0         /* this */
        //    35: aload_3         /* metadataVersion */
        //    36: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.metadataVersion:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;
        //    39: aload_0         /* this */
        //    40: aload           classSource
        //    42: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.classSource:Lkotlin/jvm/functions/Function1;
        //    45: aload_0         /* this */
        //    46: aload_1         /* proto */
        //    47: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.getClass_List:()Ljava/util/List;
        //    50: dup            
        //    51: ldc             "proto.class_List"
        //    53: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          5
        //    61: astore          15
        //    63: iconst_0       
        //    64: istore          $i$f$associateBy
        //    66: aload           $this$associateBy$iv
        //    68: bipush          10
        //    70: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    73: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    76: bipush          16
        //    78: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    81: istore          capacity$iv
        //    83: aload           $this$associateBy$iv
        //    85: astore          8
        //    87: new             Ljava/util/LinkedHashMap;
        //    90: dup            
        //    91: iload           capacity$iv
        //    93: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    96: checkcast       Ljava/util/Map;
        //    99: astore          destination$iv$iv
        //   101: iconst_0       
        //   102: istore          $i$f$associateByTo
        //   104: aload           $this$associateByTo$iv$iv
        //   106: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   111: astore          11
        //   113: aload           11
        //   115: invokeinterface java/util/Iterator.hasNext:()Z
        //   120: ifeq            181
        //   123: aload           11
        //   125: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   130: astore          element$iv$iv
        //   132: aload           destination$iv$iv
        //   134: aload           element$iv$iv
        //   136: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //   139: astore          13
        //   141: astore          16
        //   143: iconst_0       
        //   144: istore          $i$a$-associateBy-ProtoBasedClassDataFinder$classIdToProto$1
        //   146: aload_0         /* this */
        //   147: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.nameResolver:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   150: aload           klass
        //   152: dup            
        //   153: ldc             "klass"
        //   155: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   158: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFqName:()I
        //   161: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   164: astore          17
        //   166: aload           16
        //   168: aload           17
        //   170: aload           element$iv$iv
        //   172: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   177: pop            
        //   178: goto            113
        //   181: aload           destination$iv$iv
        //   183: nop            
        //   184: astore          16
        //   186: aload           15
        //   188: aload           16
        //   190: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.classIdToProto:Ljava/util/Map;
        //   193: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/ClassId;+Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;>;)V
        //    StackMapTable: 00 02 FF 00 71 00 10 07 00 02 00 00 00 00 00 00 00 00 07 00 18 00 07 00 7C 00 00 00 07 00 02 00 00 FF 00 43 00 10 00 00 00 00 00 00 00 00 00 07 00 18 00 00 00 00 00 07 00 02 00 00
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
