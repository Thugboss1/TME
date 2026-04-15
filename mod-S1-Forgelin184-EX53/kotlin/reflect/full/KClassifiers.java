// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import kotlin.SinceKotlin;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.KTypeImpl;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.KClassifierImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import java.lang.annotation.Annotation;
import kotlin.reflect.KTypeProjection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClassifier;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\u001a.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a6\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015" }, d2 = { "starProjectedType", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "starProjectedType$annotations", "(Lkotlin/reflect/KClassifier;)V", "getStarProjectedType", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KType;", "createKotlinType", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "typeAnnotations", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;", "typeConstructor", "Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "nullable", "", "createType", "annotations", "", "kotlin-reflection" })
@JvmName(name = "KClassifiers")
public final class KClassifiers
{
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final KType createType(@NotNull final KClassifier $this$createType, @NotNull final List<KTypeProjection> arguments, final boolean nullable, @NotNull final List<? extends Annotation> annotations) {
        Intrinsics.checkParameterIsNotNull($this$createType, "$this$createType");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Object o = $this$createType;
        if (!($this$createType instanceof KClassifierImpl)) {
            o = null;
        }
        final KClassifierImpl kClassifierImpl = (KClassifierImpl)o;
        if (kClassifierImpl != null) {
            final ClassifierDescriptor descriptor2 = kClassifierImpl.getDescriptor();
            if (descriptor2 != null) {
                final ClassifierDescriptor descriptor = descriptor2;
                final TypeConstructor typeConstructor2 = descriptor.getTypeConstructor();
                Intrinsics.checkExpressionValueIsNotNull(typeConstructor2, "descriptor.typeConstructor");
                final TypeConstructor typeConstructor = typeConstructor2;
                final List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
                Intrinsics.checkExpressionValueIsNotNull(parameters2, "typeConstructor.parameters");
                final List parameters = parameters2;
                if (parameters.size() != arguments.size()) {
                    throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
                }
                final Annotations typeAnnotations = annotations.isEmpty() ? Annotations.Companion.getEMPTY() : Annotations.Companion.getEMPTY();
                final SimpleType kotlinType = createKotlinType(typeAnnotations, typeConstructor, arguments, nullable);
                return new KTypeImpl(kotlinType, (Function0<? extends Type>)new KClassifiers$createType.KClassifiers$createType$1($this$createType));
            }
        }
        throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + $this$createType + " (" + $this$createType.getClass() + ')');
    }
    
    private static final SimpleType createKotlinType(final Annotations typeAnnotations, final TypeConstructor typeConstructor, final List<KTypeProjection> arguments, final boolean nullable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //     6: dup            
        //     7: ldc             "typeConstructor.parameters"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: astore          parameters
        //    14: aload_0         /* typeAnnotations */
        //    15: aload_1         /* typeConstructor */
        //    16: aload_2         /* arguments */
        //    17: checkcast       Ljava/lang/Iterable;
        //    20: astore          5
        //    22: astore          22
        //    24: astore          21
        //    26: iconst_0       
        //    27: istore          $i$f$mapIndexed
        //    29: aload           $this$mapIndexed$iv
        //    31: astore          7
        //    33: new             Ljava/util/ArrayList;
        //    36: dup            
        //    37: aload           $this$mapIndexed$iv
        //    39: bipush          10
        //    41: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    44: invokespecial   java/util/ArrayList.<init>:(I)V
        //    47: checkcast       Ljava/util/Collection;
        //    50: astore          destination$iv$iv
        //    52: iconst_0       
        //    53: istore          $i$f$mapIndexedTo
        //    55: iconst_0       
        //    56: istore          index$iv$iv
        //    58: aload           $this$mapIndexedTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          11
        //    67: aload           11
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            331
        //    77: aload           11
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          item$iv$iv
        //    86: aload           destination$iv$iv
        //    88: iload           index$iv$iv
        //    90: iinc            index$iv$iv, 1
        //    93: istore          13
        //    95: astore          14
        //    97: iconst_0       
        //    98: istore          15
        //   100: iload           13
        //   102: ifge            108
        //   105: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   108: iload           13
        //   110: istore          16
        //   112: aload           14
        //   114: iload           16
        //   116: aload           item$iv$iv
        //   118: checkcast       Lkotlin/reflect/KTypeProjection;
        //   121: astore          17
        //   123: istore          18
        //   125: astore          23
        //   127: iconst_0       
        //   128: istore          $i$a$-mapIndexed-KClassifiers$createKotlinType$1
        //   130: aload           typeProjection
        //   132: invokevirtual   kotlin/reflect/KTypeProjection.getType:()Lkotlin/reflect/KType;
        //   135: checkcast       Lkotlin/reflect/jvm/internal/KTypeImpl;
        //   138: dup            
        //   139: ifnull          148
        //   142: invokevirtual   kotlin/reflect/jvm/internal/KTypeImpl.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   145: goto            150
        //   148: pop            
        //   149: aconst_null    
        //   150: astore          type
        //   152: aload           typeProjection
        //   154: invokevirtual   kotlin/reflect/KTypeProjection.getVariance:()Lkotlin/reflect/KVariance;
        //   157: dup            
        //   158: ifnonnull       165
        //   161: pop            
        //   162: goto            275
        //   165: getstatic       kotlin/reflect/full/KClassifiers$WhenMappings.$EnumSwitchMapping$0:[I
        //   168: swap           
        //   169: invokevirtual   kotlin/reflect/KVariance.ordinal:()I
        //   172: iaload         
        //   173: tableswitch {
        //                2: 200
        //                3: 225
        //                4: 250
        //          default: 307
        //        }
        //   200: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   203: dup            
        //   204: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   207: aload           type
        //   209: dup            
        //   210: ifnonnull       216
        //   213: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   216: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   219: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   222: goto            315
        //   225: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   228: dup            
        //   229: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   232: aload           type
        //   234: dup            
        //   235: ifnonnull       241
        //   238: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   241: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   244: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   247: goto            315
        //   250: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   253: dup            
        //   254: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   257: aload           type
        //   259: dup            
        //   260: ifnonnull       266
        //   263: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   266: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   269: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   272: goto            315
        //   275: new             Lkotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   278: dup            
        //   279: aload           parameters
        //   281: iload           index
        //   283: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   288: dup            
        //   289: ldc_w           "parameters[index]"
        //   292: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   295: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   298: invokespecial   kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   301: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   304: goto            315
        //   307: new             Lkotlin/NoWhenBranchMatchedException;
        //   310: dup            
        //   311: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   314: athrow         
        //   315: nop            
        //   316: astore          24
        //   318: aload           23
        //   320: aload           24
        //   322: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   327: pop            
        //   328: goto            67
        //   331: aload           destination$iv$iv
        //   333: checkcast       Ljava/util/List;
        //   336: astore          23
        //   338: aload           21
        //   340: aload           22
        //   342: aload           23
        //   344: iload_3         /* nullable */
        //   345: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   348: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List<Lkotlin/reflect/KTypeProjection;>;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    StackMapTable: 00 0F FF 00 43 00 17 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 00 07 00 8F 07 00 73 00 00 FF 00 28 00 17 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 07 00 04 01 07 00 C5 00 00 00 00 00 00 07 00 8F 07 00 73 00 00 FF 00 27 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 07 00 D7 01 00 00 07 00 8F 07 00 73 07 00 C5 00 01 07 00 9E 41 07 00 A0 FF 00 0E 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 07 00 A0 07 00 8F 07 00 73 07 00 C5 00 01 07 00 E4 22 FF 00 0F 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 00 07 00 8F 07 00 73 07 00 C5 00 04 08 00 C8 08 00 C8 07 00 F1 07 00 A0 FF 00 08 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 07 00 A0 07 00 8F 07 00 73 07 00 C5 00 00 FF 00 0F 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 00 07 00 8F 07 00 73 07 00 C5 00 04 08 00 E1 08 00 E1 07 00 F1 07 00 A0 FF 00 08 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 07 00 A0 07 00 8F 07 00 73 07 00 C5 00 00 FF 00 0F 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 00 07 00 8F 07 00 73 07 00 C5 00 04 08 00 FA 08 00 FA 07 00 F1 07 00 A0 FF 00 08 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 01 00 00 07 00 8F 07 00 73 07 00 C5 00 00 FF 00 1F 00 00 00 00 FF 00 07 00 18 00 00 00 01 07 00 66 00 00 00 07 00 C5 00 01 07 00 CB 00 00 00 00 00 00 00 00 00 07 00 8F 07 00 73 07 00 C5 00 01 07 00 FD FF 00 0F 00 17 00 00 00 01 00 00 00 00 07 00 C5 00 00 00 00 00 00 00 00 00 00 00 00 07 00 8F 07 00 73 00 00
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
    public static final KType getStarProjectedType(@NotNull final KClassifier $this$starProjectedType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$starProjectedType"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$starProjectedType */
        //     8: dup            
        //     9: instanceof      Lkotlin/reflect/jvm/internal/KClassifierImpl;
        //    12: ifne            17
        //    15: pop            
        //    16: aconst_null    
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassifierImpl;
        //    20: dup            
        //    21: ifnull          36
        //    24: invokeinterface kotlin/reflect/jvm/internal/KClassifierImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    29: dup            
        //    30: ifnull          36
        //    33: goto            48
        //    36: pop            
        //    37: aload_0         /* $this$starProjectedType */
        //    38: aconst_null    
        //    39: iconst_0       
        //    40: aconst_null    
        //    41: bipush          7
        //    43: aconst_null    
        //    44: invokestatic    kotlin/reflect/full/KClassifiers.createType$default:(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)Lkotlin/reflect/KType;
        //    47: areturn        
        //    48: astore_1        /* descriptor */
        //    49: aload_1         /* descriptor */
        //    50: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    55: dup            
        //    56: ldc             "descriptor.typeConstructor"
        //    58: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    61: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    66: dup            
        //    67: ldc_w           "descriptor.typeConstructor.parameters"
        //    70: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    73: astore_2        /* typeParameters */
        //    74: aload_2         /* typeParameters */
        //    75: invokeinterface java/util/List.isEmpty:()Z
        //    80: ifeq            94
        //    83: aload_0         /* $this$starProjectedType */
        //    84: aconst_null    
        //    85: iconst_0       
        //    86: aconst_null    
        //    87: bipush          7
        //    89: aconst_null    
        //    90: invokestatic    kotlin/reflect/full/KClassifiers.createType$default:(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)Lkotlin/reflect/KType;
        //    93: areturn        
        //    94: aload_0         /* $this$starProjectedType */
        //    95: aload_2         /* typeParameters */
        //    96: checkcast       Ljava/lang/Iterable;
        //    99: astore_3       
        //   100: astore          12
        //   102: iconst_0       
        //   103: istore          $i$f$map
        //   105: aload_3         /* $this$map$iv */
        //   106: astore          5
        //   108: new             Ljava/util/ArrayList;
        //   111: dup            
        //   112: aload_3         /* $this$map$iv */
        //   113: bipush          10
        //   115: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   118: invokespecial   java/util/ArrayList.<init>:(I)V
        //   121: checkcast       Ljava/util/Collection;
        //   124: astore          destination$iv$iv
        //   126: iconst_0       
        //   127: istore          $i$f$mapTo
        //   129: aload           $this$mapTo$iv$iv
        //   131: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   136: astore          8
        //   138: aload           8
        //   140: invokeinterface java/util/Iterator.hasNext:()Z
        //   145: ifeq            192
        //   148: aload           8
        //   150: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   155: astore          item$iv$iv
        //   157: aload           destination$iv$iv
        //   159: aload           item$iv$iv
        //   161: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   164: astore          10
        //   166: astore          13
        //   168: iconst_0       
        //   169: istore          $i$a$-map-KClassifiers$starProjectedType$1
        //   171: getstatic       kotlin/reflect/KTypeProjection.Companion:Lkotlin/reflect/KTypeProjection$Companion;
        //   174: invokevirtual   kotlin/reflect/KTypeProjection$Companion.getSTAR:()Lkotlin/reflect/KTypeProjection;
        //   177: astore          14
        //   179: aload           13
        //   181: aload           14
        //   183: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   188: pop            
        //   189: goto            138
        //   192: aload           destination$iv$iv
        //   194: checkcast       Ljava/util/List;
        //   197: astore          13
        //   199: aload           12
        //   201: aload           13
        //   203: iconst_0       
        //   204: aconst_null    
        //   205: bipush          6
        //   207: aconst_null    
        //   208: invokestatic    kotlin/reflect/full/KClassifiers.createType$default:(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)Lkotlin/reflect/KType;
        //   211: areturn        
        //    StackMapTable: 00 06 51 07 00 3D 52 07 00 04 4B 07 00 68 FD 00 2D 00 07 00 66 FF 00 2B 00 0D 00 00 00 00 00 00 07 00 C5 00 07 00 CB 00 00 00 07 00 3D 00 00 FF 00 35 00 0D 00 00 00 00 00 00 07 00 C5 00 00 00 00 00 07 00 3D 00 00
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
