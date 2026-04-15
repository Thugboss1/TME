// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.jvm.functions.Function0;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

public final class RawSubstitution extends TypeSubstitution
{
    private static final JavaTypeAttributes lowerTypeAttr;
    private static final JavaTypeAttributes upperTypeAttr;
    public static final RawSubstitution INSTANCE;
    
    @NotNull
    @Override
    public TypeProjectionImpl get(@NotNull final KotlinType key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return new TypeProjectionImpl(this.eraseType(key));
    }
    
    private final KotlinType eraseType(final KotlinType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //     9: astore_2        /* declaration */
        //    10: aload_2         /* declaration */
        //    11: astore_3       
        //    12: aload_3        
        //    13: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    16: ifeq            37
        //    19: aload_0         /* this */
        //    20: aload_2         /* declaration */
        //    21: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    24: aconst_null    
        //    25: aconst_null    
        //    26: iconst_3       
        //    27: aconst_null    
        //    28: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolverKt.getErasedUpperBound$default:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    31: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.eraseType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    34: goto            204
        //    37: aload_3        
        //    38: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    41: ifeq            164
        //    44: aload_0         /* this */
        //    45: aload_1         /* type */
        //    46: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    49: aload_2         /* declaration */
        //    50: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    53: getstatic       kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.lowerTypeAttr:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.eraseInflexibleBasedOnClassDescriptor:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/Pair;
        //    59: astore          6
        //    61: aload           6
        //    63: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    69: astore          4
        //    71: aload           6
        //    73: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    76: checkcast       Ljava/lang/Boolean;
        //    79: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    82: istore          isRawL
        //    84: aload_0         /* this */
        //    85: aload_1         /* type */
        //    86: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    89: aload_2         /* declaration */
        //    90: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    93: getstatic       kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.upperTypeAttr:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //    96: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.eraseInflexibleBasedOnClassDescriptor:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/Pair;
        //    99: astore          8
        //   101: aload           8
        //   103: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   106: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   109: astore          6
        //   111: aload           8
        //   113: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   116: checkcast       Ljava/lang/Boolean;
        //   119: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   122: istore          isRawU
        //   124: iload           isRawL
        //   126: ifne            134
        //   129: iload           isRawU
        //   131: ifeq            151
        //   134: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawTypeImpl;
        //   137: dup            
        //   138: aload           lower
        //   140: aload           upper
        //   142: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawTypeImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)V
        //   145: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   148: goto            158
        //   151: aload           lower
        //   153: aload           upper
        //   155: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   158: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   161: goto            204
        //   164: new             Ljava/lang/StringBuilder;
        //   167: dup            
        //   168: invokespecial   java/lang/StringBuilder.<init>:()V
        //   171: ldc             "Unexpected declaration kind: "
        //   173: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   176: aload_2         /* declaration */
        //   177: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   180: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   183: astore          4
        //   185: iconst_0       
        //   186: istore          5
        //   188: new             Ljava/lang/IllegalStateException;
        //   191: dup            
        //   192: aload           4
        //   194: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   197: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   200: checkcast       Ljava/lang/Throwable;
        //   203: athrow         
        //   204: areturn        
        //    StackMapTable: 00 06 FD 00 25 07 00 3C 07 00 3C FF 00 60 00 07 00 00 00 00 07 00 52 00 07 00 52 00 00 10 FF 00 06 00 00 00 01 07 00 67 FE 00 05 00 00 07 00 3C FF 00 27 00 00 00 01 07 00 28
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
    
    private final Pair<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor(final SimpleType type, final ClassDescriptor declaration, final JavaTypeAttributes attr) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //     9: invokeinterface java/util/List.isEmpty:()Z
        //    14: ifeq            26
        //    17: aload_1         /* type */
        //    18: iconst_0       
        //    19: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    22: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    25: areturn        
        //    26: aload_1         /* type */
        //    27: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    30: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isArray:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    33: ifeq            112
        //    36: aload_1         /* type */
        //    37: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    40: iconst_0       
        //    41: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    46: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    49: astore          componentTypeProjection
        //    51: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //    54: dup            
        //    55: aload           componentTypeProjection
        //    57: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //    62: aload_0         /* this */
        //    63: aload           componentTypeProjection
        //    65: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    70: dup            
        //    71: ldc             "componentTypeProjection.type"
        //    73: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    76: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.eraseType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    79: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    82: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    85: astore          arguments
        //    87: aload_1         /* type */
        //    88: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    91: aload_1         /* type */
        //    92: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    95: aload           arguments
        //    97: aload_1         /* type */
        //    98: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   101: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   104: iconst_0       
        //   105: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   108: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   111: areturn        
        //   112: aload_1         /* type */
        //   113: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   116: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   119: ifeq            155
        //   122: new             Ljava/lang/StringBuilder;
        //   125: dup            
        //   126: invokespecial   java/lang/StringBuilder.<init>:()V
        //   129: ldc             "Raw error type: "
        //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   134: aload_1         /* type */
        //   135: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   138: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   141: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   144: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.createErrorType:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   147: iconst_0       
        //   148: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   151: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   154: areturn        
        //   155: aload_1         /* type */
        //   156: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   159: aload_1         /* type */
        //   160: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   163: aload_1         /* type */
        //   164: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   167: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   172: dup            
        //   173: ldc             "type.constructor.parameters"
        //   175: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   178: checkcast       Ljava/lang/Iterable;
        //   181: astore          4
        //   183: astore          14
        //   185: astore          13
        //   187: iconst_0       
        //   188: istore          $i$f$map
        //   190: aload           $this$map$iv
        //   192: astore          6
        //   194: new             Ljava/util/ArrayList;
        //   197: dup            
        //   198: aload           $this$map$iv
        //   200: bipush          10
        //   202: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   205: invokespecial   java/util/ArrayList.<init>:(I)V
        //   208: checkcast       Ljava/util/Collection;
        //   211: astore          destination$iv$iv
        //   213: iconst_0       
        //   214: istore          $i$f$mapTo
        //   216: aload           $this$mapTo$iv$iv
        //   218: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   223: astore          9
        //   225: aload           9
        //   227: invokeinterface java/util/Iterator.hasNext:()Z
        //   232: ifeq            292
        //   235: aload           9
        //   237: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   242: astore          item$iv$iv
        //   244: aload           destination$iv$iv
        //   246: aload           item$iv$iv
        //   248: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   251: astore          11
        //   253: astore          15
        //   255: iconst_0       
        //   256: istore          $i$a$-map-RawSubstitution$eraseInflexibleBasedOnClassDescriptor$1
        //   258: getstatic       kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution;
        //   261: aload           parameter
        //   263: dup            
        //   264: ldc_w           "parameter"
        //   267: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   270: aload_3         /* attr */
        //   271: aconst_null    
        //   272: iconst_4       
        //   273: aconst_null    
        //   274: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.computeProjection$default:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   277: astore          16
        //   279: aload           15
        //   281: aload           16
        //   283: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   288: pop            
        //   289: goto            225
        //   292: aload           destination$iv$iv
        //   294: checkcast       Ljava/util/List;
        //   297: astore          15
        //   299: aload           13
        //   301: aload           14
        //   303: aload           15
        //   305: aload_1         /* type */
        //   306: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   309: aload_2         /* declaration */
        //   310: getstatic       kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution;
        //   313: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   316: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getMemberScope:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   321: dup            
        //   322: ldc_w           "declaration.getMemberScope(RawSubstitution)"
        //   325: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   328: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   331: iconst_1       
        //   332: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   335: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   338: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/Pair<Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/lang/Boolean;>;
        //    StackMapTable: 00 05 1A FF 00 55 00 04 00 07 00 52 07 00 3E 07 00 D5 00 00 2A FF 00 45 00 0F 00 07 00 52 07 00 3E 07 00 D5 00 00 00 07 00 F1 00 07 00 F7 00 00 00 07 00 F9 07 00 2E 00 00 FF 00 42 00 0F 00 07 00 52 07 00 3E 00 00 00 00 07 00 F1 00 00 00 00 00 07 00 F9 07 00 2E 00 00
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
    public final TypeProjection computeProjection(@NotNull final TypeParameterDescriptor parameter, @NotNull final JavaTypeAttributes attr, @NotNull final KotlinType erasedUpperBound) {
        Intrinsics.checkParameterIsNotNull(parameter, "parameter");
        Intrinsics.checkParameterIsNotNull(attr, "attr");
        Intrinsics.checkParameterIsNotNull(erasedUpperBound, "erasedUpperBound");
        return switch (RawSubstitution$WhenMappings.$EnumSwitchMapping$0[attr.getFlexibility().ordinal()]) {
            case 1 -> new TypeProjectionImpl(Variance.INVARIANT, erasedUpperBound);
            case 2,  3 -> {
                if (!parameter.getVariance().getAllowsOutPosition()) {
                    yield new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtilsKt.getBuiltIns(parameter).getNothingType());
                }
                final List<TypeParameterDescriptor> parameters = erasedUpperBound.getConstructor().getParameters();
                Intrinsics.checkExpressionValueIsNotNull(parameters, "erasedUpperBound.constructor.parameters");
                yield parameters.isEmpty() ? JavaTypeResolverKt.makeStarProjection(parameter, attr) : new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound);
            }
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    private RawSubstitution() {
    }
    
    static {
        INSTANCE = new RawSubstitution();
        lowerTypeAttr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        upperTypeAttr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }
}
