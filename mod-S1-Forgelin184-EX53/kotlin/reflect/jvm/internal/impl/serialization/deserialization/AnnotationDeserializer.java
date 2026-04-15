// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.collections.IntIterator;
import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class AnnotationDeserializer
{
    private final ModuleDescriptor module;
    private final NotFoundClasses notFoundClasses;
    
    private final KotlinBuiltIns getBuiltIns() {
        return this.module.getBuiltIns();
    }
    
    @NotNull
    public final AnnotationDescriptor deserializeAnnotation(@NotNull final ProtoBuf.Annotation proto, @NotNull final NameResolver nameResolver) {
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
        //    12: aload_0         /* this */
        //    13: aload_2         /* nameResolver */
        //    14: aload_1         /* proto */
        //    15: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.getId:()I
        //    18: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    21: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.resolveClass:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    24: astore_3        /* annotationClass */
        //    25: invokestatic    kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //    28: astore          arguments
        //    30: aload_1         /* proto */
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.getArgumentCount:()I
        //    34: ifeq            376
        //    37: aload_3         /* annotationClass */
        //    38: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    41: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.isError:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    44: ifne            376
        //    47: aload_3         /* annotationClass */
        //    48: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    51: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.isAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    54: ifeq            376
        //    57: aload_3         /* annotationClass */
        //    58: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getConstructors:()Ljava/util/Collection;
        //    63: dup            
        //    64: ldc             "annotationClass.constructors"
        //    66: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: invokestatic    kotlin/collections/CollectionsKt.singleOrNull:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //    78: astore          constructor
        //    80: aload           constructor
        //    82: ifnull          376
        //    85: aload           constructor
        //    87: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //    92: dup            
        //    93: ldc             "constructor.valueParameters"
        //    95: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    98: checkcast       Ljava/lang/Iterable;
        //   101: astore          $this$associateBy$iv
        //   103: iconst_0       
        //   104: istore          $i$f$associateBy
        //   106: aload           $this$associateBy$iv
        //   108: bipush          10
        //   110: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   113: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   116: bipush          16
        //   118: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   121: istore          capacity$iv
        //   123: aload           $this$associateBy$iv
        //   125: astore          10
        //   127: new             Ljava/util/LinkedHashMap;
        //   130: dup            
        //   131: iload           capacity$iv
        //   133: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   136: checkcast       Ljava/util/Map;
        //   139: astore          destination$iv$iv
        //   141: iconst_0       
        //   142: istore          $i$f$associateByTo
        //   144: aload           $this$associateByTo$iv$iv
        //   146: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   151: astore          13
        //   153: aload           13
        //   155: invokeinterface java/util/Iterator.hasNext:()Z
        //   160: ifeq            216
        //   163: aload           13
        //   165: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   170: astore          element$iv$iv
        //   172: aload           destination$iv$iv
        //   174: aload           element$iv$iv
        //   176: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   179: astore          15
        //   181: astore          25
        //   183: iconst_0       
        //   184: istore          $i$a$-associateBy-AnnotationDeserializer$deserializeAnnotation$parameterByName$1
        //   186: aload           it
        //   188: dup            
        //   189: ldc             "it"
        //   191: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   194: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   199: astore          26
        //   201: aload           25
        //   203: aload           26
        //   205: aload           element$iv$iv
        //   207: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   212: pop            
        //   213: goto            153
        //   216: aload           destination$iv$iv
        //   218: nop            
        //   219: astore          parameterByName
        //   221: aload_1         /* proto */
        //   222: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.getArgumentList:()Ljava/util/List;
        //   225: dup            
        //   226: ldc             "proto.argumentList"
        //   228: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   231: checkcast       Ljava/lang/Iterable;
        //   234: astore          $this$mapNotNull$iv
        //   236: iconst_0       
        //   237: istore          $i$f$mapNotNull
        //   239: aload           $this$mapNotNull$iv
        //   241: astore          9
        //   243: new             Ljava/util/ArrayList;
        //   246: dup            
        //   247: invokespecial   java/util/ArrayList.<init>:()V
        //   250: checkcast       Ljava/util/Collection;
        //   253: astore          destination$iv$iv
        //   255: iconst_0       
        //   256: istore          $i$f$mapNotNullTo
        //   258: aload           $this$mapNotNullTo$iv$iv
        //   260: astore          $this$forEach$iv$iv$iv
        //   262: iconst_0       
        //   263: istore          $i$f$forEach
        //   265: aload           $this$forEach$iv$iv$iv
        //   267: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   272: astore          14
        //   274: aload           14
        //   276: invokeinterface java/util/Iterator.hasNext:()Z
        //   281: ifeq            362
        //   284: aload           14
        //   286: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   291: astore          element$iv$iv$iv
        //   293: aload           element$iv$iv$iv
        //   295: astore          element$iv$iv
        //   297: iconst_0       
        //   298: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   300: aload           element$iv$iv
        //   302: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument;
        //   305: astore          it
        //   307: iconst_0       
        //   308: istore          $i$a$-mapNotNull-AnnotationDeserializer$deserializeAnnotation$1
        //   310: aload_0         /* this */
        //   311: aload           it
        //   313: dup            
        //   314: ldc             "it"
        //   316: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   319: aload           parameterByName
        //   321: aload_2         /* nameResolver */
        //   322: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.resolveArgument:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument;Ljava/util/Map;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/Pair;
        //   325: dup            
        //   326: ifnull          357
        //   329: astore          20
        //   331: iconst_0       
        //   332: istore          21
        //   334: iconst_0       
        //   335: istore          22
        //   337: aload           20
        //   339: astore          it$iv$iv
        //   341: iconst_0       
        //   342: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   344: aload           destination$iv$iv
        //   346: aload           it$iv$iv
        //   348: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   353: pop            
        //   354: goto            358
        //   357: pop            
        //   358: nop            
        //   359: goto            274
        //   362: nop            
        //   363: aload           destination$iv$iv
        //   365: checkcast       Ljava/util/List;
        //   368: checkcast       Ljava/lang/Iterable;
        //   371: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   374: astore          arguments
        //   376: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl;
        //   379: dup            
        //   380: aload_3         /* annotationClass */
        //   381: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   386: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   389: aload           arguments
        //   391: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   394: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/Map;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   397: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   400: areturn        
        //    StackMapTable: 00 07 FF 00 99 00 0E 07 00 02 07 00 22 07 00 7D 07 00 48 00 00 00 00 00 00 00 07 00 77 00 07 00 7F 00 00 F9 00 3E FF 00 39 00 0F 07 00 02 00 07 00 7D 07 00 48 00 00 07 00 77 00 00 00 07 00 9F 00 00 00 07 00 7F 00 00 F7 00 52 07 00 AB 00 FF 00 03 00 0B 00 00 00 07 00 48 00 00 00 00 00 00 07 00 9F 00 00 FF 00 0D 00 05 00 00 00 07 00 48 07 00 77 00 00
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
    
    private final Pair<Name, ConstantValue<?>> resolveArgument(final ProtoBuf.Annotation.Argument proto, final Map<Name, ? extends ValueParameterDescriptor> parameterByName, final NameResolver nameResolver) {
        final ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)parameterByName.get(NameResolverUtilKt.getName(nameResolver, proto.getNameId()));
        if (valueParameterDescriptor != null) {
            final ValueParameterDescriptor parameter = valueParameterDescriptor;
            final Name name = NameResolverUtilKt.getName(nameResolver, proto.getNameId());
            final KotlinType type = parameter.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "parameter.type");
            final ProtoBuf.Annotation.Argument.Value value = proto.getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, "proto.value");
            return new Pair<Name, ConstantValue<?>>(name, this.resolveValueAndCheckExpectedType(type, value, nameResolver));
        }
        return null;
    }
    
    private final ConstantValue<?> resolveValueAndCheckExpectedType(final KotlinType expectedType, final ProtoBuf.Annotation.Argument.Value value, final NameResolver nameResolver) {
        final ConstantValue it;
        final ConstantValue constantValue = it = this.resolveValue(expectedType, value, nameResolver);
        final int n = 0;
        ConstantValue constantValue2 = this.doesValueConformToExpectedType(it, expectedType, value) ? constantValue : null;
        if (constantValue2 == null) {
            constantValue2 = ErrorValue.Companion.create("Unexpected argument value: actual type " + value.getType() + " != expected type " + expectedType);
        }
        return constantValue2;
    }
    
    @NotNull
    public final ConstantValue<?> resolveValue(@NotNull final KotlinType expectedType, @NotNull final ProtoBuf.Annotation.Argument.Value value, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "expectedType"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* value */
        //     8: ldc_w           "value"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* nameResolver */
        //    15: ldc             "nameResolver"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_UNSIGNED:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //    23: aload_2         /* value */
        //    24: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getFlags:()I
        //    27: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //    30: dup            
        //    31: ldc_w           "Flags.IS_UNSIGNED.get(value.flags)"
        //    34: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    37: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    40: istore          isUnsigned
        //    42: aload_2         /* value */
        //    43: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getType:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type;
        //    46: dup            
        //    47: ifnonnull       54
        //    50: pop            
        //    51: goto            713
        //    54: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer$WhenMappings.$EnumSwitchMapping$0:[I
        //    57: swap           
        //    58: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type.ordinal:()I
        //    61: iaload         
        //    62: tableswitch {
        //                2: 128
        //                3: 189
        //                4: 208
        //                5: 269
        //                6: 329
        //                7: 388
        //                8: 405
        //                9: 422
        //               10: 449
        //               11: 472
        //               12: 497
        //               13: 526
        //               14: 555
        //          default: 713
        //        }
        //   128: aload_0         /* this */
        //   129: aload_2         /* value */
        //   130: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   133: l2i            
        //   134: i2b            
        //   135: istore          6
        //   137: astore          this_$iv
        //   139: iconst_0       
        //   140: istore          $i$f$letIf
        //   142: iload           isUnsigned
        //   144: ifeq            166
        //   147: iload           $this$letIf$iv
        //   149: istore          p1
        //   151: iconst_0       
        //   152: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$1
        //   154: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/UByteValue;
        //   157: dup            
        //   158: iload           p1
        //   160: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/UByteValue.<init>:(B)V
        //   163: goto            182
        //   166: iload           $this$letIf$iv
        //   168: istore          p1
        //   170: iconst_0       
        //   171: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$2
        //   173: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/ByteValue;
        //   176: dup            
        //   177: iload           p1
        //   179: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/ByteValue.<init>:(B)V
        //   182: nop            
        //   183: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   186: goto            772
        //   189: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/CharValue;
        //   192: dup            
        //   193: aload_2         /* value */
        //   194: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   197: l2i            
        //   198: i2c            
        //   199: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/CharValue.<init>:(C)V
        //   202: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   205: goto            772
        //   208: aload_0         /* this */
        //   209: aload_2         /* value */
        //   210: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   213: l2i            
        //   214: i2s            
        //   215: istore          6
        //   217: astore          this_$iv
        //   219: iconst_0       
        //   220: istore          $i$f$letIf
        //   222: iload           isUnsigned
        //   224: ifeq            246
        //   227: iload           $this$letIf$iv
        //   229: istore          p1
        //   231: iconst_0       
        //   232: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$3
        //   234: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/UShortValue;
        //   237: dup            
        //   238: iload           p1
        //   240: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/UShortValue.<init>:(S)V
        //   243: goto            262
        //   246: iload           $this$letIf$iv
        //   248: istore          p1
        //   250: iconst_0       
        //   251: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$4
        //   253: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/ShortValue;
        //   256: dup            
        //   257: iload           p1
        //   259: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/ShortValue.<init>:(S)V
        //   262: nop            
        //   263: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   266: goto            772
        //   269: aload_0         /* this */
        //   270: aload_2         /* value */
        //   271: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   274: l2i            
        //   275: istore          6
        //   277: astore          this_$iv
        //   279: iconst_0       
        //   280: istore          $i$f$letIf
        //   282: iload           isUnsigned
        //   284: ifeq            306
        //   287: iload           $this$letIf$iv
        //   289: istore          p1
        //   291: iconst_0       
        //   292: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$5
        //   294: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/UIntValue;
        //   297: dup            
        //   298: iload           p1
        //   300: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/UIntValue.<init>:(I)V
        //   303: goto            322
        //   306: iload           $this$letIf$iv
        //   308: istore          p1
        //   310: iconst_0       
        //   311: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$6
        //   313: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntValue;
        //   316: dup            
        //   317: iload           p1
        //   319: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/IntValue.<init>:(I)V
        //   322: nop            
        //   323: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   326: goto            772
        //   329: aload_0         /* this */
        //   330: aload_2         /* value */
        //   331: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   334: lstore          6
        //   336: astore          this_$iv
        //   338: iconst_0       
        //   339: istore          $i$f$letIf
        //   341: iload           isUnsigned
        //   343: ifeq            365
        //   346: lload           $this$letIf$iv
        //   348: lstore          p1
        //   350: iconst_0       
        //   351: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$7
        //   353: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/ULongValue;
        //   356: dup            
        //   357: lload           p1
        //   359: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/ULongValue.<init>:(J)V
        //   362: goto            381
        //   365: lload           $this$letIf$iv
        //   367: lstore          p1
        //   369: iconst_0       
        //   370: istore          $i$a$-unknown-AnnotationDeserializer$resolveValue$8
        //   372: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/LongValue;
        //   375: dup            
        //   376: lload           p1
        //   378: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/LongValue.<init>:(J)V
        //   381: nop            
        //   382: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   385: goto            772
        //   388: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/FloatValue;
        //   391: dup            
        //   392: aload_2         /* value */
        //   393: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getFloatValue:()F
        //   396: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/FloatValue.<init>:(F)V
        //   399: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   402: goto            772
        //   405: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/DoubleValue;
        //   408: dup            
        //   409: aload_2         /* value */
        //   410: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getDoubleValue:()D
        //   413: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/DoubleValue.<init>:(D)V
        //   416: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   419: goto            772
        //   422: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/BooleanValue;
        //   425: dup            
        //   426: aload_2         /* value */
        //   427: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   430: lconst_0       
        //   431: lcmp           
        //   432: ifeq            439
        //   435: iconst_1       
        //   436: goto            440
        //   439: iconst_0       
        //   440: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/BooleanValue.<init>:(Z)V
        //   443: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   446: goto            772
        //   449: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/StringValue;
        //   452: dup            
        //   453: aload_3         /* nameResolver */
        //   454: aload_2         /* value */
        //   455: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getStringValue:()I
        //   458: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //   463: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue.<init>:(Ljava/lang/String;)V
        //   466: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   469: goto            772
        //   472: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue;
        //   475: dup            
        //   476: aload_3         /* nameResolver */
        //   477: aload_2         /* value */
        //   478: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getClassId:()I
        //   481: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   484: aload_2         /* value */
        //   485: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getArrayDimensionCount:()I
        //   488: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;I)V
        //   491: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   494: goto            772
        //   497: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   500: dup            
        //   501: aload_3         /* nameResolver */
        //   502: aload_2         /* value */
        //   503: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getClassId:()I
        //   506: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   509: aload_3         /* nameResolver */
        //   510: aload_2         /* value */
        //   511: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getEnumValueId:()I
        //   514: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   517: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //   520: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   523: goto            772
        //   526: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue;
        //   529: dup            
        //   530: aload_0         /* this */
        //   531: aload_2         /* value */
        //   532: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getAnnotation:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   535: dup            
        //   536: ldc_w           "value.annotation"
        //   539: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   542: aload_3         /* nameResolver */
        //   543: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   546: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)V
        //   549: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   552: goto            772
        //   555: getstatic       kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.INSTANCE:Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory;
        //   558: aload_2         /* value */
        //   559: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getArrayElementList:()Ljava/util/List;
        //   562: dup            
        //   563: ldc_w           "value.arrayElementList"
        //   566: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   569: checkcast       Ljava/lang/Iterable;
        //   572: astore          5
        //   574: astore          15
        //   576: iconst_0       
        //   577: istore          $i$f$map
        //   579: aload           $this$map$iv
        //   581: astore          8
        //   583: new             Ljava/util/ArrayList;
        //   586: dup            
        //   587: aload           $this$map$iv
        //   589: bipush          10
        //   591: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   594: invokespecial   java/util/ArrayList.<init>:(I)V
        //   597: checkcast       Ljava/util/Collection;
        //   600: astore          destination$iv$iv
        //   602: iconst_0       
        //   603: istore          $i$f$mapTo
        //   605: aload           $this$mapTo$iv$iv
        //   607: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   612: astore          11
        //   614: aload           11
        //   616: invokeinterface java/util/Iterator.hasNext:()Z
        //   621: ifeq            692
        //   624: aload           11
        //   626: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   631: astore          item$iv$iv
        //   633: aload           destination$iv$iv
        //   635: aload           item$iv$iv
        //   637: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;
        //   640: astore          13
        //   642: astore          16
        //   644: iconst_0       
        //   645: istore          $i$a$-map-AnnotationDeserializer$resolveValue$9
        //   647: aload_0         /* this */
        //   648: aload_0         /* this */
        //   649: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   652: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   655: dup            
        //   656: ldc_w           "builtIns.anyType"
        //   659: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   662: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   665: aload           it
        //   667: dup            
        //   668: ldc             "it"
        //   670: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   673: aload_3         /* nameResolver */
        //   674: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.resolveValue:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   677: astore          17
        //   679: aload           16
        //   681: aload           17
        //   683: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   688: pop            
        //   689: goto            614
        //   692: aload           destination$iv$iv
        //   694: checkcast       Ljava/util/List;
        //   697: astore          16
        //   699: aload           15
        //   701: aload           16
        //   703: aload_1         /* expectedType */
        //   704: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.createArrayValue:(Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   707: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   710: goto            772
        //   713: new             Ljava/lang/StringBuilder;
        //   716: dup            
        //   717: invokespecial   java/lang/StringBuilder.<init>:()V
        //   720: ldc_w           "Unsupported annotation argument type: "
        //   723: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   726: aload_2         /* value */
        //   727: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getType:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type;
        //   730: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   733: ldc_w           " (expected "
        //   736: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   739: aload_1         /* expectedType */
        //   740: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   743: bipush          41
        //   745: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   748: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   751: astore          5
        //   753: iconst_0       
        //   754: istore          6
        //   756: new             Ljava/lang/IllegalStateException;
        //   759: dup            
        //   760: aload           5
        //   762: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   765: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   768: checkcast       Ljava/lang/Throwable;
        //   771: athrow         
        //   772: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;
        //    StackMapTable: 00 1C FF 00 36 00 05 07 00 02 07 00 B9 07 01 0D 07 00 7D 01 00 01 07 01 4F FF 00 49 00 05 07 00 02 00 07 01 0D 00 01 00 00 FF 00 25 00 07 00 00 00 00 00 00 01 00 00 FF 00 0F 00 00 00 01 07 01 0F FE 00 06 00 00 07 01 0D FF 00 12 00 05 07 00 02 00 07 01 0D 00 01 00 00 FF 00 25 00 07 00 00 00 00 00 00 01 00 00 FF 00 0F 00 00 00 01 07 01 0F FF 00 06 00 05 07 00 02 00 07 01 0D 00 01 00 00 FF 00 24 00 07 00 00 00 00 00 00 01 00 00 FF 00 0F 00 00 00 01 07 01 0F FF 00 06 00 05 07 00 02 00 07 01 0D 00 01 00 00 FF 00 23 00 07 00 00 00 00 00 00 04 00 00 FF 00 0F 00 00 00 01 07 01 0F FE 00 06 00 00 07 01 0D 10 10 FF 00 10 00 00 00 02 08 01 A6 08 01 A6 FF 00 00 00 00 00 03 08 01 A6 08 01 A6 01 FF 00 08 00 04 00 00 07 01 0D 07 00 7D 00 00 16 18 FF 00 1C 00 04 07 00 02 00 07 01 0D 07 00 7D 00 00 FF 00 1C 00 04 07 00 02 07 00 B9 07 01 0D 07 00 7D 00 00 FF 00 3A 00 10 07 00 02 07 00 B9 00 07 00 7D 00 00 00 00 00 07 00 9F 00 07 00 7F 00 00 00 07 01 C3 00 00 FF 00 4D 00 10 00 07 00 B9 00 00 00 00 00 00 00 07 00 9F 00 00 00 00 00 07 01 C3 00 00 FF 00 14 00 03 00 07 00 B9 07 01 0D 00 00 FF 00 3A 00 00 00 01 07 01 0F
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
    
    private final boolean doesValueConformToExpectedType(final ConstantValue<?> result, final KotlinType expectedType, final ProtoBuf.Annotation.Argument.Value value) {
        final ProtoBuf.Annotation.Argument.Value.Type type = value.getType();
        if (type != null) {
            switch (AnnotationDeserializer$WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
                case 1: {
                    ClassifierDescriptor declarationDescriptor;
                    if (!((declarationDescriptor = expectedType.getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
                        declarationDescriptor = null;
                    }
                    final ClassDescriptor expectedClass = (ClassDescriptor)declarationDescriptor;
                    return expectedClass == null || KotlinBuiltIns.isKClass(expectedClass);
                }
                case 2: {
                    if (!(result instanceof ArrayValue) || ((ConstantValue<List>)result).getValue().size() != value.getArrayElementList().size()) {
                        final int n = 0;
                        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + result).toString());
                    }
                    final KotlinType arrayElementType = this.getBuiltIns().getArrayElementType(expectedType);
                    Intrinsics.checkExpressionValueIsNotNull(arrayElementType, "builtIns.getArrayElementType(expectedType)");
                    final KotlinType expectedElementType = arrayElementType;
                    final Iterable $this$all$iv = CollectionsKt__CollectionsKt.getIndices(((ConstantValue<Collection<?>>)result).getValue());
                    final int $i$f$all = 0;
                    if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                        return true;
                    }
                    final Iterator iterator = $this$all$iv.iterator();
                    while (iterator.hasNext()) {
                        final int i;
                        final int element$iv = i = ((IntIterator)iterator).nextInt();
                        final int n2 = 0;
                        final ConstantValue result2 = ((ConstantValue<List<ConstantValue>>)result).getValue().get(i);
                        final KotlinType expectedType2 = expectedElementType;
                        final ProtoBuf.Annotation.Argument.Value arrayElement = value.getArrayElement(i);
                        Intrinsics.checkExpressionValueIsNotNull(arrayElement, "value.getArrayElement(i)");
                        if (!this.doesValueConformToExpectedType(result2, expectedType2, arrayElement)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return Intrinsics.areEqual(result.getType(this.module), expectedType);
    }
    
    private final ClassDescriptor resolveClass(final ClassId classId) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, classId, this.notFoundClasses);
    }
    
    public AnnotationDeserializer(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(notFoundClasses, "notFoundClasses");
        this.module = module;
        this.notFoundClasses = notFoundClasses;
    }
}
