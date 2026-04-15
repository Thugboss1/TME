// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collections;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.LinkedHashSet;

public final class CompanionObjectMapping
{
    private static final LinkedHashSet<ClassId> classIds;
    public static final CompanionObjectMapping INSTANCE;
    
    @NotNull
    public final Set<ClassId> allClassesWithIntrinsicCompanions() {
        final Set<Object> unmodifiableSet = (Set<Object>)Collections.unmodifiableSet((Set<? extends ClassId>)CompanionObjectMapping.classIds);
        Intrinsics.checkExpressionValueIsNotNull(unmodifiableSet, "Collections.unmodifiableSet(classIds)");
        return (Set<ClassId>)unmodifiableSet;
    }
    
    public final boolean isMappedIntrinsicCompanionObject(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        if (DescriptorUtils.isCompanionObject(classDescriptor)) {
            final Iterable $this$contains = CompanionObjectMapping.classIds;
            final ClassId classId = DescriptorUtilsKt.getClassId(classDescriptor);
            if (CollectionsKt___CollectionsKt.contains($this$contains, (classId != null) ? classId.getOuterClassId() : null)) {
                return true;
            }
        }
        return false;
    }
    
    private CompanionObjectMapping() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping;
        //    12: getstatic       kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.NUMBER_TYPES:Ljava/util/Set;
        //    15: dup            
        //    16: ldc             "PrimitiveType.NUMBER_TYPES"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: checkcast       Ljava/lang/Iterable;
        //    24: astore_1        /* $this$map$iv */
        //    25: iconst_0       
        //    26: istore_2        /* $i$f$map */
        //    27: aload_1         /* $this$map$iv */
        //    28: astore_3       
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload_1         /* $this$map$iv */
        //    34: bipush          10
        //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    39: invokespecial   java/util/ArrayList.<init>:(I)V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$mapTo
        //    50: aload_3         /* $this$mapTo$iv$iv */
        //    51: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    56: astore          6
        //    58: aload           6
        //    60: invokeinterface java/util/Iterator.hasNext:()Z
        //    65: ifeq            111
        //    68: aload           6
        //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    75: astore          item$iv$iv
        //    77: aload           destination$iv$iv
        //    79: aload           item$iv$iv
        //    81: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
        //    84: astore          8
        //    86: astore          10
        //    88: iconst_0       
        //    89: istore          $i$a$-unknown-CompanionObjectMapping$classIds$1
        //    91: aload           p1
        //    93: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getPrimitiveFqName:(Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    96: astore          11
        //    98: aload           10
        //   100: aload           11
        //   102: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   107: pop            
        //   108: goto            58
        //   111: aload           destination$iv$iv
        //   113: checkcast       Ljava/util/List;
        //   116: checkcast       Ljava/util/Collection;
        //   119: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   122: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.string:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   125: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   128: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   131: checkcast       Ljava/util/Collection;
        //   134: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   137: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames._boolean:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   140: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   143: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   146: checkcast       Ljava/util/Collection;
        //   149: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   152: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames._enum:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   155: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   158: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   161: checkcast       Ljava/lang/Iterable;
        //   164: astore_1       
        //   165: iconst_0       
        //   166: istore_2       
        //   167: new             Ljava/util/LinkedHashSet;
        //   170: dup            
        //   171: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   174: checkcast       Ljava/util/Collection;
        //   177: astore_2        /* destination$iv */
        //   178: iconst_0       
        //   179: istore_3        /* $i$f$mapTo */
        //   180: aload_1         /* $this$mapTo$iv */
        //   181: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   186: astore          4
        //   188: aload           4
        //   190: invokeinterface java/util/Iterator.hasNext:()Z
        //   195: ifeq            240
        //   198: aload           4
        //   200: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   205: astore          item$iv
        //   207: aload_2         /* destination$iv */
        //   208: aload           item$iv
        //   210: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   213: astore          6
        //   215: astore          10
        //   217: iconst_0       
        //   218: istore          $i$a$-unknown-CompanionObjectMapping$classIds$2
        //   220: aload           p1
        //   222: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   225: astore          11
        //   227: aload           10
        //   229: aload           11
        //   231: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   236: pop            
        //   237: goto            188
        //   240: aload_2         /* destination$iv */
        //   241: checkcast       Ljava/util/LinkedHashSet;
        //   244: putstatic       kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.classIds:Ljava/util/LinkedHashSet;
        //   247: return         
        //    StackMapTable: 00 04 FF 00 3A 00 07 00 00 00 00 07 00 61 00 07 00 67 00 00 F9 00 34 FF 00 4C 00 05 00 00 07 00 61 00 07 00 67 00 00 F9 00 33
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
