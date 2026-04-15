// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class JavaToKotlinClassMap
{
    private static final String NUMBERED_FUNCTION_PREFIX;
    private static final String NUMBERED_K_FUNCTION_PREFIX;
    private static final String NUMBERED_SUSPEND_FUNCTION_PREFIX;
    private static final String NUMBERED_K_SUSPEND_FUNCTION_PREFIX;
    private static final ClassId FUNCTION_N_CLASS_ID;
    @NotNull
    private static final FqName FUNCTION_N_FQ_NAME;
    private static final ClassId K_FUNCTION_CLASS_ID;
    private static final HashMap<FqNameUnsafe, ClassId> javaToKotlin;
    private static final HashMap<FqNameUnsafe, ClassId> kotlinToJava;
    private static final HashMap<FqNameUnsafe, FqName> mutableToReadOnly;
    private static final HashMap<FqNameUnsafe, FqName> readOnlyToMutable;
    @NotNull
    private static final List<PlatformMutabilityMapping> mutabilityMappings;
    public static final JavaToKotlinClassMap INSTANCE;
    
    @NotNull
    public final FqName getFUNCTION_N_FQ_NAME() {
        return JavaToKotlinClassMap.FUNCTION_N_FQ_NAME;
    }
    
    @NotNull
    public final List<PlatformMutabilityMapping> getMutabilityMappings() {
        return JavaToKotlinClassMap.mutabilityMappings;
    }
    
    @Nullable
    public final ClassId mapJavaToKotlin(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return JavaToKotlinClassMap.javaToKotlin.get(fqName.toUnsafe());
    }
    
    @Nullable
    public final ClassDescriptor mapJavaToKotlin(@NotNull final FqName fqName, @NotNull final KotlinBuiltIns builtIns, @Nullable final Integer functionTypeArity) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        final ClassId kotlinClassId = (functionTypeArity != null && Intrinsics.areEqual(fqName, JavaToKotlinClassMap.FUNCTION_N_FQ_NAME)) ? KotlinBuiltIns.getFunctionClassId(functionTypeArity) : this.mapJavaToKotlin(fqName);
        return (kotlinClassId != null) ? builtIns.getBuiltInClassByFqName(kotlinClassId.asSingleFqName()) : null;
    }
    
    public static /* synthetic */ ClassDescriptor mapJavaToKotlin$default(final JavaToKotlinClassMap javaToKotlinClassMap, final FqName fqName, final KotlinBuiltIns builtIns, Integer functionTypeArity, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            functionTypeArity = null;
        }
        return javaToKotlinClassMap.mapJavaToKotlin(fqName, builtIns, functionTypeArity);
    }
    
    @Nullable
    public final ClassId mapKotlinToJava(@NotNull final FqNameUnsafe kotlinFqName) {
        Intrinsics.checkParameterIsNotNull(kotlinFqName, "kotlinFqName");
        return this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_FUNCTION_PREFIX) ? JavaToKotlinClassMap.FUNCTION_N_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_SUSPEND_FUNCTION_PREFIX) ? JavaToKotlinClassMap.FUNCTION_N_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX) ? JavaToKotlinClassMap.K_FUNCTION_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_K_SUSPEND_FUNCTION_PREFIX) ? JavaToKotlinClassMap.K_FUNCTION_CLASS_ID : JavaToKotlinClassMap.kotlinToJava.get(kotlinFqName))));
    }
    
    private final boolean isKotlinFunctionWithBigArity(final FqNameUnsafe kotlinFqName, final String prefix) {
        final String string = kotlinFqName.asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "kotlinFqName.asString()");
        final String arityString = StringsKt__StringsKt.substringAfter(string, prefix, "");
        if (arityString.length() > 0 && !StringsKt__StringsKt.startsWith$default(arityString, '0', false, 2, null)) {
            final Integer arity = StringsKt__StringNumberConversionsKt.toIntOrNull(arityString);
            return arity != null && arity >= 23;
        }
        return false;
    }
    
    private final void addMapping(final PlatformMutabilityMapping platformMutabilityMapping) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore          5
        //     3: aload           5
        //     5: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.component1:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //     8: astore_2       
        //     9: aload           5
        //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.component2:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    14: astore_3       
        //    15: aload           5
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.component3:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    20: astore          mutableClassId
        //    22: aload_0         /* this */
        //    23: aload_2         /* javaClassId */
        //    24: aload_3         /* readOnlyClassId */
        //    25: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //    28: aload_0         /* this */
        //    29: aload           mutableClassId
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    34: dup            
        //    35: ldc             "mutableClassId.asSingleFqName()"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: aload_2         /* javaClassId */
        //    41: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //    44: aload_3         /* readOnlyClassId */
        //    45: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    48: dup            
        //    49: ldc             "readOnlyClassId.asSingleFqName()"
        //    51: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    54: astore          readOnlyFqName
        //    56: aload           mutableClassId
        //    58: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    61: dup            
        //    62: ldc             "mutableClassId.asSingleFqName()"
        //    64: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    67: astore          mutableFqName
        //    69: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutableToReadOnly:Ljava/util/HashMap;
        //    72: checkcast       Ljava/util/Map;
        //    75: aload           mutableClassId
        //    77: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    80: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toUnsafe:()Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //    83: dup            
        //    84: ldc             "mutableClassId.asSingleFqName().toUnsafe()"
        //    86: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    89: aload           readOnlyFqName
        //    91: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    96: pop            
        //    97: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.readOnlyToMutable:Ljava/util/HashMap;
        //   100: checkcast       Ljava/util/Map;
        //   103: aload           readOnlyFqName
        //   105: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toUnsafe:()Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   108: dup            
        //   109: ldc             "readOnlyFqName.toUnsafe()"
        //   111: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   114: aload           mutableFqName
        //   116: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   121: pop            
        //   122: return         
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
    
    private final void add(final ClassId javaClassId, final ClassId kotlinClassId) {
        this.addJavaToKotlin(javaClassId, kotlinClassId);
        final FqName singleFqName = kotlinClassId.asSingleFqName();
        Intrinsics.checkExpressionValueIsNotNull(singleFqName, "kotlinClassId.asSingleFqName()");
        this.addKotlinToJava(singleFqName, javaClassId);
    }
    
    private final void addTopLevel(final Class<?> javaClass, final FqNameUnsafe kotlinFqName) {
        final FqName safe = kotlinFqName.toSafe();
        Intrinsics.checkExpressionValueIsNotNull(safe, "kotlinFqName.toSafe()");
        this.addTopLevel(javaClass, safe);
    }
    
    private final void addTopLevel(final Class<?> javaClass, final FqName kotlinFqName) {
        final ClassId classId = this.classId(javaClass);
        final ClassId topLevel = ClassId.topLevel(kotlinFqName);
        Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(kotlinFqName)");
        this.add(classId, topLevel);
    }
    
    private final void addJavaToKotlin(final ClassId javaClassId, final ClassId kotlinClassId) {
        final Map map = JavaToKotlinClassMap.javaToKotlin;
        final FqNameUnsafe unsafe = javaClassId.asSingleFqName().toUnsafe();
        Intrinsics.checkExpressionValueIsNotNull(unsafe, "javaClassId.asSingleFqName().toUnsafe()");
        map.put(unsafe, kotlinClassId);
    }
    
    private final void addKotlinToJava(final FqName kotlinFqNameUnsafe, final ClassId javaClassId) {
        final Map map = JavaToKotlinClassMap.kotlinToJava;
        final FqNameUnsafe unsafe = kotlinFqNameUnsafe.toUnsafe();
        Intrinsics.checkExpressionValueIsNotNull(unsafe, "kotlinFqNameUnsafe.toUnsafe()");
        map.put(unsafe, javaClassId);
    }
    
    @NotNull
    public final Collection<ClassDescriptor> mapPlatformClass(@NotNull final FqName fqName, @NotNull final KotlinBuiltIns builtIns) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        final ClassDescriptor mapJavaToKotlin$default = mapJavaToKotlin$default(this, fqName, builtIns, null, 4, null);
        if (mapJavaToKotlin$default == null) {
            return (Collection)SetsKt__SetsKt.emptySet();
        }
        final ClassDescriptor kotlinAnalog = mapJavaToKotlin$default;
        final FqName value = JavaToKotlinClassMap.readOnlyToMutable.get(DescriptorUtilsKt.getFqNameUnsafe(kotlinAnalog));
        if (value != null) {
            Intrinsics.checkExpressionValueIsNotNull(value, "readOnlyToMutable[kotlin\u2026eturn setOf(kotlinAnalog)");
            final FqName kotlinMutableAnalogFqName = value;
            final ClassDescriptor[] elements = { kotlinAnalog, null };
            final int n = 1;
            final ClassDescriptor builtInClassByFqName = builtIns.getBuiltInClassByFqName(kotlinMutableAnalogFqName);
            Intrinsics.checkExpressionValueIsNotNull(builtInClassByFqName, "builtIns.getBuiltInClass\u2026otlinMutableAnalogFqName)");
            elements[n] = builtInClassByFqName;
            return CollectionsKt__CollectionsKt.listOf(elements);
        }
        return SetsKt__SetsJVMKt.setOf(kotlinAnalog);
    }
    
    public final boolean isMutable(@Nullable final FqNameUnsafe fqNameUnsafe) {
        final Map map = JavaToKotlinClassMap.mutableToReadOnly;
        if (map == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        return map.containsKey(fqNameUnsafe);
    }
    
    public final boolean isMutable(@NotNull final ClassDescriptor mutable) {
        Intrinsics.checkParameterIsNotNull(mutable, "mutable");
        return this.isMutable(DescriptorUtils.getFqName(mutable));
    }
    
    public final boolean isMutable(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        final ClassDescriptor classDescriptor = TypeUtils.getClassDescriptor(type);
        return classDescriptor != null && this.isMutable(classDescriptor);
    }
    
    public final boolean isReadOnly(@Nullable final FqNameUnsafe fqNameUnsafe) {
        final Map map = JavaToKotlinClassMap.readOnlyToMutable;
        if (map == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        return map.containsKey(fqNameUnsafe);
    }
    
    public final boolean isReadOnly(@NotNull final ClassDescriptor readOnly) {
        Intrinsics.checkParameterIsNotNull(readOnly, "readOnly");
        return this.isReadOnly(DescriptorUtils.getFqName(readOnly));
    }
    
    public final boolean isReadOnly(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        final ClassDescriptor classDescriptor = TypeUtils.getClassDescriptor(type);
        return classDescriptor != null && this.isReadOnly(classDescriptor);
    }
    
    @NotNull
    public final ClassDescriptor convertMutableToReadOnly(@NotNull final ClassDescriptor mutable) {
        Intrinsics.checkParameterIsNotNull(mutable, "mutable");
        return this.convertToOppositeMutability(mutable, JavaToKotlinClassMap.mutableToReadOnly, "mutable");
    }
    
    @NotNull
    public final ClassDescriptor convertReadOnlyToMutable(@NotNull final ClassDescriptor readOnly) {
        Intrinsics.checkParameterIsNotNull(readOnly, "readOnly");
        return this.convertToOppositeMutability(readOnly, JavaToKotlinClassMap.readOnlyToMutable, "read-only");
    }
    
    private final ClassId classId(final Class<?> clazz) {
        final boolean b = !clazz.isPrimitive() && !clazz.isArray();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Invalid class: " + clazz));
        }
        final Class outer = clazz.getDeclaringClass();
        ClassId classId;
        if (outer == null) {
            Intrinsics.checkExpressionValueIsNotNull(classId = ClassId.topLevel(new FqName(clazz.getCanonicalName())), "ClassId.topLevel(FqName(clazz.canonicalName))");
        }
        else {
            Intrinsics.checkExpressionValueIsNotNull(classId = this.classId(outer).createNestedClassId(Name.identifier(clazz.getSimpleName())), "classId(outer).createNes\u2026tifier(clazz.simpleName))");
        }
        return classId;
    }
    
    private final ClassDescriptor convertToOppositeMutability(final ClassDescriptor descriptor, final Map<FqNameUnsafe, FqName> map, final String mutabilityKindName) {
        final FqName fqName = map.get(DescriptorUtils.getFqName(descriptor));
        if (fqName != null) {
            final FqName oppositeClassFqName = fqName;
            final ClassDescriptor builtInClassByFqName = DescriptorUtilsKt.getBuiltIns(descriptor).getBuiltInClassByFqName(oppositeClassFqName);
            Intrinsics.checkExpressionValueIsNotNull(builtInClassByFqName, "descriptor.builtIns.getB\u2026Name(oppositeClassFqName)");
            return builtInClassByFqName;
        }
        throw new IllegalArgumentException("Given class " + descriptor + " is not a " + mutabilityKindName + " collection");
    }
    
    private JavaToKotlinClassMap() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //    12: new             Ljava/lang/StringBuilder;
        //    15: dup            
        //    16: invokespecial   java/lang/StringBuilder.<init>:()V
        //    19: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.Function:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //    22: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    25: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toString:()Ljava/lang/String;
        //    28: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    31: ldc_w           "."
        //    34: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    37: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.Function:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //    40: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getClassNamePrefix:()Ljava/lang/String;
        //    43: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    46: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    49: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_FUNCTION_PREFIX:Ljava/lang/String;
        //    52: new             Ljava/lang/StringBuilder;
        //    55: dup            
        //    56: invokespecial   java/lang/StringBuilder.<init>:()V
        //    59: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.KFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //    62: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toString:()Ljava/lang/String;
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: ldc_w           "."
        //    74: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    77: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.KFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //    80: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getClassNamePrefix:()Ljava/lang/String;
        //    83: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    86: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    89: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX:Ljava/lang/String;
        //    92: new             Ljava/lang/StringBuilder;
        //    95: dup            
        //    96: invokespecial   java/lang/StringBuilder.<init>:()V
        //    99: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.SuspendFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   105: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toString:()Ljava/lang/String;
        //   108: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   111: ldc_w           "."
        //   114: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   117: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.SuspendFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //   120: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getClassNamePrefix:()Ljava/lang/String;
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_SUSPEND_FUNCTION_PREFIX:Ljava/lang/String;
        //   132: new             Ljava/lang/StringBuilder;
        //   135: dup            
        //   136: invokespecial   java/lang/StringBuilder.<init>:()V
        //   139: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.KSuspendFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //   142: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   145: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toString:()Ljava/lang/String;
        //   148: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   151: ldc_w           "."
        //   154: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   157: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.KSuspendFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //   160: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getClassNamePrefix:()Ljava/lang/String;
        //   163: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   166: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   169: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_SUSPEND_FUNCTION_PREFIX:Ljava/lang/String;
        //   172: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   175: dup            
        //   176: ldc_w           "kotlin.jvm.functions.FunctionN"
        //   179: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //   182: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   185: dup            
        //   186: ldc_w           "ClassId.topLevel(FqName(\u2026vm.functions.FunctionN\"))"
        //   189: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   192: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   195: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   198: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   201: dup            
        //   202: ldc_w           "FUNCTION_N_CLASS_ID.asSingleFqName()"
        //   205: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   208: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   211: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   214: dup            
        //   215: ldc_w           "kotlin.reflect.KFunction"
        //   218: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //   221: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   224: dup            
        //   225: ldc_w           "ClassId.topLevel(FqName(\u2026tlin.reflect.KFunction\"))"
        //   228: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   231: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   234: new             Ljava/util/HashMap;
        //   237: dup            
        //   238: invokespecial   java/util/HashMap.<init>:()V
        //   241: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.javaToKotlin:Ljava/util/HashMap;
        //   244: new             Ljava/util/HashMap;
        //   247: dup            
        //   248: invokespecial   java/util/HashMap.<init>:()V
        //   251: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.kotlinToJava:Ljava/util/HashMap;
        //   254: new             Ljava/util/HashMap;
        //   257: dup            
        //   258: invokespecial   java/util/HashMap.<init>:()V
        //   261: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutableToReadOnly:Ljava/util/HashMap;
        //   264: new             Ljava/util/HashMap;
        //   267: dup            
        //   268: invokespecial   java/util/HashMap.<init>:()V
        //   271: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.readOnlyToMutable:Ljava/util/HashMap;
        //   274: bipush          8
        //   276: anewarray       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   279: dup            
        //   280: iconst_0       
        //   281: aload_0        
        //   282: astore_1       
        //   283: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   286: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.iterable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   289: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   292: dup            
        //   293: ldc_w           "ClassId.topLevel(FQ_NAMES.iterable)"
        //   296: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   299: astore_2       
        //   300: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   303: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableIterable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   306: dup            
        //   307: ldc_w           "FQ_NAMES.mutableIterable"
        //   310: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   313: astore_3       
        //   314: istore          8
        //   316: astore          7
        //   318: astore          6
        //   320: iconst_0       
        //   321: istore          $i$f$mutabilityMapping
        //   323: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   326: dup            
        //   327: aload_2         /* kotlinReadOnly$iv */
        //   328: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   331: aload_3         /* kotlinMutable$iv */
        //   332: aload_2         /* kotlinReadOnly$iv */
        //   333: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   336: dup            
        //   337: ldc_w           "kotlinReadOnly.packageFqName"
        //   340: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   343: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   346: iconst_0       
        //   347: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   350: astore          mutableClassId$iv
        //   352: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   355: dup            
        //   356: aload_1         /* this_$iv */
        //   357: ldc_w           Ljava/lang/Iterable;.class
        //   360: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   363: aload_2         /* kotlinReadOnly$iv */
        //   364: aload           mutableClassId$iv
        //   366: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   369: astore          9
        //   371: aload           6
        //   373: aload           7
        //   375: iload           8
        //   377: aload           9
        //   379: aastore        
        //   380: dup            
        //   381: iconst_1       
        //   382: aload_0        
        //   383: astore_1       
        //   384: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   387: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.iterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   390: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   393: dup            
        //   394: ldc_w           "ClassId.topLevel(FQ_NAMES.iterator)"
        //   397: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   400: astore_2       
        //   401: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   404: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   407: dup            
        //   408: ldc_w           "FQ_NAMES.mutableIterator"
        //   411: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   414: astore_3       
        //   415: istore          8
        //   417: astore          7
        //   419: astore          6
        //   421: iconst_0       
        //   422: istore          $i$f$mutabilityMapping
        //   424: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   427: dup            
        //   428: aload_2         /* kotlinReadOnly$iv */
        //   429: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   432: aload_3         /* kotlinMutable$iv */
        //   433: aload_2         /* kotlinReadOnly$iv */
        //   434: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   437: dup            
        //   438: ldc_w           "kotlinReadOnly.packageFqName"
        //   441: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   444: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   447: iconst_0       
        //   448: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   451: astore          mutableClassId$iv
        //   453: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   456: dup            
        //   457: aload_1         /* this_$iv */
        //   458: ldc_w           Ljava/util/Iterator;.class
        //   461: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   464: aload_2         /* kotlinReadOnly$iv */
        //   465: aload           mutableClassId$iv
        //   467: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   470: astore          9
        //   472: aload           6
        //   474: aload           7
        //   476: iload           8
        //   478: aload           9
        //   480: aastore        
        //   481: dup            
        //   482: iconst_2       
        //   483: aload_0        
        //   484: astore_1       
        //   485: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   488: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.collection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   491: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   494: dup            
        //   495: ldc_w           "ClassId.topLevel(FQ_NAMES.collection)"
        //   498: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   501: astore_2       
        //   502: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   505: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableCollection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   508: dup            
        //   509: ldc_w           "FQ_NAMES.mutableCollection"
        //   512: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   515: astore_3       
        //   516: istore          8
        //   518: astore          7
        //   520: astore          6
        //   522: iconst_0       
        //   523: istore          $i$f$mutabilityMapping
        //   525: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   528: dup            
        //   529: aload_2         /* kotlinReadOnly$iv */
        //   530: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   533: aload_3         /* kotlinMutable$iv */
        //   534: aload_2         /* kotlinReadOnly$iv */
        //   535: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   538: dup            
        //   539: ldc_w           "kotlinReadOnly.packageFqName"
        //   542: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   545: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   548: iconst_0       
        //   549: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   552: astore          mutableClassId$iv
        //   554: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   557: dup            
        //   558: aload_1         /* this_$iv */
        //   559: ldc             Ljava/util/Collection;.class
        //   561: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   564: aload_2         /* kotlinReadOnly$iv */
        //   565: aload           mutableClassId$iv
        //   567: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   570: astore          9
        //   572: aload           6
        //   574: aload           7
        //   576: iload           8
        //   578: aload           9
        //   580: aastore        
        //   581: dup            
        //   582: iconst_3       
        //   583: aload_0        
        //   584: astore_1       
        //   585: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   588: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.list:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   591: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   594: dup            
        //   595: ldc_w           "ClassId.topLevel(FQ_NAMES.list)"
        //   598: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   601: astore_2       
        //   602: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   605: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableList:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   608: dup            
        //   609: ldc_w           "FQ_NAMES.mutableList"
        //   612: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   615: astore_3       
        //   616: istore          8
        //   618: astore          7
        //   620: astore          6
        //   622: iconst_0       
        //   623: istore          $i$f$mutabilityMapping
        //   625: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   628: dup            
        //   629: aload_2         /* kotlinReadOnly$iv */
        //   630: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   633: aload_3         /* kotlinMutable$iv */
        //   634: aload_2         /* kotlinReadOnly$iv */
        //   635: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   638: dup            
        //   639: ldc_w           "kotlinReadOnly.packageFqName"
        //   642: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   645: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   648: iconst_0       
        //   649: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   652: astore          mutableClassId$iv
        //   654: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   657: dup            
        //   658: aload_1         /* this_$iv */
        //   659: ldc_w           Ljava/util/List;.class
        //   662: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   665: aload_2         /* kotlinReadOnly$iv */
        //   666: aload           mutableClassId$iv
        //   668: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   671: astore          9
        //   673: aload           6
        //   675: aload           7
        //   677: iload           8
        //   679: aload           9
        //   681: aastore        
        //   682: dup            
        //   683: iconst_4       
        //   684: aload_0        
        //   685: astore_1       
        //   686: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   689: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.set:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   692: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   695: dup            
        //   696: ldc_w           "ClassId.topLevel(FQ_NAMES.set)"
        //   699: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   702: astore_2       
        //   703: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   706: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableSet:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   709: dup            
        //   710: ldc_w           "FQ_NAMES.mutableSet"
        //   713: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   716: astore_3       
        //   717: istore          8
        //   719: astore          7
        //   721: astore          6
        //   723: iconst_0       
        //   724: istore          $i$f$mutabilityMapping
        //   726: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   729: dup            
        //   730: aload_2         /* kotlinReadOnly$iv */
        //   731: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   734: aload_3         /* kotlinMutable$iv */
        //   735: aload_2         /* kotlinReadOnly$iv */
        //   736: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   739: dup            
        //   740: ldc_w           "kotlinReadOnly.packageFqName"
        //   743: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   746: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   749: iconst_0       
        //   750: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   753: astore          mutableClassId$iv
        //   755: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   758: dup            
        //   759: aload_1         /* this_$iv */
        //   760: ldc_w           Ljava/util/Set;.class
        //   763: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   766: aload_2         /* kotlinReadOnly$iv */
        //   767: aload           mutableClassId$iv
        //   769: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   772: astore          9
        //   774: aload           6
        //   776: aload           7
        //   778: iload           8
        //   780: aload           9
        //   782: aastore        
        //   783: dup            
        //   784: iconst_5       
        //   785: aload_0        
        //   786: astore_1       
        //   787: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   790: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.listIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   793: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   796: dup            
        //   797: ldc_w           "ClassId.topLevel(FQ_NAMES.listIterator)"
        //   800: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   803: astore_2       
        //   804: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   807: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableListIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   810: dup            
        //   811: ldc_w           "FQ_NAMES.mutableListIterator"
        //   814: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   817: astore_3       
        //   818: istore          8
        //   820: astore          7
        //   822: astore          6
        //   824: iconst_0       
        //   825: istore          $i$f$mutabilityMapping
        //   827: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   830: dup            
        //   831: aload_2         /* kotlinReadOnly$iv */
        //   832: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   835: aload_3         /* kotlinMutable$iv */
        //   836: aload_2         /* kotlinReadOnly$iv */
        //   837: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   840: dup            
        //   841: ldc_w           "kotlinReadOnly.packageFqName"
        //   844: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   847: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   850: iconst_0       
        //   851: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   854: astore          mutableClassId$iv
        //   856: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   859: dup            
        //   860: aload_1         /* this_$iv */
        //   861: ldc_w           Ljava/util/ListIterator;.class
        //   864: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   867: aload_2         /* kotlinReadOnly$iv */
        //   868: aload           mutableClassId$iv
        //   870: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   873: astore          9
        //   875: aload           6
        //   877: aload           7
        //   879: iload           8
        //   881: aload           9
        //   883: aastore        
        //   884: dup            
        //   885: bipush          6
        //   887: aload_0        
        //   888: astore_1       
        //   889: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   892: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   895: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   898: dup            
        //   899: ldc_w           "ClassId.topLevel(FQ_NAMES.map)"
        //   902: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   905: astore_2       
        //   906: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   909: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableMap:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   912: dup            
        //   913: ldc_w           "FQ_NAMES.mutableMap"
        //   916: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   919: astore_3       
        //   920: istore          8
        //   922: astore          7
        //   924: astore          6
        //   926: iconst_0       
        //   927: istore          $i$f$mutabilityMapping
        //   929: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   932: dup            
        //   933: aload_2         /* kotlinReadOnly$iv */
        //   934: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   937: aload_3         /* kotlinMutable$iv */
        //   938: aload_2         /* kotlinReadOnly$iv */
        //   939: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   942: dup            
        //   943: ldc_w           "kotlinReadOnly.packageFqName"
        //   946: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   949: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   952: iconst_0       
        //   953: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   956: astore          mutableClassId$iv
        //   958: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   961: dup            
        //   962: aload_1         /* this_$iv */
        //   963: ldc             Ljava/util/Map;.class
        //   965: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   968: aload_2         /* kotlinReadOnly$iv */
        //   969: aload           mutableClassId$iv
        //   971: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   974: astore          9
        //   976: aload           6
        //   978: aload           7
        //   980: iload           8
        //   982: aload           9
        //   984: aastore        
        //   985: dup            
        //   986: bipush          7
        //   988: aload_0        
        //   989: astore_1       
        //   990: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   993: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   996: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   999: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1002: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mapEntry:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1005: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1008: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1011: dup            
        //  1012: ldc_w           "ClassId.topLevel(FQ_NAME\u2026MES.mapEntry.shortName())"
        //  1015: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1018: astore_2       
        //  1019: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1022: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.mutableMapEntry:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1025: dup            
        //  1026: ldc_w           "FQ_NAMES.mutableMapEntry"
        //  1029: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1032: astore_3       
        //  1033: istore          8
        //  1035: astore          7
        //  1037: astore          6
        //  1039: iconst_0       
        //  1040: istore          $i$f$mutabilityMapping
        //  1042: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1045: dup            
        //  1046: aload_2         /* kotlinReadOnly$iv */
        //  1047: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1050: aload_3         /* kotlinMutable$iv */
        //  1051: aload_2         /* kotlinReadOnly$iv */
        //  1052: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1055: dup            
        //  1056: ldc_w           "kotlinReadOnly.packageFqName"
        //  1059: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1062: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1065: iconst_0       
        //  1066: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //  1069: astore          mutableClassId$iv
        //  1071: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //  1074: dup            
        //  1075: aload_1         /* this_$iv */
        //  1076: ldc_w           Ljava/util/Map$Entry;.class
        //  1079: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.access$classId:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1082: aload_2         /* kotlinReadOnly$iv */
        //  1083: aload           mutableClassId$iv
        //  1085: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1088: astore          9
        //  1090: aload           6
        //  1092: aload           7
        //  1094: iload           8
        //  1096: aload           9
        //  1098: aastore        
        //  1099: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1102: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutabilityMappings:Ljava/util/List;
        //  1105: aload_0        
        //  1106: ldc             Ljava/lang/Object;.class
        //  1108: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1111: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.any:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1114: dup            
        //  1115: ldc_w           "FQ_NAMES.any"
        //  1118: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1121: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //  1124: aload_0        
        //  1125: ldc             Ljava/lang/String;.class
        //  1127: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1130: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.string:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1133: dup            
        //  1134: ldc_w           "FQ_NAMES.string"
        //  1137: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1140: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //  1143: aload_0        
        //  1144: ldc             Ljava/lang/CharSequence;.class
        //  1146: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1149: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.charSequence:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1152: dup            
        //  1153: ldc_w           "FQ_NAMES.charSequence"
        //  1156: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1159: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //  1162: aload_0        
        //  1163: ldc_w           Ljava/lang/Throwable;.class
        //  1166: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1169: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.throwable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1172: dup            
        //  1173: ldc_w           "FQ_NAMES.throwable"
        //  1176: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1179: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //  1182: aload_0        
        //  1183: ldc_w           Ljava/lang/Cloneable;.class
        //  1186: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1189: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.cloneable:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1192: dup            
        //  1193: ldc_w           "FQ_NAMES.cloneable"
        //  1196: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1199: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //  1202: aload_0        
        //  1203: ldc_w           Ljava/lang/Number;.class
        //  1206: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1209: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.number:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1212: dup            
        //  1213: ldc_w           "FQ_NAMES.number"
        //  1216: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1219: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //  1222: aload_0        
        //  1223: ldc_w           Ljava/lang/Comparable;.class
        //  1226: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1229: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.comparable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1232: dup            
        //  1233: ldc_w           "FQ_NAMES.comparable"
        //  1236: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1239: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //  1242: aload_0        
        //  1243: ldc_w           Ljava/lang/Enum;.class
        //  1246: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1249: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames._enum:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1252: dup            
        //  1253: ldc_w           "FQ_NAMES._enum"
        //  1256: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1259: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //  1262: aload_0        
        //  1263: ldc_w           Ljava/lang/annotation/Annotation;.class
        //  1266: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1269: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.annotation:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1272: dup            
        //  1273: ldc_w           "FQ_NAMES.annotation"
        //  1276: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1279: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //  1282: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutabilityMappings:Ljava/util/List;
        //  1285: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  1290: astore_2       
        //  1291: aload_2        
        //  1292: invokeinterface java/util/Iterator.hasNext:()Z
        //  1297: ifeq            1318
        //  1300: aload_2        
        //  1301: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1306: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //  1309: astore_1        /* platformCollection */
        //  1310: aload_0        
        //  1311: aload_1         /* platformCollection */
        //  1312: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addMapping:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;)V
        //  1315: goto            1291
        //  1318: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1321: astore_3       
        //  1322: aload_3        
        //  1323: arraylength    
        //  1324: istore          4
        //  1326: iconst_0       
        //  1327: istore_2       
        //  1328: iload_2        
        //  1329: iload           4
        //  1331: if_icmpge       1379
        //  1334: aload_3        
        //  1335: iload_2        
        //  1336: aaload         
        //  1337: astore_1        /* jvmType */
        //  1338: aload_0        
        //  1339: aload_1         /* jvmType */
        //  1340: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1343: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1346: dup            
        //  1347: ldc_w           "ClassId.topLevel(jvmType.wrapperFqName)"
        //  1350: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1353: aload_1         /* jvmType */
        //  1354: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getPrimitiveType:()Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
        //  1357: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getPrimitiveFqName:(Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1360: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1363: dup            
        //  1364: ldc_w           "ClassId.topLevel(KotlinB\u2026e(jvmType.primitiveType))"
        //  1367: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1370: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1373: iinc            2, 1
        //  1376: goto            1328
        //  1379: getstatic       kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping;
        //  1382: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.allClassesWithIntrinsicCompanions:()Ljava/util/Set;
        //  1385: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //  1390: astore_2       
        //  1391: aload_2        
        //  1392: invokeinterface java/util/Iterator.hasNext:()Z
        //  1397: ifeq            1480
        //  1400: aload_2        
        //  1401: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1406: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1409: astore_1        /* classId */
        //  1410: aload_0        
        //  1411: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1414: dup            
        //  1415: new             Ljava/lang/StringBuilder;
        //  1418: dup            
        //  1419: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1422: ldc_w           "kotlin.jvm.internal."
        //  1425: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1428: aload_1         /* classId */
        //  1429: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1432: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //  1435: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1438: ldc_w           "CompanionObject"
        //  1441: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1444: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1447: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1450: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1453: dup            
        //  1454: ldc_w           "ClassId.topLevel(FqName(\u2026g() + \"CompanionObject\"))"
        //  1457: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1460: aload_1         /* classId */
        //  1461: getstatic       kotlin/reflect/jvm/internal/impl/name/SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT:Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1464: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1467: dup            
        //  1468: ldc_w           "classId.createNestedClas\u2026AME_FOR_COMPANION_OBJECT)"
        //  1471: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1474: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1477: goto            1391
        //  1480: iconst_0       
        //  1481: istore_1       
        //  1482: bipush          23
        //  1484: istore_2       
        //  1485: iload_1        
        //  1486: iload_2        
        //  1487: if_icmpge       1582
        //  1490: aload_0        
        //  1491: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1494: dup            
        //  1495: new             Ljava/lang/StringBuilder;
        //  1498: dup            
        //  1499: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1502: ldc_w           "kotlin.jvm.functions.Function"
        //  1505: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1508: iload_1         /* i */
        //  1509: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1512: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1515: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1518: invokestatic    kotlin/reflect/jvm/internal/impl/name/ClassId.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1521: dup            
        //  1522: ldc_w           "ClassId.topLevel(FqName(\u2026m.functions.Function$i\"))"
        //  1525: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1528: iload_1         /* i */
        //  1529: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getFunctionClassId:(I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1532: dup            
        //  1533: ldc_w           "KotlinBuiltIns.getFunctionClassId(i)"
        //  1536: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1539: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1542: aload_0        
        //  1543: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1546: dup            
        //  1547: new             Ljava/lang/StringBuilder;
        //  1550: dup            
        //  1551: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1554: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX:Ljava/lang/String;
        //  1557: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1560: iload_1         /* i */
        //  1561: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1564: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1567: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1570: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1573: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1576: iinc            i, 1
        //  1579: goto            1485
        //  1582: iconst_0       
        //  1583: istore_1       
        //  1584: bipush          22
        //  1586: istore_2       
        //  1587: iload_1        
        //  1588: iload_2        
        //  1589: if_icmpge       1670
        //  1592: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.KSuspendFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //  1595: astore_3        /* kSuspendFunction */
        //  1596: new             Ljava/lang/StringBuilder;
        //  1599: dup            
        //  1600: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1603: aload_3         /* kSuspendFunction */
        //  1604: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1607: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.toString:()Ljava/lang/String;
        //  1610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1613: ldc_w           "."
        //  1616: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1619: aload_3         /* kSuspendFunction */
        //  1620: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.getClassNamePrefix:()Ljava/lang/String;
        //  1623: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1626: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1629: astore          kSuspendFun
        //  1631: aload_0        
        //  1632: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1635: dup            
        //  1636: new             Ljava/lang/StringBuilder;
        //  1639: dup            
        //  1640: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1643: aload           kSuspendFun
        //  1645: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1648: iload_1         /* i */
        //  1649: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1652: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1655: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1658: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1661: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1664: iinc            i, 1
        //  1667: goto            1587
        //  1670: aload_0        
        //  1671: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //  1674: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.nothing:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1677: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1680: dup            
        //  1681: ldc_w           "FQ_NAMES.nothing.toSafe()"
        //  1684: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1687: aload_0        
        //  1688: ldc_w           Ljava/lang/Void;.class
        //  1691: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1694: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1697: return         
        //    StackMapTable: 00 0A FE 05 0B 07 00 02 00 07 01 FE F9 00 1A FF 00 09 00 05 07 00 02 00 01 07 02 92 01 00 00 FF 00 32 00 01 07 00 02 00 00 FD 00 0B 00 07 01 FE F9 00 58 FD 00 04 01 01 F9 00 60 FD 00 04 01 01 F9 00 52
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
    
    public static final class PlatformMutabilityMapping
    {
        @NotNull
        private final ClassId javaClass;
        @NotNull
        private final ClassId kotlinReadOnly;
        @NotNull
        private final ClassId kotlinMutable;
        
        @NotNull
        public final ClassId getJavaClass() {
            return this.javaClass;
        }
        
        public PlatformMutabilityMapping(@NotNull final ClassId javaClass, @NotNull final ClassId kotlinReadOnly, @NotNull final ClassId kotlinMutable) {
            Intrinsics.checkParameterIsNotNull(javaClass, "javaClass");
            Intrinsics.checkParameterIsNotNull(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.checkParameterIsNotNull(kotlinMutable, "kotlinMutable");
            this.javaClass = javaClass;
            this.kotlinReadOnly = kotlinReadOnly;
            this.kotlinMutable = kotlinMutable;
        }
        
        @NotNull
        public final ClassId component1() {
            return this.javaClass;
        }
        
        @NotNull
        public final ClassId component2() {
            return this.kotlinReadOnly;
        }
        
        @NotNull
        public final ClassId component3() {
            return this.kotlinMutable;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.javaClass + ", kotlinReadOnly=" + this.kotlinReadOnly + ", kotlinMutable=" + this.kotlinMutable + ")";
        }
        
        @Override
        public int hashCode() {
            final ClassId javaClass = this.javaClass;
            final int n = ((javaClass != null) ? javaClass.hashCode() : 0) * 31;
            final ClassId kotlinReadOnly = this.kotlinReadOnly;
            final int n2 = (n + ((kotlinReadOnly != null) ? kotlinReadOnly.hashCode() : 0)) * 31;
            final ClassId kotlinMutable = this.kotlinMutable;
            return n2 + ((kotlinMutable != null) ? kotlinMutable.hashCode() : 0);
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof PlatformMutabilityMapping) {
                    final PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping)o;
                    if (Intrinsics.areEqual(this.javaClass, platformMutabilityMapping.javaClass) && Intrinsics.areEqual(this.kotlinReadOnly, platformMutabilityMapping.kotlinReadOnly) && Intrinsics.areEqual(this.kotlinMutable, platformMutabilityMapping.kotlinMutable)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
}
