// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmStatic;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class BuiltinMethodsWithSpecialGenericSignature
{
    private static final List<NameAndSignature> ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
    private static final List<String> ERASED_COLLECTION_PARAMETER_SIGNATURES;
    @NotNull
    private static final List<String> ERASED_COLLECTION_PARAMETER_NAMES;
    private static final Map<NameAndSignature, TypeSafeBarrierDescription> GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP;
    private static final Map<String, TypeSafeBarrierDescription> SIGNATURE_TO_DEFAULT_VALUES_MAP;
    private static final Set<Name> ERASED_VALUE_PARAMETERS_SHORT_NAMES;
    @NotNull
    private static final Set<String> ERASED_VALUE_PARAMETERS_SIGNATURES;
    public static final BuiltinMethodsWithSpecialGenericSignature INSTANCE;
    
    private final boolean getHasErasedValueParametersInJava(@NotNull final CallableMemberDescriptor $this$hasErasedValueParametersInJava) {
        return CollectionsKt___CollectionsKt.contains(BuiltinMethodsWithSpecialGenericSignature.ERASED_VALUE_PARAMETERS_SIGNATURES, MethodSignatureMappingKt.computeJvmSignature($this$hasErasedValueParametersInJava));
    }
    
    @JvmStatic
    @Nullable
    public static final FunctionDescriptor getOverriddenBuiltinFunctionWithErasedValueParametersInJava(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        final BuiltinMethodsWithSpecialGenericSignature instance = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
        final Name name = functionDescriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "functionDescriptor.name");
        if (!instance.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            return null;
        }
        return (FunctionDescriptor)DescriptorUtilsKt.firstOverridden$default(functionDescriptor, false, (Function1)BuiltinMethodsWithSpecialGenericSignature$getOverriddenBuiltinFunctionWithErasedValueParametersInJava.BuiltinMethodsWithSpecialGenericSignature$getOverriddenBuiltinFunctionWithErasedValueParametersInJava$1.INSTANCE, 1, null);
    }
    
    public final boolean getSameAsBuiltinMethodWithErasedValueParameters(@NotNull final Name $this$sameAsBuiltinMethodWithErasedValueParameters) {
        Intrinsics.checkParameterIsNotNull($this$sameAsBuiltinMethodWithErasedValueParameters, "$this$sameAsBuiltinMethodWithErasedValueParameters");
        return BuiltinMethodsWithSpecialGenericSignature.ERASED_VALUE_PARAMETERS_SHORT_NAMES.contains($this$sameAsBuiltinMethodWithErasedValueParameters);
    }
    
    @JvmStatic
    @Nullable
    public static final SpecialSignatureInfo getSpecialSignatureInfo(@NotNull final CallableMemberDescriptor $this$getSpecialSignatureInfo) {
        Intrinsics.checkParameterIsNotNull($this$getSpecialSignatureInfo, "$this$getSpecialSignatureInfo");
        if (!BuiltinMethodsWithSpecialGenericSignature.ERASED_VALUE_PARAMETERS_SHORT_NAMES.contains($this$getSpecialSignatureInfo.getName())) {
            return null;
        }
        final CallableMemberDescriptor firstOverridden$default = DescriptorUtilsKt.firstOverridden$default($this$getSpecialSignatureInfo, false, (Function1)BuiltinMethodsWithSpecialGenericSignature$getSpecialSignatureInfo$builtinSignature.BuiltinMethodsWithSpecialGenericSignature$getSpecialSignatureInfo$builtinSignature$1.INSTANCE, 1, null);
        if (firstOverridden$default != null) {
            final String computeJvmSignature = MethodSignatureMappingKt.computeJvmSignature(firstOverridden$default);
            if (computeJvmSignature != null) {
                final String builtinSignature = computeJvmSignature;
                if (BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_SIGNATURES.contains(builtinSignature)) {
                    return SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
                }
                final TypeSafeBarrierDescription defaultValue = MapsKt__MapsKt.getValue((Map<String, ? extends TypeSafeBarrierDescription>)BuiltinMethodsWithSpecialGenericSignature.SIGNATURE_TO_DEFAULT_VALUES_MAP, builtinSignature);
                return (defaultValue == TypeSafeBarrierDescription.NULL) ? SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
            }
        }
        return null;
    }
    
    private BuiltinMethodsWithSpecialGenericSignature() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature;
        //    12: iconst_3       
        //    13: anewarray       Ljava/lang/String;
        //    16: dup            
        //    17: iconst_0       
        //    18: ldc             "containsAll"
        //    20: aastore        
        //    21: dup            
        //    22: iconst_1       
        //    23: ldc             "removeAll"
        //    25: aastore        
        //    26: dup            
        //    27: iconst_2       
        //    28: ldc             "retainAll"
        //    30: aastore        
        //    31: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //    34: checkcast       Ljava/lang/Iterable;
        //    37: astore_1        /* $this$map$iv */
        //    38: iconst_0       
        //    39: istore_2        /* $i$f$map */
        //    40: aload_1         /* $this$map$iv */
        //    41: astore_3       
        //    42: new             Ljava/util/ArrayList;
        //    45: dup            
        //    46: aload_1         /* $this$map$iv */
        //    47: bipush          10
        //    49: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    52: invokespecial   java/util/ArrayList.<init>:(I)V
        //    55: checkcast       Ljava/util/Collection;
        //    58: astore          destination$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$mapTo
        //    63: aload_3         /* $this$mapTo$iv$iv */
        //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    69: astore          6
        //    71: aload           6
        //    73: invokeinterface java/util/Iterator.hasNext:()Z
        //    78: ifeq            140
        //    81: aload           6
        //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    88: astore          item$iv$iv
        //    90: aload           destination$iv$iv
        //    92: aload           item$iv$iv
        //    94: checkcast       Ljava/lang/String;
        //    97: astore          8
        //    99: astore          16
        //   101: iconst_0       
        //   102: istore          $i$a$-map-BuiltinMethodsWithSpecialGenericSignature$ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES$1
        //   104: ldc             "java/util/Collection"
        //   106: aload           it
        //   108: ldc             "Ljava/util/Collection;"
        //   110: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   113: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   116: dup            
        //   117: ldc             "JvmPrimitiveType.BOOLEAN.desc"
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   122: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   125: astore          17
        //   127: aload           16
        //   129: aload           17
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            71
        //   140: aload           destination$iv$iv
        //   142: checkcast       Ljava/util/List;
        //   145: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   148: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   151: checkcast       Ljava/lang/Iterable;
        //   154: astore_1        /* $this$map$iv */
        //   155: iconst_0       
        //   156: istore_2        /* $i$f$map */
        //   157: aload_1         /* $this$map$iv */
        //   158: astore_3       
        //   159: new             Ljava/util/ArrayList;
        //   162: dup            
        //   163: aload_1         /* $this$map$iv */
        //   164: bipush          10
        //   166: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   169: invokespecial   java/util/ArrayList.<init>:(I)V
        //   172: checkcast       Ljava/util/Collection;
        //   175: astore          destination$iv$iv
        //   177: iconst_0       
        //   178: istore          $i$f$mapTo
        //   180: aload_3         /* $this$mapTo$iv$iv */
        //   181: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   186: astore          6
        //   188: aload           6
        //   190: invokeinterface java/util/Iterator.hasNext:()Z
        //   195: ifeq            241
        //   198: aload           6
        //   200: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   205: astore          item$iv$iv
        //   207: aload           destination$iv$iv
        //   209: aload           item$iv$iv
        //   211: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   214: astore          8
        //   216: astore          16
        //   218: iconst_0       
        //   219: istore          $i$a$-map-BuiltinMethodsWithSpecialGenericSignature$ERASED_COLLECTION_PARAMETER_SIGNATURES$1
        //   221: aload           it
        //   223: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getSignature:()Ljava/lang/String;
        //   226: astore          17
        //   228: aload           16
        //   230: aload           17
        //   232: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   237: pop            
        //   238: goto            188
        //   241: aload           destination$iv$iv
        //   243: checkcast       Ljava/util/List;
        //   246: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_SIGNATURES:Ljava/util/List;
        //   249: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   252: checkcast       Ljava/lang/Iterable;
        //   255: astore_1        /* $this$map$iv */
        //   256: iconst_0       
        //   257: istore_2        /* $i$f$map */
        //   258: aload_1         /* $this$map$iv */
        //   259: astore_3       
        //   260: new             Ljava/util/ArrayList;
        //   263: dup            
        //   264: aload_1         /* $this$map$iv */
        //   265: bipush          10
        //   267: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   270: invokespecial   java/util/ArrayList.<init>:(I)V
        //   273: checkcast       Ljava/util/Collection;
        //   276: astore          destination$iv$iv
        //   278: iconst_0       
        //   279: istore          $i$f$mapTo
        //   281: aload_3         /* $this$mapTo$iv$iv */
        //   282: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   287: astore          6
        //   289: aload           6
        //   291: invokeinterface java/util/Iterator.hasNext:()Z
        //   296: ifeq            345
        //   299: aload           6
        //   301: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   306: astore          item$iv$iv
        //   308: aload           destination$iv$iv
        //   310: aload           item$iv$iv
        //   312: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   315: astore          8
        //   317: astore          16
        //   319: iconst_0       
        //   320: istore          $i$a$-map-BuiltinMethodsWithSpecialGenericSignature$ERASED_COLLECTION_PARAMETER_NAMES$1
        //   322: aload           it
        //   324: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   327: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   330: astore          17
        //   332: aload           16
        //   334: aload           17
        //   336: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   341: pop            
        //   342: goto            289
        //   345: aload           destination$iv$iv
        //   347: checkcast       Ljava/util/List;
        //   350: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_NAMES:Ljava/util/List;
        //   353: iconst_0       
        //   354: istore_1        /* $i$f$signatures */
        //   355: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   358: astore_2       
        //   359: iconst_0       
        //   360: istore_3       
        //   361: iconst_0       
        //   362: istore          4
        //   364: aload_2        
        //   365: astore          $this$signatures
        //   367: iconst_0       
        //   368: istore          $i$a$-signatures-BuiltinMethodsWithSpecialGenericSignature$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP$1
        //   370: bipush          10
        //   372: anewarray       Lkotlin/Pair;
        //   375: dup            
        //   376: iconst_0       
        //   377: aload           $this$signatures
        //   379: ldc             "Collection"
        //   381: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   384: ldc             "contains"
        //   386: ldc             "Ljava/lang/Object;"
        //   388: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   391: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   394: dup            
        //   395: ldc             "JvmPrimitiveType.BOOLEAN.desc"
        //   397: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   400: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   403: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   406: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   409: aastore        
        //   410: dup            
        //   411: iconst_1       
        //   412: aload           $this$signatures
        //   414: ldc             "Collection"
        //   416: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   419: ldc_w           "remove"
        //   422: ldc             "Ljava/lang/Object;"
        //   424: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   427: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   430: dup            
        //   431: ldc             "JvmPrimitiveType.BOOLEAN.desc"
        //   433: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   436: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   439: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   442: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   445: aastore        
        //   446: dup            
        //   447: iconst_2       
        //   448: aload           $this$signatures
        //   450: ldc_w           "Map"
        //   453: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   456: ldc_w           "containsKey"
        //   459: ldc             "Ljava/lang/Object;"
        //   461: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   464: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   467: dup            
        //   468: ldc             "JvmPrimitiveType.BOOLEAN.desc"
        //   470: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   473: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   476: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   479: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   482: aastore        
        //   483: dup            
        //   484: iconst_3       
        //   485: aload           $this$signatures
        //   487: ldc_w           "Map"
        //   490: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   493: ldc_w           "containsValue"
        //   496: ldc             "Ljava/lang/Object;"
        //   498: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   501: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   504: dup            
        //   505: ldc             "JvmPrimitiveType.BOOLEAN.desc"
        //   507: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   510: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   513: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   516: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   519: aastore        
        //   520: dup            
        //   521: iconst_4       
        //   522: aload           $this$signatures
        //   524: ldc_w           "Map"
        //   527: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   530: ldc_w           "remove"
        //   533: ldc_w           "Ljava/lang/Object;Ljava/lang/Object;"
        //   536: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   539: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   542: dup            
        //   543: ldc             "JvmPrimitiveType.BOOLEAN.desc"
        //   545: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   548: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   551: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   554: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   557: aastore        
        //   558: dup            
        //   559: iconst_5       
        //   560: aload           $this$signatures
        //   562: ldc_w           "Map"
        //   565: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   568: ldc_w           "getOrDefault"
        //   571: ldc_w           "Ljava/lang/Object;Ljava/lang/Object;"
        //   574: ldc             "Ljava/lang/Object;"
        //   576: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   579: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   582: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   585: aastore        
        //   586: dup            
        //   587: bipush          6
        //   589: aload           $this$signatures
        //   591: ldc_w           "Map"
        //   594: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   597: ldc_w           "get"
        //   600: ldc             "Ljava/lang/Object;"
        //   602: ldc             "Ljava/lang/Object;"
        //   604: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   607: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.NULL:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   610: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   613: aastore        
        //   614: dup            
        //   615: bipush          7
        //   617: aload           $this$signatures
        //   619: ldc_w           "Map"
        //   622: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   625: ldc_w           "remove"
        //   628: ldc             "Ljava/lang/Object;"
        //   630: ldc             "Ljava/lang/Object;"
        //   632: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   635: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.NULL:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   638: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   641: aastore        
        //   642: dup            
        //   643: bipush          8
        //   645: aload           $this$signatures
        //   647: ldc_w           "List"
        //   650: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   653: ldc_w           "indexOf"
        //   656: ldc             "Ljava/lang/Object;"
        //   658: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   661: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   664: dup            
        //   665: ldc_w           "JvmPrimitiveType.INT.desc"
        //   668: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   671: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   674: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.INDEX:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   677: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   680: aastore        
        //   681: dup            
        //   682: bipush          9
        //   684: aload           $this$signatures
        //   686: ldc_w           "List"
        //   689: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   692: ldc_w           "lastIndexOf"
        //   695: ldc             "Ljava/lang/Object;"
        //   697: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   700: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   703: dup            
        //   704: ldc_w           "JvmPrimitiveType.INT.desc"
        //   707: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   710: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   713: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription.INDEX:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature$TypeSafeBarrierDescription;
        //   716: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   719: aastore        
        //   720: invokestatic    kotlin/collections/MapsKt.mapOf:([Lkotlin/Pair;)Ljava/util/Map;
        //   723: nop            
        //   724: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   727: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   730: astore_1        /* $this$mapKeys$iv */
        //   731: iconst_0       
        //   732: istore_2        /* $i$f$mapKeys */
        //   733: aload_1         /* $this$mapKeys$iv */
        //   734: astore_3       
        //   735: new             Ljava/util/LinkedHashMap;
        //   738: dup            
        //   739: aload_1         /* $this$mapKeys$iv */
        //   740: invokeinterface java/util/Map.size:()I
        //   745: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   748: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   751: checkcast       Ljava/util/Map;
        //   754: astore          destination$iv$iv
        //   756: iconst_0       
        //   757: istore          $i$f$mapKeysTo
        //   759: aload_3         /* $this$mapKeysTo$iv$iv */
        //   760: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   765: checkcast       Ljava/lang/Iterable;
        //   768: astore          $this$associateByTo$iv$iv$iv
        //   770: iconst_0       
        //   771: istore          $i$f$associateByTo
        //   773: aload           $this$associateByTo$iv$iv$iv
        //   775: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   780: astore          8
        //   782: aload           8
        //   784: invokeinterface java/util/Iterator.hasNext:()Z
        //   789: ifeq            872
        //   792: aload           8
        //   794: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   799: astore          element$iv$iv$iv
        //   801: aload           destination$iv$iv
        //   803: aload           element$iv$iv$iv
        //   805: checkcast       Ljava/util/Map$Entry;
        //   808: astore          10
        //   810: astore          16
        //   812: iconst_0       
        //   813: istore          $i$a$-mapKeys-BuiltinMethodsWithSpecialGenericSignature$SIGNATURE_TO_DEFAULT_VALUES_MAP$1
        //   815: aload           it
        //   817: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   822: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   825: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getSignature:()Ljava/lang/String;
        //   828: astore          17
        //   830: aload           16
        //   832: aload           17
        //   834: aload           element$iv$iv$iv
        //   836: checkcast       Ljava/util/Map$Entry;
        //   839: astore          12
        //   841: astore          13
        //   843: astore          14
        //   845: iconst_0       
        //   846: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv$iv
        //   848: aload           it$iv$iv
        //   850: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   855: astore          10
        //   857: aload           14
        //   859: aload           13
        //   861: aload           10
        //   863: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   868: pop            
        //   869: goto            782
        //   872: aload           destination$iv$iv
        //   874: nop            
        //   875: nop            
        //   876: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.SIGNATURE_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   879: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   882: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   887: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   890: checkcast       Ljava/lang/Iterable;
        //   893: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
        //   896: astore_1        /* allMethods */
        //   897: aload_1         /* allMethods */
        //   898: checkcast       Ljava/lang/Iterable;
        //   901: astore_2        /* $this$map$iv */
        //   902: iconst_0       
        //   903: istore_3        /* $i$f$map */
        //   904: aload_2         /* $this$map$iv */
        //   905: astore          4
        //   907: new             Ljava/util/ArrayList;
        //   910: dup            
        //   911: aload_2         /* $this$map$iv */
        //   912: bipush          10
        //   914: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   917: invokespecial   java/util/ArrayList.<init>:(I)V
        //   920: checkcast       Ljava/util/Collection;
        //   923: astore          destination$iv$iv
        //   925: iconst_0       
        //   926: istore          $i$f$mapTo
        //   928: aload           $this$mapTo$iv$iv
        //   930: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   935: astore          7
        //   937: aload           7
        //   939: invokeinterface java/util/Iterator.hasNext:()Z
        //   944: ifeq            990
        //   947: aload           7
        //   949: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   954: astore          item$iv$iv
        //   956: aload           destination$iv$iv
        //   958: aload           item$iv$iv
        //   960: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   963: astore          9
        //   965: astore          16
        //   967: iconst_0       
        //   968: istore          $i$a$-map-BuiltinMethodsWithSpecialGenericSignature$1
        //   970: aload           it
        //   972: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   975: astore          17
        //   977: aload           16
        //   979: aload           17
        //   981: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   986: pop            
        //   987: goto            937
        //   990: aload           destination$iv$iv
        //   992: checkcast       Ljava/util/List;
        //   995: checkcast       Ljava/lang/Iterable;
        //   998: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //  1001: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_VALUE_PARAMETERS_SHORT_NAMES:Ljava/util/Set;
        //  1004: aload_1         /* allMethods */
        //  1005: checkcast       Ljava/lang/Iterable;
        //  1008: astore_2        /* $this$map$iv */
        //  1009: iconst_0       
        //  1010: istore_3        /* $i$f$map */
        //  1011: aload_2         /* $this$map$iv */
        //  1012: astore          4
        //  1014: new             Ljava/util/ArrayList;
        //  1017: dup            
        //  1018: aload_2         /* $this$map$iv */
        //  1019: bipush          10
        //  1021: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1024: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1027: checkcast       Ljava/util/Collection;
        //  1030: astore          destination$iv$iv
        //  1032: iconst_0       
        //  1033: istore          $i$f$mapTo
        //  1035: aload           $this$mapTo$iv$iv
        //  1037: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1042: astore          7
        //  1044: aload           7
        //  1046: invokeinterface java/util/Iterator.hasNext:()Z
        //  1051: ifeq            1097
        //  1054: aload           7
        //  1056: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1061: astore          item$iv$iv
        //  1063: aload           destination$iv$iv
        //  1065: aload           item$iv$iv
        //  1067: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //  1070: astore          9
        //  1072: astore          16
        //  1074: iconst_0       
        //  1075: istore          $i$a$-map-BuiltinMethodsWithSpecialGenericSignature$2
        //  1077: aload           it
        //  1079: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getSignature:()Ljava/lang/String;
        //  1082: astore          17
        //  1084: aload           16
        //  1086: aload           17
        //  1088: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1093: pop            
        //  1094: goto            1044
        //  1097: aload           destination$iv$iv
        //  1099: checkcast       Ljava/util/List;
        //  1102: checkcast       Ljava/lang/Iterable;
        //  1105: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //  1108: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.ERASED_VALUE_PARAMETERS_SIGNATURES:Ljava/util/Set;
        //  1111: return         
        //    StackMapTable: 00 0C FF 00 47 00 07 00 00 00 00 07 00 B3 00 07 00 B9 00 00 F9 00 44 FD 00 2F 00 07 00 B9 F9 00 34 FD 00 2F 00 07 00 B9 F9 00 37 FF 01 B4 00 09 00 00 00 00 07 01 2A 00 00 00 07 00 B9 00 00 FF 00 59 00 05 00 00 00 00 07 01 2A 00 00 FF 00 40 00 08 00 07 00 6A 00 00 00 07 00 B3 00 07 00 B9 00 00 F9 00 34 FF 00 35 00 08 00 00 00 00 00 07 00 B3 00 07 00 B9 00 00 F9 00 34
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
    
    public enum TypeSafeBarrierDescription
    {
        NULL((Object)null), 
        INDEX((Object)(-1)), 
        FALSE((Object)false), 
        MAP_GET_OR_DEFAULT;
        
        @Nullable
        private final Object defaultValue;
        
        private TypeSafeBarrierDescription(final Object defaultValue) {
            this.defaultValue = defaultValue;
        }
        
        static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription
        {
            MAP_GET_OR_DEFAULT(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
                super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null, null);
            }
        }
    }
    
    public enum SpecialSignatureInfo
    {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false), 
        OBJECT_PARAMETER_NON_GENERIC((String)null, true), 
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);
        
        @Nullable
        private final String valueParametersSignature;
        private final boolean isObjectReplacedWithTypeParameter;
        
        private SpecialSignatureInfo(final String valueParametersSignature, final boolean isObjectReplacedWithTypeParameter) {
            this.valueParametersSignature = valueParametersSignature;
            this.isObjectReplacedWithTypeParameter = isObjectReplacedWithTypeParameter;
        }
    }
}
