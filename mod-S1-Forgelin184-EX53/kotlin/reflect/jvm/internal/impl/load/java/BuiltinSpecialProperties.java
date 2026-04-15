// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import kotlin._Assertions;
import java.util.Iterator;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Set;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;

public final class BuiltinSpecialProperties
{
    @NotNull
    private static final Map<FqName, Name> PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
    private static final Map<Name, List<Name>> GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP;
    private static final Set<FqName> SPECIAL_FQ_NAMES;
    @NotNull
    private static final Set<Name> SPECIAL_SHORT_NAMES;
    public static final BuiltinSpecialProperties INSTANCE;
    
    @NotNull
    public final Set<Name> getSPECIAL_SHORT_NAMES$descriptors_jvm() {
        return BuiltinSpecialProperties.SPECIAL_SHORT_NAMES;
    }
    
    public final boolean hasBuiltinSpecialPropertyFqName(@NotNull final CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkParameterIsNotNull(callableMemberDescriptor, "callableMemberDescriptor");
        return BuiltinSpecialProperties.SPECIAL_SHORT_NAMES.contains(callableMemberDescriptor.getName()) && this.hasBuiltinSpecialPropertyFqNameImpl(callableMemberDescriptor);
    }
    
    private final boolean hasBuiltinSpecialPropertyFqNameImpl(@NotNull final CallableMemberDescriptor $this$hasBuiltinSpecialPropertyFqNameImpl) {
        if (CollectionsKt___CollectionsKt.contains(BuiltinSpecialProperties.SPECIAL_FQ_NAMES, DescriptorUtilsKt.fqNameOrNull($this$hasBuiltinSpecialPropertyFqNameImpl)) && $this$hasBuiltinSpecialPropertyFqNameImpl.getValueParameters().isEmpty()) {
            return true;
        }
        if (!KotlinBuiltIns.isBuiltIn($this$hasBuiltinSpecialPropertyFqNameImpl)) {
            return false;
        }
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = $this$hasBuiltinSpecialPropertyFqNameImpl.getOverriddenDescriptors();
        Intrinsics.checkExpressionValueIsNotNull(overriddenDescriptors, "overriddenDescriptors");
        final Iterable $this$any$iv = overriddenDescriptors;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final CallableMemberDescriptor it = (CallableMemberDescriptor)element$iv;
                final int n = 0;
                final BuiltinSpecialProperties instance = BuiltinSpecialProperties.INSTANCE;
                final CallableMemberDescriptor callableMemberDescriptor = it;
                Intrinsics.checkExpressionValueIsNotNull(callableMemberDescriptor, "it");
                if (instance.hasBuiltinSpecialPropertyFqName(callableMemberDescriptor)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    @NotNull
    public final List<Name> getPropertyNameCandidatesBySpecialGetterName(@NotNull final Name name1) {
        Intrinsics.checkParameterIsNotNull(name1, "name1");
        List<Object> emptyList;
        if ((emptyList = (List<Object>)BuiltinSpecialProperties.GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP.get(name1)) == null) {
            emptyList = (List<Object>)CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<Name>)emptyList;
    }
    
    @Nullable
    public final String getBuiltinSpecialPropertyGetterName(@NotNull final CallableMemberDescriptor $this$getBuiltinSpecialPropertyGetterName) {
        Intrinsics.checkParameterIsNotNull($this$getBuiltinSpecialPropertyGetterName, "$this$getBuiltinSpecialPropertyGetterName");
        final boolean builtIn = KotlinBuiltIns.isBuiltIn($this$getBuiltinSpecialPropertyGetterName);
        if (_Assertions.ENABLED && !builtIn) {
            final int n = 0;
            throw new AssertionError((Object)("This method is defined only for builtin members, but " + $this$getBuiltinSpecialPropertyGetterName + " found"));
        }
        final CallableMemberDescriptor firstOverridden$default = DescriptorUtilsKt.firstOverridden$default(DescriptorUtilsKt.getPropertyIfAccessor($this$getBuiltinSpecialPropertyGetterName), false, (Function1)BuiltinSpecialProperties$getBuiltinSpecialPropertyGetterName$descriptor.BuiltinSpecialProperties$getBuiltinSpecialPropertyGetterName$descriptor$1.INSTANCE, 1, null);
        if (firstOverridden$default != null) {
            final CallableMemberDescriptor descriptor = firstOverridden$default;
            final Name name = BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP.get(DescriptorUtilsKt.getFqNameSafe(descriptor));
            return (name != null) ? name.asString() : null;
        }
        return null;
    }
    
    private BuiltinSpecialProperties() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties;
        //    12: bipush          8
        //    14: anewarray       Lkotlin/Pair;
        //    17: dup            
        //    18: iconst_0       
        //    19: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //    22: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames._enum:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //    25: dup            
        //    26: ldc             "BUILTIN_NAMES._enum"
        //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: ldc             "name"
        //    33: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$childSafe:(Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    36: ldc             "name"
        //    38: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    41: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    44: aastore        
        //    45: dup            
        //    46: iconst_1       
        //    47: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //    50: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames._enum:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //    53: dup            
        //    54: ldc             "BUILTIN_NAMES._enum"
        //    56: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    59: ldc             "ordinal"
        //    61: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$childSafe:(Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    64: ldc             "ordinal"
        //    66: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    69: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    72: aastore        
        //    73: dup            
        //    74: iconst_2       
        //    75: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //    78: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.collection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    81: dup            
        //    82: ldc             "BUILTIN_NAMES.collection"
        //    84: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    87: ldc             "size"
        //    89: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$child:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    92: ldc             "size"
        //    94: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    97: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   100: aastore        
        //   101: dup            
        //   102: iconst_3       
        //   103: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   106: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   109: dup            
        //   110: ldc_w           "BUILTIN_NAMES.map"
        //   113: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   116: ldc             "size"
        //   118: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$child:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   121: ldc             "size"
        //   123: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   126: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   129: aastore        
        //   130: dup            
        //   131: iconst_4       
        //   132: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   135: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.charSequence:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   138: dup            
        //   139: ldc_w           "BUILTIN_NAMES.charSequence"
        //   142: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   145: ldc_w           "length"
        //   148: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$childSafe:(Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   151: ldc_w           "length"
        //   154: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   157: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   160: aastore        
        //   161: dup            
        //   162: iconst_5       
        //   163: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   166: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   169: dup            
        //   170: ldc_w           "BUILTIN_NAMES.map"
        //   173: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   176: ldc_w           "keys"
        //   179: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$child:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   182: ldc_w           "keySet"
        //   185: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   188: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   191: aastore        
        //   192: dup            
        //   193: bipush          6
        //   195: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   198: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   201: dup            
        //   202: ldc_w           "BUILTIN_NAMES.map"
        //   205: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   208: ldc_w           "values"
        //   211: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$child:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   214: ldc_w           "values"
        //   217: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   220: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   223: aastore        
        //   224: dup            
        //   225: bipush          7
        //   227: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   230: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   233: dup            
        //   234: ldc_w           "BUILTIN_NAMES.map"
        //   237: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   240: ldc_w           "entries"
        //   243: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.access$child:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   246: ldc_w           "entrySet"
        //   249: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   252: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   255: aastore        
        //   256: invokestatic    kotlin/collections/MapsKt.mapOf:([Lkotlin/Pair;)Ljava/util/Map;
        //   259: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   262: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   265: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   270: checkcast       Ljava/lang/Iterable;
        //   273: astore_1        /* $this$map$iv */
        //   274: iconst_0       
        //   275: istore_2        /* $i$f$map */
        //   276: aload_1         /* $this$map$iv */
        //   277: astore_3       
        //   278: new             Ljava/util/ArrayList;
        //   281: dup            
        //   282: aload_1         /* $this$map$iv */
        //   283: bipush          10
        //   285: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   288: invokespecial   java/util/ArrayList.<init>:(I)V
        //   291: checkcast       Ljava/util/Collection;
        //   294: astore          destination$iv$iv
        //   296: iconst_0       
        //   297: istore          $i$f$mapTo
        //   299: aload_3         /* $this$mapTo$iv$iv */
        //   300: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   305: astore          6
        //   307: aload           6
        //   309: invokeinterface java/util/Iterator.hasNext:()Z
        //   314: ifeq            382
        //   317: aload           6
        //   319: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   324: astore          item$iv$iv
        //   326: aload           destination$iv$iv
        //   328: aload           item$iv$iv
        //   330: checkcast       Ljava/util/Map$Entry;
        //   333: astore          8
        //   335: astore          16
        //   337: iconst_0       
        //   338: istore          $i$a$-map-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$1
        //   340: new             Lkotlin/Pair;
        //   343: dup            
        //   344: aload           it
        //   346: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   351: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   354: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   357: aload           it
        //   359: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   364: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   367: astore          17
        //   369: aload           16
        //   371: aload           17
        //   373: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   378: pop            
        //   379: goto            307
        //   382: aload           destination$iv$iv
        //   384: checkcast       Ljava/util/List;
        //   387: checkcast       Ljava/lang/Iterable;
        //   390: astore_1        /* $this$groupBy$iv */
        //   391: iconst_0       
        //   392: istore_2        /* $i$f$groupBy */
        //   393: aload_1         /* $this$groupBy$iv */
        //   394: astore_3       
        //   395: new             Ljava/util/LinkedHashMap;
        //   398: dup            
        //   399: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   402: checkcast       Ljava/util/Map;
        //   405: astore          destination$iv$iv
        //   407: iconst_0       
        //   408: istore          $i$f$groupByTo
        //   410: aload_3         /* $this$groupByTo$iv$iv */
        //   411: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   416: astore          6
        //   418: aload           6
        //   420: invokeinterface java/util/Iterator.hasNext:()Z
        //   425: ifeq            554
        //   428: aload           6
        //   430: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   435: astore          element$iv$iv
        //   437: aload           element$iv$iv
        //   439: checkcast       Lkotlin/Pair;
        //   442: astore          it
        //   444: iconst_0       
        //   445: istore          $i$a$-groupBy-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$2
        //   447: aload           it
        //   449: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   452: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   455: astore          key$iv$iv
        //   457: aload           destination$iv$iv
        //   459: astore          $this$getOrPut$iv$iv$iv
        //   461: iconst_0       
        //   462: istore          $i$f$getOrPut
        //   464: aload           $this$getOrPut$iv$iv$iv
        //   466: aload           key$iv$iv
        //   468: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   473: astore          value$iv$iv$iv
        //   475: aload           value$iv$iv$iv
        //   477: ifnonnull       509
        //   480: iconst_0       
        //   481: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$2$iv$iv
        //   483: new             Ljava/util/ArrayList;
        //   486: dup            
        //   487: invokespecial   java/util/ArrayList.<init>:()V
        //   490: astore          answer$iv$iv$iv
        //   492: aload           $this$getOrPut$iv$iv$iv
        //   494: aload           key$iv$iv
        //   496: aload           answer$iv$iv$iv
        //   498: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   503: pop            
        //   504: aload           answer$iv$iv$iv
        //   506: goto            511
        //   509: aload           value$iv$iv$iv
        //   511: nop            
        //   512: checkcast       Ljava/util/List;
        //   515: astore          list$iv$iv
        //   517: aload           list$iv$iv
        //   519: aload           element$iv$iv
        //   521: checkcast       Lkotlin/Pair;
        //   524: astore          9
        //   526: astore          16
        //   528: iconst_0       
        //   529: istore          $i$a$-groupBy-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$3
        //   531: aload           it
        //   533: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   536: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   539: astore          17
        //   541: aload           16
        //   543: aload           17
        //   545: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   550: pop            
        //   551: goto            418
        //   554: aload           destination$iv$iv
        //   556: nop            
        //   557: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP:Ljava/util/Map;
        //   560: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   563: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   568: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.SPECIAL_FQ_NAMES:Ljava/util/Set;
        //   571: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.SPECIAL_FQ_NAMES:Ljava/util/Set;
        //   574: checkcast       Ljava/lang/Iterable;
        //   577: astore_1        /* $this$map$iv */
        //   578: iconst_0       
        //   579: istore_2        /* $i$f$map */
        //   580: aload_1         /* $this$map$iv */
        //   581: astore_3       
        //   582: new             Ljava/util/ArrayList;
        //   585: dup            
        //   586: aload_1         /* $this$map$iv */
        //   587: bipush          10
        //   589: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   592: invokespecial   java/util/ArrayList.<init>:(I)V
        //   595: checkcast       Ljava/util/Collection;
        //   598: astore          destination$iv$iv
        //   600: iconst_0       
        //   601: istore          $i$f$mapTo
        //   603: aload_3         /* $this$mapTo$iv$iv */
        //   604: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   609: astore          6
        //   611: aload           6
        //   613: invokeinterface java/util/Iterator.hasNext:()Z
        //   618: ifeq            664
        //   621: aload           6
        //   623: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   628: astore          item$iv$iv
        //   630: aload           destination$iv$iv
        //   632: aload           item$iv$iv
        //   634: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   637: astore          8
        //   639: astore          16
        //   641: iconst_0       
        //   642: istore          $i$a$-unknown-BuiltinSpecialProperties$SPECIAL_SHORT_NAMES$1
        //   644: aload           p1
        //   646: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   649: astore          17
        //   651: aload           16
        //   653: aload           17
        //   655: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   660: pop            
        //   661: goto            611
        //   664: aload           destination$iv$iv
        //   666: checkcast       Ljava/util/List;
        //   669: checkcast       Ljava/lang/Iterable;
        //   672: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   675: putstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.SPECIAL_SHORT_NAMES:Ljava/util/Set;
        //   678: return         
        //    StackMapTable: 00 08 FF 01 33 00 07 00 00 00 00 07 00 5F 00 07 00 66 00 00 F9 00 4A FF 00 23 00 07 00 00 00 00 07 00 83 00 07 00 66 00 00 FF 00 5A 00 0E 00 00 00 00 07 00 83 00 07 00 66 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 08 00 00 00 00 07 00 83 00 07 00 66 07 00 04 00 01 07 00 04 F8 00 2A FF 00 38 00 07 00 00 00 00 07 00 5F 00 07 00 66 00 00 F9 00 34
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
