// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import java.util.Map;
import kotlin.reflect.KParameter;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import java.util.List;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KCallable;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.KTypeImpl;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.KType;
import kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.reflect.KClass;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000Z\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\u001a+\u0010S\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00022\b\u0010T\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010U\u001a!\u0010V\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u0002H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001c\u0010W\u001a\u000203*\u0006\u0012\u0002\b\u00030\u00022\n\u0010X\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0007\u001a\u001c\u0010Y\u001a\u000203*\u0006\u0012\u0002\b\u00030\u00022\n\u0010Z\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0007\u001a-\u0010[\u001a\u0004\u0018\u0001H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00022\b\u0010T\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010U\",\u0010\u0000\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"(\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\"$\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013\",\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\",\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"B\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\",\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\">\u0010#\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u00030$0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\",\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006\"\"\u0010+\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010.\",\u0010/\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u001c\u00102\u001a\u000203*\u0006\u0012\u0002\b\u0003048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00105\"\u001c\u00106\u001a\u000203*\u0006\u0012\u0002\b\u0003048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00105\",\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010\u0004\u001a\u0004\b9\u0010\u0006\"B\u0010:\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006\",\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u0010\u0004\u001a\u0004\b?\u0010\u0006\">\u0010@\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u00030$0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010\u0004\u001a\u0004\bB\u0010\u0006\"6\u0010C\u001a\n\u0012\u0004\u0012\u0002H\u001d\u0018\u00010\u0015\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010\u0004\u001a\u0004\bE\u0010F\",\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bH\u0010\u0004\u001a\u0004\bI\u0010\u0006\",\u0010J\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030K0\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0004\u001a\u0004\bM\u0010\u0006\",\u0010N\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020O*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bP\u0010\u0004\u001a\u0004\bQ\u0010R¨\u0006\\" }, d2 = { "allSuperclasses", "", "Lkotlin/reflect/KClass;", "allSuperclasses$annotations", "(Lkotlin/reflect/KClass;)V", "getAllSuperclasses", "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "allSupertypes", "Lkotlin/reflect/KType;", "allSupertypes$annotations", "getAllSupertypes", "companionObject", "companionObject$annotations", "getCompanionObject", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;", "companionObjectInstance", "", "companionObjectInstance$annotations", "getCompanionObjectInstance", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "declaredFunctions", "Lkotlin/reflect/KFunction;", "declaredFunctions$annotations", "getDeclaredFunctions", "declaredMemberExtensionFunctions", "declaredMemberExtensionFunctions$annotations", "getDeclaredMemberExtensionFunctions", "declaredMemberExtensionProperties", "Lkotlin/reflect/KProperty2;", "T", "declaredMemberExtensionProperties$annotations", "getDeclaredMemberExtensionProperties", "declaredMemberFunctions", "declaredMemberFunctions$annotations", "getDeclaredMemberFunctions", "declaredMemberProperties", "Lkotlin/reflect/KProperty1;", "declaredMemberProperties$annotations", "getDeclaredMemberProperties", "declaredMembers", "Lkotlin/reflect/KCallable;", "declaredMembers$annotations", "getDeclaredMembers", "defaultType", "defaultType$annotations", "getDefaultType", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KType;", "functions", "functions$annotations", "getFunctions", "isExtension", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z", "isNotExtension", "memberExtensionFunctions", "memberExtensionFunctions$annotations", "getMemberExtensionFunctions", "memberExtensionProperties", "memberExtensionProperties$annotations", "getMemberExtensionProperties", "memberFunctions", "memberFunctions$annotations", "getMemberFunctions", "memberProperties", "memberProperties$annotations", "getMemberProperties", "primaryConstructor", "primaryConstructor$annotations", "getPrimaryConstructor", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KFunction;", "staticFunctions", "staticFunctions$annotations", "getStaticFunctions", "staticProperties", "Lkotlin/reflect/KProperty0;", "staticProperties$annotations", "getStaticProperties", "superclasses", "", "superclasses$annotations", "getSuperclasses", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "cast", "value", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "createInstance", "isSubclassOf", "base", "isSuperclassOf", "derived", "safeCast", "kotlin-reflection" })
@JvmName(name = "KClasses")
public final class KClasses
{
    @Nullable
    public static final <T> KFunction<T> getPrimaryConstructor(@NotNull final KClass<T> $this$primaryConstructor) {
        Intrinsics.checkParameterIsNotNull($this$primaryConstructor, "$this$primaryConstructor");
        final Iterable $this$firstOrNull$iv = ((KClassImpl)$this$primaryConstructor).getConstructors();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final KFunction it = (KFunction)element$iv;
            final int n = 0;
            final KFunction kFunction = it;
            if (kFunction == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            }
            final FunctionDescriptor descriptor = ((KFunctionImpl)kFunction).getDescriptor();
            if (descriptor == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            }
            if (((ConstructorDescriptor)descriptor).isPrimary()) {
                final Object o = element$iv;
                return (KFunction<T>)o;
            }
        }
        final Object o = null;
        return (KFunction<T>)o;
    }
    
    @Nullable
    public static final KClass<?> getCompanionObject(@NotNull final KClass<?> $this$companionObject) {
        Intrinsics.checkParameterIsNotNull($this$companionObject, "$this$companionObject");
        final Iterable $this$firstOrNull$iv = $this$companionObject.getNestedClasses();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final KClass it = (KClass)element$iv;
            final int n = 0;
            final KClass kClass = it;
            if (kClass == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            }
            if (((KClassImpl)kClass).getDescriptor().isCompanionObject()) {
                final Object o = element$iv;
                return (KClass<?>)o;
            }
        }
        final Object o = null;
        return (KClass<?>)o;
    }
    
    @Nullable
    public static final Object getCompanionObjectInstance(@NotNull final KClass<?> $this$companionObjectInstance) {
        Intrinsics.checkParameterIsNotNull($this$companionObjectInstance, "$this$companionObjectInstance");
        final KClass<?> companionObject = getCompanionObject($this$companionObjectInstance);
        return (companionObject != null) ? companionObject.getObjectInstance() : null;
    }
    
    @NotNull
    @java.lang.Deprecated
    public static final KType getDefaultType(@NotNull final KClass<?> $this$defaultType) {
        Intrinsics.checkParameterIsNotNull($this$defaultType, "$this$defaultType");
        final SimpleType defaultType = ((KClassImpl)$this$defaultType).getDescriptor().getDefaultType();
        Intrinsics.checkExpressionValueIsNotNull(defaultType, "(this as KClassImpl<*>).descriptor.defaultType");
        return new KTypeImpl(defaultType, (Function0<? extends Type>)new KClasses$defaultType.KClasses$defaultType$1((KClass)$this$defaultType));
    }
    
    @NotNull
    public static final Collection<KCallable<?>> getDeclaredMembers(@NotNull final KClass<?> $this$declaredMembers) {
        Intrinsics.checkParameterIsNotNull($this$declaredMembers, "$this$declaredMembers");
        return (Collection<KCallable<?>>)((KClassImpl.Data)((KClassImpl)$this$declaredMembers).getData().invoke()).getDeclaredMembers();
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getFunctions(@NotNull final KClass<?> $this$functions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$functions"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$functions */
        //     7: invokeinterface kotlin/reflect/KClass.getMembers:()Ljava/util/Collection;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$filterIsInstance$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$filterIsInstance */
        //    18: aload_1         /* $this$filterIsInstance$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterIsInstanceTo
        //    35: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            83
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv$iv
        //    62: aload           element$iv$iv
        //    64: instanceof      Lkotlin/reflect/KFunction;
        //    67: ifeq            43
        //    70: aload           destination$iv$iv
        //    72: aload           element$iv$iv
        //    74: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    79: pop            
        //    80: goto            43
        //    83: aload           destination$iv$iv
        //    85: checkcast       Ljava/util/List;
        //    88: checkcast       Ljava/util/Collection;
        //    91: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 02 FF 00 2B 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 F9 00 27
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
    public static final Collection<KFunction<?>> getStaticFunctions(@NotNull final KClass<?> $this$staticFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$staticFunctions"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$staticFunctions */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filterIsInstance$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filterIsInstance */
        //    29: aload_1         /* $this$filterIsInstance$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterIsInstanceTo
        //    46: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            94
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: instanceof      Lkotlin/reflect/KFunction;
        //    78: ifeq            54
        //    81: aload           destination$iv$iv
        //    83: aload           element$iv$iv
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            54
        //    94: aload           destination$iv$iv
        //    96: checkcast       Ljava/util/List;
        //    99: checkcast       Ljava/util/Collection;
        //   102: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 02 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 F9 00 27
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
    public static final Collection<KFunction<?>> getMemberFunctions(@NotNull final KClass<?> $this$memberFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$memberFunctions"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$memberFunctions */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$memberFunctions$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KFunction;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final Collection<KFunction<?>> getMemberExtensionFunctions(@NotNull final KClass<?> $this$memberExtensionFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$memberExtensionFunctions"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$memberExtensionFunctions */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$memberExtensionFunctions$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KFunction;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final Collection<KFunction<?>> getDeclaredFunctions(@NotNull final KClass<?> $this$declaredFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$declaredFunctions"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$declaredFunctions */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filterIsInstance$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filterIsInstance */
        //    29: aload_1         /* $this$filterIsInstance$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterIsInstanceTo
        //    46: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            94
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: instanceof      Lkotlin/reflect/KFunction;
        //    78: ifeq            54
        //    81: aload           destination$iv$iv
        //    83: aload           element$iv$iv
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            54
        //    94: aload           destination$iv$iv
        //    96: checkcast       Ljava/util/List;
        //    99: checkcast       Ljava/util/Collection;
        //   102: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 02 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 F9 00 27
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
    public static final Collection<KFunction<?>> getDeclaredMemberFunctions(@NotNull final KClass<?> $this$declaredMemberFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$declaredMemberFunctions"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$declaredMemberFunctions */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$declaredMemberFunctions$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KFunction;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final Collection<KFunction<?>> getDeclaredMemberExtensionFunctions(@NotNull final KClass<?> $this$declaredMemberExtensionFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$declaredMemberExtensionFunctions"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$declaredMemberExtensionFunctions */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$declaredMemberExtensionFunctions$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KFunction;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final Collection<KProperty0<?>> getStaticProperties(@NotNull final KClass<?> $this$staticProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$staticProperties"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$staticProperties */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$staticProperties$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KProperty0;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KProperty0<*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final <T> Collection<KProperty1<T, ?>> getMemberProperties(@NotNull final KClass<T> $this$memberProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$memberProperties"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$memberProperties */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$memberProperties$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KProperty1;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty1<TT;*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final <T> Collection<KProperty2<T, ?, ?>> getMemberExtensionProperties(@NotNull final KClass<T> $this$memberExtensionProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$memberExtensionProperties"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$memberExtensionProperties */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$memberExtensionProperties$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KProperty2;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty2<TT;**>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final <T> Collection<KProperty1<T, ?>> getDeclaredMemberProperties(@NotNull final KClass<T> $this$declaredMemberProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$declaredMemberProperties"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$declaredMemberProperties */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$declaredMemberProperties$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KProperty1;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty1<TT;*>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    public static final <T> Collection<KProperty2<T, ?, ?>> getDeclaredMemberExtensionProperties(@NotNull final KClass<T> $this$declaredMemberExtensionProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$declaredMemberExtensionProperties"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$declaredMemberExtensionProperties */
        //     8: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/ReflectProperties$LazyVal.invoke:()Ljava/lang/Object;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$filter$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$filter */
        //    29: aload_1         /* $this$filter$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$filterTo
        //    46: aload_3         /* $this$filterTo$iv$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            120
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           element$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-filter-KClasses$declaredMemberExtensionProperties$1
        //    83: aload           it
        //    85: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    88: ifeq            103
        //    91: aload           it
        //    93: instanceof      Lkotlin/reflect/KProperty2;
        //    96: ifeq            103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: ifeq            54
        //   107: aload           destination$iv$iv
        //   109: aload           element$iv$iv
        //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   116: pop            
        //   117: goto            54
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty2<TT;**>;>;
        //    StackMapTable: 00 04 FF 00 36 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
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
    
    private static final boolean isExtension(@NotNull final KCallableImpl<?> $this$isExtension) {
        return $this$isExtension.getDescriptor().getExtensionReceiverParameter() != null;
    }
    
    private static final boolean isNotExtension(@NotNull final KCallableImpl<?> $this$isNotExtension) {
        return !isExtension($this$isNotExtension);
    }
    
    @NotNull
    public static final List<KClass<?>> getSuperclasses(@NotNull final KClass<?> $this$superclasses) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$superclasses"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$superclasses */
        //     8: invokeinterface kotlin/reflect/KClass.getSupertypes:()Ljava/util/List;
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_1        /* $this$mapNotNull$iv */
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$mapNotNull */
        //    19: aload_1         /* $this$mapNotNull$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: invokespecial   java/util/ArrayList.<init>:()V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapNotNullTo
        //    36: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    37: astore          $this$forEach$iv$iv$iv
        //    39: iconst_0       
        //    40: istore          $i$f$forEach
        //    42: aload           $this$forEach$iv$iv$iv
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          8
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            143
        //    61: aload           8
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv$iv$iv
        //    70: aload           element$iv$iv$iv
        //    72: astore          element$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    77: aload           element$iv$iv
        //    79: checkcast       Lkotlin/reflect/KType;
        //    82: astore          it
        //    84: iconst_0       
        //    85: istore          $i$a$-mapNotNull-KClasses$superclasses$1
        //    87: aload           it
        //    89: invokeinterface kotlin/reflect/KType.getClassifier:()Lkotlin/reflect/KClassifier;
        //    94: dup            
        //    95: instanceof      Lkotlin/reflect/KClass;
        //    98: ifne            103
        //   101: pop            
        //   102: aconst_null    
        //   103: checkcast       Lkotlin/reflect/KClass;
        //   106: dup            
        //   107: ifnull          138
        //   110: astore          14
        //   112: iconst_0       
        //   113: istore          15
        //   115: iconst_0       
        //   116: istore          16
        //   118: aload           14
        //   120: astore          it$iv$iv
        //   122: iconst_0       
        //   123: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   125: aload           destination$iv$iv
        //   127: aload           it$iv$iv
        //   129: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   134: pop            
        //   135: goto            139
        //   138: pop            
        //   139: nop            
        //   140: goto            51
        //   143: nop            
        //   144: aload           destination$iv$iv
        //   146: checkcast       Ljava/util/List;
        //   149: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/List<Lkotlin/reflect/KClass<*>;>;
        //    StackMapTable: 00 05 FF 00 33 00 09 00 00 00 00 07 01 08 00 00 00 07 00 91 00 00 73 07 01 64 62 07 00 BE 00 FF 00 03 00 05 00 00 00 00 07 01 08 00 00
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
    public static final Collection<KType> getAllSupertypes(@NotNull final KClass<?> $this$allSupertypes) {
        Intrinsics.checkParameterIsNotNull($this$allSupertypes, "$this$allSupertypes");
        final Collection<KType> dfs = DFS.dfs($this$allSupertypes.getSupertypes(), (DFS.Neighbors<Object>)KClasses$allSupertypes.KClasses$allSupertypes$1.INSTANCE, new DFS.VisitedWithSet<Object>(), (DFS.NodeHandler<Object, Collection<KType>>)new KClasses$allSupertypes.KClasses$allSupertypes$2());
        Intrinsics.checkExpressionValueIsNotNull(dfs, "DFS.dfs(\n            sup\u2026    }\n            }\n    )");
        return dfs;
    }
    
    @NotNull
    public static final Collection<KClass<?>> getAllSuperclasses(@NotNull final KClass<?> $this$allSuperclasses) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$allSuperclasses"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$allSuperclasses */
        //     8: invokestatic    kotlin/reflect/full/KClasses.getAllSupertypes:(Lkotlin/reflect/KClass;)Ljava/util/Collection;
        //    11: checkcast       Ljava/lang/Iterable;
        //    14: astore_1        /* $this$map$iv */
        //    15: iconst_0       
        //    16: istore_2        /* $i$f$map */
        //    17: aload_1         /* $this$map$iv */
        //    18: astore_3       
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: aload_1         /* $this$map$iv */
        //    24: bipush          10
        //    26: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    29: invokespecial   java/util/ArrayList.<init>:(I)V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore          destination$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$mapTo
        //    40: aload_3         /* $this$mapTo$iv$iv */
        //    41: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    46: astore          6
        //    48: aload           6
        //    50: invokeinterface java/util/Iterator.hasNext:()Z
        //    55: ifeq            155
        //    58: aload           6
        //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    65: astore          item$iv$iv
        //    67: aload           destination$iv$iv
        //    69: aload           item$iv$iv
        //    71: checkcast       Lkotlin/reflect/KType;
        //    74: astore          8
        //    76: astore          10
        //    78: iconst_0       
        //    79: istore          $i$a$-map-KClasses$allSuperclasses$1
        //    81: aload           supertype
        //    83: invokeinterface kotlin/reflect/KType.getClassifier:()Lkotlin/reflect/KClassifier;
        //    88: dup            
        //    89: instanceof      Lkotlin/reflect/KClass;
        //    92: ifne            97
        //    95: pop            
        //    96: aconst_null    
        //    97: checkcast       Lkotlin/reflect/KClass;
        //   100: dup            
        //   101: ifnull          107
        //   104: goto            140
        //   107: pop            
        //   108: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   111: dup            
        //   112: new             Ljava/lang/StringBuilder;
        //   115: dup            
        //   116: invokespecial   java/lang/StringBuilder.<init>:()V
        //   119: ldc_w           "Supertype not a class: "
        //   122: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   125: aload           supertype
        //   127: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   130: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   133: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   136: checkcast       Ljava/lang/Throwable;
        //   139: athrow         
        //   140: astore          11
        //   142: aload           10
        //   144: aload           11
        //   146: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   151: pop            
        //   152: goto            48
        //   155: aload           destination$iv$iv
        //   157: checkcast       Ljava/util/List;
        //   160: checkcast       Ljava/util/Collection;
        //   163: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KClass<*>;>;
        //    StackMapTable: 00 05 FF 00 30 00 07 00 00 00 00 07 01 08 00 07 00 91 00 00 FF 00 30 00 0B 00 00 00 00 07 01 08 00 07 00 91 00 07 00 ED 00 07 01 08 00 01 07 01 64 FF 00 09 00 09 00 00 00 00 00 00 00 00 07 00 ED 00 01 07 00 BE FF 00 20 00 0B 00 00 00 00 07 01 08 00 07 00 91 00 00 00 07 01 08 00 01 07 00 BE FF 00 0E 00 05 00 00 00 00 07 01 08 00 00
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
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSubclassOf(@NotNull final KClass<?> $this$isSubclassOf, @NotNull final KClass<?> base) {
        Intrinsics.checkParameterIsNotNull($this$isSubclassOf, "$this$isSubclassOf");
        Intrinsics.checkParameterIsNotNull(base, "base");
        if (!Intrinsics.areEqual($this$isSubclassOf, base)) {
            final Collection nodes = CollectionsKt__CollectionsJVMKt.listOf($this$isSubclassOf);
            final Function1 function1 = KClasses$isSubclassOf$1.INSTANCE;
            DFS.Neighbors<Object> neighbors;
            if ((neighbors = (DFS.Neighbors<Object>)function1) != null) {
                neighbors = (DFS.Neighbors<Object>)new KClasses$sam$org_jetbrains_kotlin_utils_DFS_Neighbors$0(function1);
            }
            final Boolean ifAny = DFS.ifAny(nodes, neighbors, (Function1<Object, Boolean>)new KClasses$isSubclassOf.KClasses$isSubclassOf$2((KClass)base));
            Intrinsics.checkExpressionValueIsNotNull(ifAny, "DFS.ifAny(listOf(this), \u2026erclasses) { it == base }");
            if (!ifAny) {
                return false;
            }
        }
        return true;
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSuperclassOf(@NotNull final KClass<?> $this$isSuperclassOf, @NotNull final KClass<?> derived) {
        Intrinsics.checkParameterIsNotNull($this$isSuperclassOf, "$this$isSuperclassOf");
        Intrinsics.checkParameterIsNotNull(derived, "derived");
        return isSubclassOf(derived, $this$isSuperclassOf);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <T> T cast(@NotNull final KClass<T> $this$cast, @Nullable final Object value) {
        Intrinsics.checkParameterIsNotNull($this$cast, "$this$cast");
        if (!$this$cast.isInstance(value)) {
            throw new TypeCastException("Value cannot be cast to " + $this$cast.getQualifiedName());
        }
        if (value == null) {
            throw new TypeCastException("null cannot be cast to non-null type T");
        }
        return (T)value;
    }
    
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final <T> T safeCast(@NotNull final KClass<T> $this$safeCast, @Nullable final Object value) {
        Intrinsics.checkParameterIsNotNull($this$safeCast, "$this$safeCast");
        Object o;
        if ($this$safeCast.isInstance(value)) {
            if ((o = value) == null) {
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
        }
        else {
            o = null;
        }
        return (T)o;
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <T> T createInstance(@NotNull final KClass<T> $this$createInstance) {
        Intrinsics.checkParameterIsNotNull($this$createInstance, "$this$createInstance");
        final Iterable $this$singleOrNull$iv = $this$createInstance.getConstructors();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        while (true) {
            for (final Object element$iv : $this$singleOrNull$iv) {
                final KFunction it = (KFunction)element$iv;
                final int n = 0;
                final Iterable $this$all$iv = it.getParameters();
                final int $i$f$all = 0;
                boolean b = false;
                Label_0155: {
                    if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                        b = true;
                    }
                    else {
                        for (final Object receiver : $this$all$iv) {
                            final Object element$iv2 = receiver;
                            final int n2 = 0;
                            if (!((KParameter)receiver).isOptional()) {
                                b = false;
                                break Label_0155;
                            }
                        }
                        b = true;
                    }
                }
                if (b) {
                    if (found$iv) {
                        final Object o = null;
                        final KFunction kFunction = (KFunction)o;
                        if (kFunction != null) {
                            final KFunction noArgsConstructor = kFunction;
                            return (T)noArgsConstructor.callBy(MapsKt__MapsKt.emptyMap());
                        }
                        throw new IllegalArgumentException("Class should have a single no-arg constructor: " + $this$createInstance);
                    }
                    else {
                        single$iv = element$iv;
                        found$iv = true;
                    }
                }
            }
            final Object o = found$iv ? single$iv : null;
            continue;
        }
    }
}
