// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;

public final class BuiltinMethodsWithDifferentJvmName
{
    private static final NameAndSignature REMOVE_AT_NAME_AND_SIGNATURE;
    private static final Map<NameAndSignature, Name> NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP;
    private static final Map<String, Name> SIGNATURE_TO_JVM_REPRESENTATION_NAME;
    @NotNull
    private static final List<Name> ORIGINAL_SHORT_NAMES;
    private static final Map<Name, List<Name>> JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
    public static final BuiltinMethodsWithDifferentJvmName INSTANCE;
    
    @NotNull
    public final List<Name> getORIGINAL_SHORT_NAMES() {
        return BuiltinMethodsWithDifferentJvmName.ORIGINAL_SHORT_NAMES;
    }
    
    public final boolean getSameAsRenamedInJvmBuiltin(@NotNull final Name $this$sameAsRenamedInJvmBuiltin) {
        Intrinsics.checkParameterIsNotNull($this$sameAsRenamedInJvmBuiltin, "$this$sameAsRenamedInJvmBuiltin");
        return BuiltinMethodsWithDifferentJvmName.ORIGINAL_SHORT_NAMES.contains($this$sameAsRenamedInJvmBuiltin);
    }
    
    @Nullable
    public final Name getJvmName(@NotNull final SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        final Map<String, Name> signature_TO_JVM_REPRESENTATION_NAME = BuiltinMethodsWithDifferentJvmName.SIGNATURE_TO_JVM_REPRESENTATION_NAME;
        final String computeJvmSignature = MethodSignatureMappingKt.computeJvmSignature(functionDescriptor);
        if (computeJvmSignature != null) {
            return signature_TO_JVM_REPRESENTATION_NAME.get(computeJvmSignature);
        }
        return null;
    }
    
    public final boolean isBuiltinFunctionWithDifferentNameInJvm(@NotNull final SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.isBuiltIn(functionDescriptor) && DescriptorUtilsKt.firstOverridden$default(functionDescriptor, false, (Function1)new BuiltinMethodsWithDifferentJvmName$isBuiltinFunctionWithDifferentNameInJvm.BuiltinMethodsWithDifferentJvmName$isBuiltinFunctionWithDifferentNameInJvm$1(functionDescriptor), 1, null) != null;
    }
    
    @NotNull
    public final List<Name> getBuiltinFunctionNamesByJvmName(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        List<Object> emptyList;
        if ((emptyList = (List<Object>)BuiltinMethodsWithDifferentJvmName.JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP.get(name)) == null) {
            emptyList = (List<Object>)CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<Name>)emptyList;
    }
    
    public final boolean isRemoveAtByIndex(@NotNull final SimpleFunctionDescriptor $this$isRemoveAtByIndex) {
        Intrinsics.checkParameterIsNotNull($this$isRemoveAtByIndex, "$this$isRemoveAtByIndex");
        return Intrinsics.areEqual($this$isRemoveAtByIndex.getName().asString(), "removeAt") && Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmSignature($this$isRemoveAtByIndex), BuiltinMethodsWithDifferentJvmName.REMOVE_AT_NAME_AND_SIGNATURE.getSignature());
    }
    
    private BuiltinMethodsWithDifferentJvmName() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName;
        //    12: ldc             "java/util/List"
        //    14: ldc             "removeAt"
        //    16: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    19: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //    22: dup            
        //    23: ldc             "JvmPrimitiveType.INT.desc"
        //    25: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    28: ldc             "Ljava/lang/Object;"
        //    30: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //    33: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.REMOVE_AT_NAME_AND_SIGNATURE:Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //    36: iconst_0       
        //    37: istore_1        /* $i$f$signatures */
        //    38: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //    41: astore_2       
        //    42: iconst_0       
        //    43: istore_3       
        //    44: iconst_0       
        //    45: istore          4
        //    47: aload_2        
        //    48: astore          $this$signatures
        //    50: iconst_0       
        //    51: istore          $i$a$-signatures-BuiltinMethodsWithDifferentJvmName$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP$1
        //    53: bipush          8
        //    55: anewarray       Lkotlin/Pair;
        //    58: dup            
        //    59: iconst_0       
        //    60: aload           $this$signatures
        //    62: ldc             "Number"
        //    64: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //    67: ldc             "toByte"
        //    69: ldc             ""
        //    71: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BYTE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //    74: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //    77: dup            
        //    78: ldc             "JvmPrimitiveType.BYTE.desc"
        //    80: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    83: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //    86: ldc             "byteValue"
        //    88: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    91: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    94: aastore        
        //    95: dup            
        //    96: iconst_1       
        //    97: aload           $this$signatures
        //    99: ldc             "Number"
        //   101: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   104: ldc             "toShort"
        //   106: ldc             ""
        //   108: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.SHORT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   111: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   114: dup            
        //   115: ldc             "JvmPrimitiveType.SHORT.desc"
        //   117: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   120: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   123: ldc             "shortValue"
        //   125: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   128: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   131: aastore        
        //   132: dup            
        //   133: iconst_2       
        //   134: aload           $this$signatures
        //   136: ldc             "Number"
        //   138: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   141: ldc             "toInt"
        //   143: ldc             ""
        //   145: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   148: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   151: dup            
        //   152: ldc             "JvmPrimitiveType.INT.desc"
        //   154: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   157: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   160: ldc             "intValue"
        //   162: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   165: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   168: aastore        
        //   169: dup            
        //   170: iconst_3       
        //   171: aload           $this$signatures
        //   173: ldc             "Number"
        //   175: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   178: ldc             "toLong"
        //   180: ldc             ""
        //   182: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.LONG:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   185: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   188: dup            
        //   189: ldc             "JvmPrimitiveType.LONG.desc"
        //   191: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   194: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   197: ldc             "longValue"
        //   199: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   202: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   205: aastore        
        //   206: dup            
        //   207: iconst_4       
        //   208: aload           $this$signatures
        //   210: ldc             "Number"
        //   212: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   215: ldc             "toFloat"
        //   217: ldc             ""
        //   219: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.FLOAT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   222: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   225: dup            
        //   226: ldc             "JvmPrimitiveType.FLOAT.desc"
        //   228: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   231: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   234: ldc             "floatValue"
        //   236: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   239: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   242: aastore        
        //   243: dup            
        //   244: iconst_5       
        //   245: aload           $this$signatures
        //   247: ldc             "Number"
        //   249: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   252: ldc             "toDouble"
        //   254: ldc             ""
        //   256: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.DOUBLE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   259: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   262: dup            
        //   263: ldc             "JvmPrimitiveType.DOUBLE.desc"
        //   265: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   268: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   271: ldc             "doubleValue"
        //   273: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   276: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   279: aastore        
        //   280: dup            
        //   281: bipush          6
        //   283: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.REMOVE_AT_NAME_AND_SIGNATURE:Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   286: ldc             "remove"
        //   288: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   291: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   294: aastore        
        //   295: dup            
        //   296: bipush          7
        //   298: aload           $this$signatures
        //   300: ldc             "CharSequence"
        //   302: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   305: ldc             "get"
        //   307: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   310: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   313: dup            
        //   314: ldc             "JvmPrimitiveType.INT.desc"
        //   316: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   319: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.CHAR:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   322: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   325: dup            
        //   326: ldc             "JvmPrimitiveType.CHAR.desc"
        //   328: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   331: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$method:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   334: ldc             "charAt"
        //   336: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   339: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   342: aastore        
        //   343: invokestatic    kotlin/collections/MapsKt.mapOf:([Lkotlin/Pair;)Ljava/util/Map;
        //   346: nop            
        //   347: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //   350: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //   353: astore_1        /* $this$mapKeys$iv */
        //   354: iconst_0       
        //   355: istore_2        /* $i$f$mapKeys */
        //   356: aload_1         /* $this$mapKeys$iv */
        //   357: astore_3       
        //   358: new             Ljava/util/LinkedHashMap;
        //   361: dup            
        //   362: aload_1         /* $this$mapKeys$iv */
        //   363: invokeinterface java/util/Map.size:()I
        //   368: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   371: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   374: checkcast       Ljava/util/Map;
        //   377: astore          destination$iv$iv
        //   379: iconst_0       
        //   380: istore          $i$f$mapKeysTo
        //   382: aload_3         /* $this$mapKeysTo$iv$iv */
        //   383: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   388: checkcast       Ljava/lang/Iterable;
        //   391: astore          $this$associateByTo$iv$iv$iv
        //   393: iconst_0       
        //   394: istore          $i$f$associateByTo
        //   396: aload           $this$associateByTo$iv$iv$iv
        //   398: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   403: astore          8
        //   405: aload           8
        //   407: invokeinterface java/util/Iterator.hasNext:()Z
        //   412: ifeq            495
        //   415: aload           8
        //   417: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   422: astore          element$iv$iv$iv
        //   424: aload           destination$iv$iv
        //   426: aload           element$iv$iv$iv
        //   428: checkcast       Ljava/util/Map$Entry;
        //   431: astore          10
        //   433: astore          16
        //   435: iconst_0       
        //   436: istore          $i$a$-mapKeys-BuiltinMethodsWithDifferentJvmName$SIGNATURE_TO_JVM_REPRESENTATION_NAME$1
        //   438: aload           it
        //   440: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   445: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   448: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getSignature:()Ljava/lang/String;
        //   451: astore          17
        //   453: aload           16
        //   455: aload           17
        //   457: aload           element$iv$iv$iv
        //   459: checkcast       Ljava/util/Map$Entry;
        //   462: astore          12
        //   464: astore          13
        //   466: astore          14
        //   468: iconst_0       
        //   469: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv$iv
        //   471: aload           it$iv$iv
        //   473: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   478: astore          10
        //   480: aload           14
        //   482: aload           13
        //   484: aload           10
        //   486: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   491: pop            
        //   492: goto            405
        //   495: aload           destination$iv$iv
        //   497: nop            
        //   498: nop            
        //   499: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.SIGNATURE_TO_JVM_REPRESENTATION_NAME:Ljava/util/Map;
        //   502: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //   505: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   510: checkcast       Ljava/lang/Iterable;
        //   513: astore_1        /* $this$map$iv */
        //   514: iconst_0       
        //   515: istore_2        /* $i$f$map */
        //   516: aload_1         /* $this$map$iv */
        //   517: astore_3       
        //   518: new             Ljava/util/ArrayList;
        //   521: dup            
        //   522: aload_1         /* $this$map$iv */
        //   523: bipush          10
        //   525: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   528: invokespecial   java/util/ArrayList.<init>:(I)V
        //   531: checkcast       Ljava/util/Collection;
        //   534: astore          destination$iv$iv
        //   536: iconst_0       
        //   537: istore          $i$f$mapTo
        //   539: aload_3         /* $this$mapTo$iv$iv */
        //   540: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   545: astore          6
        //   547: aload           6
        //   549: invokeinterface java/util/Iterator.hasNext:()Z
        //   554: ifeq            600
        //   557: aload           6
        //   559: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   564: astore          item$iv$iv
        //   566: aload           destination$iv$iv
        //   568: aload           item$iv$iv
        //   570: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   573: astore          8
        //   575: astore          16
        //   577: iconst_0       
        //   578: istore          $i$a$-map-BuiltinMethodsWithDifferentJvmName$ORIGINAL_SHORT_NAMES$1
        //   580: aload           it
        //   582: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   585: astore          17
        //   587: aload           16
        //   589: aload           17
        //   591: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   596: pop            
        //   597: goto            547
        //   600: aload           destination$iv$iv
        //   602: checkcast       Ljava/util/List;
        //   605: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.ORIGINAL_SHORT_NAMES:Ljava/util/List;
        //   608: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //   611: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   616: checkcast       Ljava/lang/Iterable;
        //   619: astore_1        /* $this$map$iv */
        //   620: iconst_0       
        //   621: istore_2        /* $i$f$map */
        //   622: aload_1         /* $this$map$iv */
        //   623: astore_3       
        //   624: new             Ljava/util/ArrayList;
        //   627: dup            
        //   628: aload_1         /* $this$map$iv */
        //   629: bipush          10
        //   631: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   634: invokespecial   java/util/ArrayList.<init>:(I)V
        //   637: checkcast       Ljava/util/Collection;
        //   640: astore          destination$iv$iv
        //   642: iconst_0       
        //   643: istore          $i$f$mapTo
        //   645: aload_3         /* $this$mapTo$iv$iv */
        //   646: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   651: astore          6
        //   653: aload           6
        //   655: invokeinterface java/util/Iterator.hasNext:()Z
        //   660: ifeq            728
        //   663: aload           6
        //   665: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   670: astore          item$iv$iv
        //   672: aload           destination$iv$iv
        //   674: aload           item$iv$iv
        //   676: checkcast       Ljava/util/Map$Entry;
        //   679: astore          8
        //   681: astore          16
        //   683: iconst_0       
        //   684: istore          $i$a$-map-BuiltinMethodsWithDifferentJvmName$JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$1
        //   686: new             Lkotlin/Pair;
        //   689: dup            
        //   690: aload           it
        //   692: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   697: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/NameAndSignature;
        //   700: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   703: aload           it
        //   705: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   710: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   713: astore          17
        //   715: aload           16
        //   717: aload           17
        //   719: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   724: pop            
        //   725: goto            653
        //   728: aload           destination$iv$iv
        //   730: checkcast       Ljava/util/List;
        //   733: checkcast       Ljava/lang/Iterable;
        //   736: astore_1        /* $this$groupBy$iv */
        //   737: iconst_0       
        //   738: istore_2        /* $i$f$groupBy */
        //   739: aload_1         /* $this$groupBy$iv */
        //   740: astore_3       
        //   741: new             Ljava/util/LinkedHashMap;
        //   744: dup            
        //   745: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   748: checkcast       Ljava/util/Map;
        //   751: astore          destination$iv$iv
        //   753: iconst_0       
        //   754: istore          $i$f$groupByTo
        //   756: aload_3         /* $this$groupByTo$iv$iv */
        //   757: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   762: astore          6
        //   764: aload           6
        //   766: invokeinterface java/util/Iterator.hasNext:()Z
        //   771: ifeq            900
        //   774: aload           6
        //   776: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   781: astore          element$iv$iv
        //   783: aload           element$iv$iv
        //   785: checkcast       Lkotlin/Pair;
        //   788: astore          it
        //   790: iconst_0       
        //   791: istore          $i$a$-groupBy-BuiltinMethodsWithDifferentJvmName$JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$2
        //   793: aload           it
        //   795: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   798: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   801: astore          key$iv$iv
        //   803: aload           destination$iv$iv
        //   805: astore          $this$getOrPut$iv$iv$iv
        //   807: iconst_0       
        //   808: istore          $i$f$getOrPut
        //   810: aload           $this$getOrPut$iv$iv$iv
        //   812: aload           key$iv$iv
        //   814: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   819: astore          value$iv$iv$iv
        //   821: aload           value$iv$iv$iv
        //   823: ifnonnull       855
        //   826: iconst_0       
        //   827: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$2$iv$iv
        //   829: new             Ljava/util/ArrayList;
        //   832: dup            
        //   833: invokespecial   java/util/ArrayList.<init>:()V
        //   836: astore          answer$iv$iv$iv
        //   838: aload           $this$getOrPut$iv$iv$iv
        //   840: aload           key$iv$iv
        //   842: aload           answer$iv$iv$iv
        //   844: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   849: pop            
        //   850: aload           answer$iv$iv$iv
        //   852: goto            857
        //   855: aload           value$iv$iv$iv
        //   857: nop            
        //   858: checkcast       Ljava/util/List;
        //   861: astore          list$iv$iv
        //   863: aload           list$iv$iv
        //   865: aload           element$iv$iv
        //   867: checkcast       Lkotlin/Pair;
        //   870: astore          9
        //   872: astore          16
        //   874: iconst_0       
        //   875: istore          $i$a$-groupBy-BuiltinMethodsWithDifferentJvmName$JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$3
        //   877: aload           it
        //   879: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   882: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   885: astore          17
        //   887: aload           16
        //   889: aload           17
        //   891: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   896: pop            
        //   897: goto            764
        //   900: aload           destination$iv$iv
        //   902: nop            
        //   903: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP:Ljava/util/Map;
        //   906: return         
        //    StackMapTable: 00 0A FF 01 95 00 09 00 00 00 00 07 00 3D 00 00 00 07 01 18 00 00 FF 00 59 00 05 00 00 00 00 07 00 3D 00 00 FF 00 33 00 07 00 00 00 00 07 01 38 00 07 01 18 00 00 F9 00 34 FD 00 34 00 07 01 18 F9 00 4A FF 00 23 00 07 00 00 00 00 07 00 3D 00 07 01 18 00 00 FF 00 5A 00 0E 00 00 00 00 07 00 3D 00 07 01 18 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 08 00 00 00 00 07 00 3D 00 07 01 18 07 00 04 00 01 07 00 04 F8 00 2A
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
