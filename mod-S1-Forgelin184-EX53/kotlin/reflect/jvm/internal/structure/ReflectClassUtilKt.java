// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Function;
import java.util.Map;
import kotlin.reflect.KClass;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000J\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010#\u001a\u0006\u0012\u0002\b\u00030\u0002*\u0006\u0012\u0002\b\u00030\u0002\u001a\u000e\u0010$\u001a\u00020%*\u0006\u0012\u0002\b\u00030\u0002\"&\u0010\u0000\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\t\u001a \u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\n\u001a \u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0019\u0010\u000b\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0019\u0010\u000f\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u001f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0019\u0010\u001d\u001a\u00020\u001e*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006&" }, d2 = { "FUNCTION_CLASSES", "", "Ljava/lang/Class;", "Lkotlin/Function;", "", "PRIMITIVE_CLASSES", "", "Lkotlin/reflect/KClass;", "", "PRIMITIVE_TO_WRAPPER", "WRAPPER_TO_PRIMITIVE", "classId", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "getClassId", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/name/ClassId;", "desc", "", "getDesc", "(Ljava/lang/Class;)Ljava/lang/String;", "functionClassArity", "getFunctionClassArity", "(Ljava/lang/Class;)Ljava/lang/Integer;", "parameterizedTypeArguments", "Ljava/lang/reflect/Type;", "getParameterizedTypeArguments", "(Ljava/lang/reflect/Type;)Ljava/util/List;", "primitiveByWrapper", "getPrimitiveByWrapper", "(Ljava/lang/Class;)Ljava/lang/Class;", "safeClassLoader", "Ljava/lang/ClassLoader;", "getSafeClassLoader", "(Ljava/lang/Class;)Ljava/lang/ClassLoader;", "wrapperByPrimitive", "getWrapperByPrimitive", "createArrayType", "isEnumClassOrSpecializedEnumEntryClass", "", "descriptors.runtime" })
public final class ReflectClassUtilKt
{
    private static final List<KClass<?>> PRIMITIVE_CLASSES;
    private static final Map<Class<?>, Class<?>> WRAPPER_TO_PRIMITIVE;
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER;
    private static final Map<Class<? extends Function<?>>, Integer> FUNCTION_CLASSES;
    
    @NotNull
    public static final ClassLoader getSafeClassLoader(@NotNull final Class<?> $this$safeClassLoader) {
        Intrinsics.checkParameterIsNotNull($this$safeClassLoader, "$this$safeClassLoader");
        ClassLoader classLoader;
        if ((classLoader = $this$safeClassLoader.getClassLoader()) == null) {
            Intrinsics.checkExpressionValueIsNotNull(classLoader = ClassLoader.getSystemClassLoader(), "ClassLoader.getSystemClassLoader()");
        }
        return classLoader;
    }
    
    public static final boolean isEnumClassOrSpecializedEnumEntryClass(@NotNull final Class<?> $this$isEnumClassOrSpecializedEnumEntryClass) {
        Intrinsics.checkParameterIsNotNull($this$isEnumClassOrSpecializedEnumEntryClass, "$this$isEnumClassOrSpecializedEnumEntryClass");
        return Enum.class.isAssignableFrom($this$isEnumClassOrSpecializedEnumEntryClass);
    }
    
    @Nullable
    public static final Class<?> getPrimitiveByWrapper(@NotNull final Class<?> $this$primitiveByWrapper) {
        Intrinsics.checkParameterIsNotNull($this$primitiveByWrapper, "$this$primitiveByWrapper");
        return ReflectClassUtilKt.WRAPPER_TO_PRIMITIVE.get($this$primitiveByWrapper);
    }
    
    @Nullable
    public static final Class<?> getWrapperByPrimitive(@NotNull final Class<?> $this$wrapperByPrimitive) {
        Intrinsics.checkParameterIsNotNull($this$wrapperByPrimitive, "$this$wrapperByPrimitive");
        return ReflectClassUtilKt.PRIMITIVE_TO_WRAPPER.get($this$wrapperByPrimitive);
    }
    
    @Nullable
    public static final Integer getFunctionClassArity(@NotNull final Class<?> $this$functionClassArity) {
        Intrinsics.checkParameterIsNotNull($this$functionClassArity, "$this$functionClassArity");
        return ReflectClassUtilKt.FUNCTION_CLASSES.get($this$functionClassArity);
    }
    
    @NotNull
    public static final ClassId getClassId(@NotNull final Class<?> $this$classId) {
        Intrinsics.checkParameterIsNotNull($this$classId, "$this$classId");
        if ($this$classId.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + $this$classId);
        }
        if ($this$classId.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + $this$classId);
        }
        if ($this$classId.getEnclosingMethod() == null && $this$classId.getEnclosingConstructor() == null) {
            final String simpleName = $this$classId.getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "simpleName");
            if (simpleName.length() != 0) {
                final Class declaringClass = $this$classId.getDeclaringClass();
                if (declaringClass != null) {
                    final ClassId classId = getClassId(declaringClass);
                    final ClassId classId2;
                    if (classId != null && (classId2 = classId.createNestedClassId(Name.identifier($this$classId.getSimpleName()))) != null) {
                        return classId2;
                    }
                }
                ClassId classId2;
                Intrinsics.checkExpressionValueIsNotNull(classId2 = ClassId.topLevel(new FqName($this$classId.getName())), "ClassId.topLevel(FqName(name))");
                return classId2;
            }
        }
        final FqName fqName = new FqName($this$classId.getName());
        return new ClassId(fqName.parent(), FqName.topLevel(fqName.shortName()), true);
    }
    
    @NotNull
    public static final String getDesc(@NotNull final Class<?> $this$desc) {
        Intrinsics.checkParameterIsNotNull($this$desc, "$this$desc");
        if (Intrinsics.areEqual($this$desc, Void.TYPE)) {
            return "V";
        }
        final String name = createArrayType($this$desc).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "createArrayType().name");
        final String s = name;
        final int n = 1;
        final String s2 = s;
        if (s2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String substring = s2.substring(n);
        Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
        return StringsKt__StringsJVMKt.replace$default(substring, '.', '/', false, 4, null);
    }
    
    @NotNull
    public static final Class<?> createArrayType(@NotNull final Class<?> $this$createArrayType) {
        Intrinsics.checkParameterIsNotNull($this$createArrayType, "$this$createArrayType");
        return Array.newInstance($this$createArrayType, 0).getClass();
    }
    
    @NotNull
    public static final List<Type> getParameterizedTypeArguments(@NotNull final Type $this$parameterizedTypeArguments) {
        Intrinsics.checkParameterIsNotNull($this$parameterizedTypeArguments, "$this$parameterizedTypeArguments");
        if (!($this$parameterizedTypeArguments instanceof ParameterizedType)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (((ParameterizedType)$this$parameterizedTypeArguments).getOwnerType() == null) {
            final Type[] actualTypeArguments = ((ParameterizedType)$this$parameterizedTypeArguments).getActualTypeArguments();
            Intrinsics.checkExpressionValueIsNotNull(actualTypeArguments, "actualTypeArguments");
            return ArraysKt___ArraysKt.toList(actualTypeArguments);
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMap((Sequence<?>)SequencesKt__SequencesKt.generateSequence((T)$this$parameterizedTypeArguments, (Function1<? super T, ? extends T>)ReflectClassUtilKt$parameterizedTypeArguments.ReflectClassUtilKt$parameterizedTypeArguments$1.INSTANCE), (Function1<? super Object, ? extends Sequence<? extends Type>>)ReflectClassUtilKt$parameterizedTypeArguments.ReflectClassUtilKt$parameterizedTypeArguments$2.INSTANCE));
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: anewarray       Lkotlin/reflect/KClass;
        //     5: dup            
        //     6: iconst_0       
        //     7: getstatic       java/lang/Boolean.TYPE:Ljava/lang/Class;
        //    10: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    13: aastore        
        //    14: dup            
        //    15: iconst_1       
        //    16: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //    19: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    22: aastore        
        //    23: dup            
        //    24: iconst_2       
        //    25: getstatic       java/lang/Character.TYPE:Ljava/lang/Class;
        //    28: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    31: aastore        
        //    32: dup            
        //    33: iconst_3       
        //    34: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //    37: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    40: aastore        
        //    41: dup            
        //    42: iconst_4       
        //    43: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //    46: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    49: aastore        
        //    50: dup            
        //    51: iconst_5       
        //    52: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //    55: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    58: aastore        
        //    59: dup            
        //    60: bipush          6
        //    62: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //    65: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    68: aastore        
        //    69: dup            
        //    70: bipush          7
        //    72: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //    75: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    78: aastore        
        //    79: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    82: putstatic       kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.PRIMITIVE_CLASSES:Ljava/util/List;
        //    85: getstatic       kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.PRIMITIVE_CLASSES:Ljava/util/List;
        //    88: checkcast       Ljava/lang/Iterable;
        //    91: astore_0        /* $this$map$iv */
        //    92: iconst_0       
        //    93: istore_1        /* $i$f$map */
        //    94: aload_0         /* $this$map$iv */
        //    95: astore_2       
        //    96: new             Ljava/util/ArrayList;
        //    99: dup            
        //   100: aload_0         /* $this$map$iv */
        //   101: bipush          10
        //   103: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   106: invokespecial   java/util/ArrayList.<init>:(I)V
        //   109: checkcast       Ljava/util/Collection;
        //   112: astore_3        /* destination$iv$iv */
        //   113: iconst_0       
        //   114: istore          $i$f$mapTo
        //   116: aload_2         /* $this$mapTo$iv$iv */
        //   117: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   122: astore          5
        //   124: aload           5
        //   126: invokeinterface java/util/Iterator.hasNext:()Z
        //   131: ifeq            184
        //   134: aload           5
        //   136: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   141: astore          item$iv$iv
        //   143: aload_3         /* destination$iv$iv */
        //   144: aload           item$iv$iv
        //   146: checkcast       Lkotlin/reflect/KClass;
        //   149: astore          7
        //   151: astore          15
        //   153: iconst_0       
        //   154: istore          $i$a$-map-ReflectClassUtilKt$WRAPPER_TO_PRIMITIVE$1
        //   156: aload           it
        //   158: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaObjectType:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   161: aload           it
        //   163: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaPrimitiveType:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   166: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   169: astore          16
        //   171: aload           15
        //   173: aload           16
        //   175: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   180: pop            
        //   181: goto            124
        //   184: aload_3         /* destination$iv$iv */
        //   185: checkcast       Ljava/util/List;
        //   188: checkcast       Ljava/lang/Iterable;
        //   191: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   194: putstatic       kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.WRAPPER_TO_PRIMITIVE:Ljava/util/Map;
        //   197: getstatic       kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.PRIMITIVE_CLASSES:Ljava/util/List;
        //   200: checkcast       Ljava/lang/Iterable;
        //   203: astore_0        /* $this$map$iv */
        //   204: iconst_0       
        //   205: istore_1        /* $i$f$map */
        //   206: aload_0         /* $this$map$iv */
        //   207: astore_2       
        //   208: new             Ljava/util/ArrayList;
        //   211: dup            
        //   212: aload_0         /* $this$map$iv */
        //   213: bipush          10
        //   215: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   218: invokespecial   java/util/ArrayList.<init>:(I)V
        //   221: checkcast       Ljava/util/Collection;
        //   224: astore_3        /* destination$iv$iv */
        //   225: iconst_0       
        //   226: istore          $i$f$mapTo
        //   228: aload_2         /* $this$mapTo$iv$iv */
        //   229: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   234: astore          5
        //   236: aload           5
        //   238: invokeinterface java/util/Iterator.hasNext:()Z
        //   243: ifeq            296
        //   246: aload           5
        //   248: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   253: astore          item$iv$iv
        //   255: aload_3         /* destination$iv$iv */
        //   256: aload           item$iv$iv
        //   258: checkcast       Lkotlin/reflect/KClass;
        //   261: astore          7
        //   263: astore          15
        //   265: iconst_0       
        //   266: istore          $i$a$-map-ReflectClassUtilKt$PRIMITIVE_TO_WRAPPER$1
        //   268: aload           it
        //   270: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaPrimitiveType:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   273: aload           it
        //   275: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaObjectType:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   278: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   281: astore          16
        //   283: aload           15
        //   285: aload           16
        //   287: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   292: pop            
        //   293: goto            236
        //   296: aload_3         /* destination$iv$iv */
        //   297: checkcast       Ljava/util/List;
        //   300: checkcast       Ljava/lang/Iterable;
        //   303: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   306: putstatic       kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.PRIMITIVE_TO_WRAPPER:Ljava/util/Map;
        //   309: bipush          23
        //   311: anewarray       Ljava/lang/Class;
        //   314: dup            
        //   315: iconst_0       
        //   316: ldc_w           Lkotlin/jvm/functions/Function0;.class
        //   319: aastore        
        //   320: dup            
        //   321: iconst_1       
        //   322: ldc_w           Lkotlin/jvm/functions/Function1;.class
        //   325: aastore        
        //   326: dup            
        //   327: iconst_2       
        //   328: ldc_w           Lkotlin/jvm/functions/Function2;.class
        //   331: aastore        
        //   332: dup            
        //   333: iconst_3       
        //   334: ldc_w           Lkotlin/jvm/functions/Function3;.class
        //   337: aastore        
        //   338: dup            
        //   339: iconst_4       
        //   340: ldc_w           Lkotlin/jvm/functions/Function4;.class
        //   343: aastore        
        //   344: dup            
        //   345: iconst_5       
        //   346: ldc_w           Lkotlin/jvm/functions/Function5;.class
        //   349: aastore        
        //   350: dup            
        //   351: bipush          6
        //   353: ldc_w           Lkotlin/jvm/functions/Function6;.class
        //   356: aastore        
        //   357: dup            
        //   358: bipush          7
        //   360: ldc_w           Lkotlin/jvm/functions/Function7;.class
        //   363: aastore        
        //   364: dup            
        //   365: bipush          8
        //   367: ldc_w           Lkotlin/jvm/functions/Function8;.class
        //   370: aastore        
        //   371: dup            
        //   372: bipush          9
        //   374: ldc_w           Lkotlin/jvm/functions/Function9;.class
        //   377: aastore        
        //   378: dup            
        //   379: bipush          10
        //   381: ldc_w           Lkotlin/jvm/functions/Function10;.class
        //   384: aastore        
        //   385: dup            
        //   386: bipush          11
        //   388: ldc_w           Lkotlin/jvm/functions/Function11;.class
        //   391: aastore        
        //   392: dup            
        //   393: bipush          12
        //   395: ldc_w           Lkotlin/jvm/functions/Function12;.class
        //   398: aastore        
        //   399: dup            
        //   400: bipush          13
        //   402: ldc_w           Lkotlin/jvm/functions/Function13;.class
        //   405: aastore        
        //   406: dup            
        //   407: bipush          14
        //   409: ldc_w           Lkotlin/jvm/functions/Function14;.class
        //   412: aastore        
        //   413: dup            
        //   414: bipush          15
        //   416: ldc_w           Lkotlin/jvm/functions/Function15;.class
        //   419: aastore        
        //   420: dup            
        //   421: bipush          16
        //   423: ldc_w           Lkotlin/jvm/functions/Function16;.class
        //   426: aastore        
        //   427: dup            
        //   428: bipush          17
        //   430: ldc_w           Lkotlin/jvm/functions/Function17;.class
        //   433: aastore        
        //   434: dup            
        //   435: bipush          18
        //   437: ldc_w           Lkotlin/jvm/functions/Function18;.class
        //   440: aastore        
        //   441: dup            
        //   442: bipush          19
        //   444: ldc_w           Lkotlin/jvm/functions/Function19;.class
        //   447: aastore        
        //   448: dup            
        //   449: bipush          20
        //   451: ldc_w           Lkotlin/jvm/functions/Function20;.class
        //   454: aastore        
        //   455: dup            
        //   456: bipush          21
        //   458: ldc_w           Lkotlin/jvm/functions/Function21;.class
        //   461: aastore        
        //   462: dup            
        //   463: bipush          22
        //   465: ldc_w           Lkotlin/jvm/functions/Function22;.class
        //   468: aastore        
        //   469: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   472: checkcast       Ljava/lang/Iterable;
        //   475: astore_0        /* $this$mapIndexed$iv */
        //   476: iconst_0       
        //   477: istore_1        /* $i$f$mapIndexed */
        //   478: aload_0         /* $this$mapIndexed$iv */
        //   479: astore_2       
        //   480: new             Ljava/util/ArrayList;
        //   483: dup            
        //   484: aload_0         /* $this$mapIndexed$iv */
        //   485: bipush          10
        //   487: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   490: invokespecial   java/util/ArrayList.<init>:(I)V
        //   493: checkcast       Ljava/util/Collection;
        //   496: astore_3        /* destination$iv$iv */
        //   497: iconst_0       
        //   498: istore          $i$f$mapIndexedTo
        //   500: iconst_0       
        //   501: istore          index$iv$iv
        //   503: aload_2         /* $this$mapIndexedTo$iv$iv */
        //   504: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   509: astore          6
        //   511: aload           6
        //   513: invokeinterface java/util/Iterator.hasNext:()Z
        //   518: ifeq            598
        //   521: aload           6
        //   523: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   528: astore          item$iv$iv
        //   530: aload_3         /* destination$iv$iv */
        //   531: iload           index$iv$iv
        //   533: iinc            index$iv$iv, 1
        //   536: istore          8
        //   538: astore          9
        //   540: iconst_0       
        //   541: istore          10
        //   543: iload           8
        //   545: ifge            551
        //   548: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   551: iload           8
        //   553: istore          11
        //   555: aload           9
        //   557: iload           11
        //   559: aload           item$iv$iv
        //   561: checkcast       Ljava/lang/Class;
        //   564: astore          12
        //   566: istore          13
        //   568: astore          15
        //   570: iconst_0       
        //   571: istore          $i$a$-mapIndexed-ReflectClassUtilKt$FUNCTION_CLASSES$1
        //   573: aload           clazz
        //   575: iload           i
        //   577: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   580: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   583: astore          16
        //   585: aload           15
        //   587: aload           16
        //   589: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   594: pop            
        //   595: goto            511
        //   598: aload_3         /* destination$iv$iv */
        //   599: checkcast       Ljava/util/List;
        //   602: checkcast       Ljava/lang/Iterable;
        //   605: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   608: putstatic       kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.FUNCTION_CLASSES:Ljava/util/Map;
        //   611: return         
        //    StackMapTable: 00 07 FF 00 7C 00 06 00 00 00 07 01 69 00 07 01 6F 00 00 F9 00 3B FD 00 33 00 07 01 6F F9 00 3B FE 00 D6 00 01 07 01 6F FE 00 27 07 00 04 01 07 01 69 FF 00 2E 00 04 00 00 00 07 01 69 00 00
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
