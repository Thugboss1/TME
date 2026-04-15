// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm;

import java.util.Iterator;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.components.ReflectKotlinClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.KTypeImpl;
import java.lang.reflect.Type;
import kotlin.reflect.KType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KFunction;
import java.lang.reflect.Method;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010%\u001a\u0004\u0018\u00010&*\u00020'H\u0002\"/\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00038F¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\b\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"-\u0010\u001d\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0003\"\b\b\u0000\u0010\u0002*\u00020\u001e*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001b\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010!\"\u001b\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006(" }, d2 = { "javaConstructor", "Ljava/lang/reflect/Constructor;", "T", "Lkotlin/reflect/KFunction;", "javaConstructor$annotations", "(Lkotlin/reflect/KFunction;)V", "getJavaConstructor", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;", "javaField", "Ljava/lang/reflect/Field;", "Lkotlin/reflect/KProperty;", "getJavaField", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;", "javaGetter", "Ljava/lang/reflect/Method;", "getJavaGetter", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Method;", "javaMethod", "getJavaMethod", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;", "javaSetter", "Lkotlin/reflect/KMutableProperty;", "getJavaSetter", "(Lkotlin/reflect/KMutableProperty;)Ljava/lang/reflect/Method;", "javaType", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "kotlinFunction", "", "getKotlinFunction", "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "kotlinProperty", "getKotlinProperty", "(Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty;", "getKPackage", "Lkotlin/reflect/KDeclarationContainer;", "Ljava/lang/reflect/Member;", "kotlin-reflection" })
@JvmName(name = "ReflectJvmMapping")
public final class ReflectJvmMapping
{
    @Nullable
    public static final Field getJavaField(@NotNull final KProperty<?> $this$javaField) {
        Intrinsics.checkParameterIsNotNull($this$javaField, "$this$javaField");
        final KPropertyImpl<?> kPropertyImpl = UtilKt.asKPropertyImpl($this$javaField);
        return (kPropertyImpl != null) ? kPropertyImpl.getJavaField() : null;
    }
    
    @Nullable
    public static final Method getJavaGetter(@NotNull final KProperty<?> $this$javaGetter) {
        Intrinsics.checkParameterIsNotNull($this$javaGetter, "$this$javaGetter");
        return getJavaMethod($this$javaGetter.getGetter());
    }
    
    @Nullable
    public static final Method getJavaSetter(@NotNull final KMutableProperty<?> $this$javaSetter) {
        Intrinsics.checkParameterIsNotNull($this$javaSetter, "$this$javaSetter");
        return getJavaMethod($this$javaSetter.getSetter());
    }
    
    @Nullable
    public static final Method getJavaMethod(@NotNull final KFunction<?> $this$javaMethod) {
        Intrinsics.checkParameterIsNotNull($this$javaMethod, "$this$javaMethod");
        final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$javaMethod);
        Member member2 = null;
        Member member = null;
        Label_0031: {
            if (kCallableImpl != null) {
                final Caller caller = kCallableImpl.getCaller();
                if (caller != null) {
                    member = (member2 = caller.getMember());
                    break Label_0031;
                }
            }
            member = (member2 = null);
        }
        if (!(member2 instanceof Method)) {
            member = null;
        }
        return (Method)member;
    }
    
    @Nullable
    public static final <T> Constructor<T> getJavaConstructor(@NotNull final KFunction<? extends T> $this$javaConstructor) {
        Intrinsics.checkParameterIsNotNull($this$javaConstructor, "$this$javaConstructor");
        final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$javaConstructor);
        Member member2 = null;
        Member member = null;
        Label_0031: {
            if (kCallableImpl != null) {
                final Caller caller = kCallableImpl.getCaller();
                if (caller != null) {
                    member = (member2 = caller.getMember());
                    break Label_0031;
                }
            }
            member = (member2 = null);
        }
        if (!(member2 instanceof Constructor)) {
            member = null;
        }
        return (Constructor<T>)member;
    }
    
    @NotNull
    public static final Type getJavaType(@NotNull final KType $this$javaType) {
        Intrinsics.checkParameterIsNotNull($this$javaType, "$this$javaType");
        return ((KTypeImpl)$this$javaType).getJavaType$kotlin_reflection();
    }
    
    @Nullable
    public static final KProperty<?> getKotlinProperty(@NotNull final Field $this$kotlinProperty) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$kotlinProperty"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$kotlinProperty */
        //     7: invokevirtual   java/lang/reflect/Field.isSynthetic:()Z
        //    10: ifeq            15
        //    13: aconst_null    
        //    14: areturn        
        //    15: aload_0         /* $this$kotlinProperty */
        //    16: checkcast       Ljava/lang/reflect/Member;
        //    19: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getKPackage:(Ljava/lang/reflect/Member;)Lkotlin/reflect/KDeclarationContainer;
        //    22: astore_1        /* kotlinPackage */
        //    23: aload_1         /* kotlinPackage */
        //    24: ifnull          176
        //    27: aload_1         /* kotlinPackage */
        //    28: invokeinterface kotlin/reflect/KDeclarationContainer.getMembers:()Ljava/util/Collection;
        //    33: checkcast       Ljava/lang/Iterable;
        //    36: astore_2        /* $this$filterIsInstance$iv */
        //    37: iconst_0       
        //    38: istore_3        /* $i$f$filterIsInstance */
        //    39: aload_2         /* $this$filterIsInstance$iv */
        //    40: astore          4
        //    42: new             Ljava/util/ArrayList;
        //    45: dup            
        //    46: invokespecial   java/util/ArrayList.<init>:()V
        //    49: checkcast       Ljava/util/Collection;
        //    52: astore          destination$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$filterIsInstanceTo
        //    57: aload           $this$filterIsInstanceTo$iv$iv
        //    59: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    64: astore          7
        //    66: aload           7
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            106
        //    76: aload           7
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          element$iv$iv
        //    85: aload           element$iv$iv
        //    87: instanceof      Lkotlin/reflect/KProperty;
        //    90: ifeq            66
        //    93: aload           destination$iv$iv
        //    95: aload           element$iv$iv
        //    97: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   102: pop            
        //   103: goto            66
        //   106: aload           destination$iv$iv
        //   108: checkcast       Ljava/util/List;
        //   111: checkcast       Ljava/lang/Iterable;
        //   114: astore_2        /* $this$firstOrNull$iv */
        //   115: iconst_0       
        //   116: istore_3        /* $i$f$firstOrNull */
        //   117: aload_2         /* $this$firstOrNull$iv */
        //   118: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   123: astore          4
        //   125: aload           4
        //   127: invokeinterface java/util/Iterator.hasNext:()Z
        //   132: ifeq            171
        //   135: aload           4
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: astore          element$iv
        //   144: aload           element$iv
        //   146: checkcast       Lkotlin/reflect/KProperty;
        //   149: astore          it
        //   151: iconst_0       
        //   152: istore          $i$a$-firstOrNull-ReflectJvmMapping$kotlinProperty$1
        //   154: aload           it
        //   156: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaField:(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;
        //   159: aload_0         /* $this$kotlinProperty */
        //   160: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   163: ifeq            125
        //   166: aload           element$iv
        //   168: goto            172
        //   171: aconst_null    
        //   172: checkcast       Lkotlin/reflect/KProperty;
        //   175: areturn        
        //   176: aload_0         /* $this$kotlinProperty */
        //   177: invokevirtual   java/lang/reflect/Field.getDeclaringClass:()Ljava/lang/Class;
        //   180: dup            
        //   181: ldc             "declaringClass"
        //   183: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   186: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   189: invokestatic    kotlin/reflect/full/KClasses.getMemberProperties:(Lkotlin/reflect/KClass;)Ljava/util/Collection;
        //   192: checkcast       Ljava/lang/Iterable;
        //   195: astore_2        /* $this$firstOrNull$iv */
        //   196: iconst_0       
        //   197: istore_3        /* $i$f$firstOrNull */
        //   198: aload_2         /* $this$firstOrNull$iv */
        //   199: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   204: astore          4
        //   206: aload           4
        //   208: invokeinterface java/util/Iterator.hasNext:()Z
        //   213: ifeq            255
        //   216: aload           4
        //   218: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   223: astore          element$iv
        //   225: aload           element$iv
        //   227: checkcast       Lkotlin/reflect/KProperty1;
        //   230: astore          it
        //   232: iconst_0       
        //   233: istore          $i$a$-firstOrNull-ReflectJvmMapping$kotlinProperty$2
        //   235: aload           it
        //   237: checkcast       Lkotlin/reflect/KProperty;
        //   240: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaField:(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;
        //   243: aload_0         /* $this$kotlinProperty */
        //   244: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   247: ifeq            206
        //   250: aload           element$iv
        //   252: goto            256
        //   255: aconst_null    
        //   256: checkcast       Lkotlin/reflect/KProperty;
        //   259: areturn        
        //    Signature:
        //  (Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty<*>;
        //    StackMapTable: 00 0A 0F FF 00 32 00 08 07 00 54 00 00 00 00 07 00 A3 00 07 00 A9 00 00 F9 00 27 FF 00 12 00 05 07 00 54 00 00 00 07 00 A9 00 00 FF 00 2D 00 00 00 00 40 07 00 04 FC 00 03 07 00 54 FF 00 1D 00 05 07 00 54 00 00 00 07 00 A9 00 00 FF 00 30 00 00 00 00 40 07 00 04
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
    
    private static final KDeclarationContainer getKPackage(@NotNull final Member $this$getKPackage) {
        final ReflectKotlinClass.Factory factory = ReflectKotlinClass.Factory;
        final Class<?> declaringClass = $this$getKPackage.getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "declaringClass");
        final ReflectKotlinClass create = factory.create(declaringClass);
        KotlinClassHeader.Kind kind2 = null;
        KotlinClassHeader.Kind kind = null;
        Label_0037: {
            if (create != null) {
                final KotlinClassHeader classHeader = create.getClassHeader();
                if (classHeader != null) {
                    kind = (kind2 = classHeader.getKind());
                    break Label_0037;
                }
            }
            kind = (kind2 = null);
        }
        if (kind2 != null) {
            switch (ReflectJvmMapping$WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                case 2:
                case 3: {
                    final Class<?> declaringClass2 = $this$getKPackage.getDeclaringClass();
                    Intrinsics.checkExpressionValueIsNotNull(declaringClass2, "declaringClass");
                    return new KPackageImpl(declaringClass2, null, 2, null);
                }
            }
        }
        return null;
    }
    
    @Nullable
    public static final KFunction<?> getKotlinFunction(@NotNull final Method $this$kotlinFunction) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$kotlinFunction"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$kotlinFunction */
        //     8: invokevirtual   java/lang/reflect/Method.getModifiers:()I
        //    11: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //    14: ifeq            368
        //    17: aload_0         /* $this$kotlinFunction */
        //    18: checkcast       Ljava/lang/reflect/Member;
        //    21: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getKPackage:(Ljava/lang/reflect/Member;)Lkotlin/reflect/KDeclarationContainer;
        //    24: astore_1        /* kotlinPackage */
        //    25: aload_1         /* kotlinPackage */
        //    26: ifnull          178
        //    29: aload_1         /* kotlinPackage */
        //    30: invokeinterface kotlin/reflect/KDeclarationContainer.getMembers:()Ljava/util/Collection;
        //    35: checkcast       Ljava/lang/Iterable;
        //    38: astore_2        /* $this$filterIsInstance$iv */
        //    39: iconst_0       
        //    40: istore_3        /* $i$f$filterIsInstance */
        //    41: aload_2         /* $this$filterIsInstance$iv */
        //    42: astore          4
        //    44: new             Ljava/util/ArrayList;
        //    47: dup            
        //    48: invokespecial   java/util/ArrayList.<init>:()V
        //    51: checkcast       Ljava/util/Collection;
        //    54: astore          destination$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$filterIsInstanceTo
        //    59: aload           $this$filterIsInstanceTo$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          7
        //    68: aload           7
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            108
        //    78: aload           7
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv
        //    87: aload           element$iv$iv
        //    89: instanceof      Lkotlin/reflect/KFunction;
        //    92: ifeq            68
        //    95: aload           destination$iv$iv
        //    97: aload           element$iv$iv
        //    99: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   104: pop            
        //   105: goto            68
        //   108: aload           destination$iv$iv
        //   110: checkcast       Ljava/util/List;
        //   113: checkcast       Ljava/lang/Iterable;
        //   116: astore_2        /* $this$firstOrNull$iv */
        //   117: iconst_0       
        //   118: istore_3        /* $i$f$firstOrNull */
        //   119: aload_2         /* $this$firstOrNull$iv */
        //   120: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   125: astore          4
        //   127: aload           4
        //   129: invokeinterface java/util/Iterator.hasNext:()Z
        //   134: ifeq            173
        //   137: aload           4
        //   139: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   144: astore          element$iv
        //   146: aload           element$iv
        //   148: checkcast       Lkotlin/reflect/KFunction;
        //   151: astore          it
        //   153: iconst_0       
        //   154: istore          $i$a$-firstOrNull-ReflectJvmMapping$kotlinFunction$1
        //   156: aload           it
        //   158: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaMethod:(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;
        //   161: aload_0         /* $this$kotlinFunction */
        //   162: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   165: ifeq            127
        //   168: aload           element$iv
        //   170: goto            174
        //   173: aconst_null    
        //   174: checkcast       Lkotlin/reflect/KFunction;
        //   177: areturn        
        //   178: aload_0         /* $this$kotlinFunction */
        //   179: invokevirtual   java/lang/reflect/Method.getDeclaringClass:()Ljava/lang/Class;
        //   182: dup            
        //   183: ldc             "declaringClass"
        //   185: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   188: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   191: invokestatic    kotlin/reflect/full/KClasses.getCompanionObject:(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;
        //   194: astore_2        /* companion */
        //   195: aload_2         /* companion */
        //   196: ifnull          368
        //   199: aload_2         /* companion */
        //   200: invokestatic    kotlin/reflect/full/KClasses.getFunctions:(Lkotlin/reflect/KClass;)Ljava/util/Collection;
        //   203: checkcast       Ljava/lang/Iterable;
        //   206: astore_3        /* $this$firstOrNull$iv */
        //   207: iconst_0       
        //   208: istore          $i$f$firstOrNull
        //   210: aload_3         /* $this$firstOrNull$iv */
        //   211: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   216: astore          5
        //   218: aload           5
        //   220: invokeinterface java/util/Iterator.hasNext:()Z
        //   225: ifeq            343
        //   228: aload           5
        //   230: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   235: astore          element$iv
        //   237: aload           element$iv
        //   239: checkcast       Lkotlin/reflect/KFunction;
        //   242: astore          it
        //   244: iconst_0       
        //   245: istore          $i$a$-firstOrNull-ReflectJvmMapping$kotlinFunction$2
        //   247: aload           it
        //   249: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaMethod:(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;
        //   252: astore          m
        //   254: aload           m
        //   256: ifnull          333
        //   259: aload           m
        //   261: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   264: aload_0         /* $this$kotlinFunction */
        //   265: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   268: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   271: ifeq            333
        //   274: aload           m
        //   276: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   279: dup            
        //   280: ifnonnull       286
        //   283: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   286: astore          10
        //   288: aload_0         /* $this$kotlinFunction */
        //   289: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   292: dup            
        //   293: ldc_w           "this.parameterTypes"
        //   296: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   299: astore          11
        //   301: iconst_0       
        //   302: istore          12
        //   304: aload           10
        //   306: aload           11
        //   308: invokestatic    java/util/Arrays.equals:([Ljava/lang/Object;[Ljava/lang/Object;)Z
        //   311: ifeq            333
        //   314: aload           m
        //   316: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   319: aload_0         /* $this$kotlinFunction */
        //   320: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   323: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   326: ifeq            333
        //   329: iconst_1       
        //   330: goto            334
        //   333: iconst_0       
        //   334: nop            
        //   335: ifeq            218
        //   338: aload           element$iv
        //   340: goto            344
        //   343: aconst_null    
        //   344: checkcast       Lkotlin/reflect/KFunction;
        //   347: dup            
        //   348: ifnull          367
        //   351: astore_3       
        //   352: iconst_0       
        //   353: istore          4
        //   355: iconst_0       
        //   356: istore          5
        //   358: aload_3        
        //   359: astore          it
        //   361: iconst_0       
        //   362: istore          $i$a$-let-ReflectJvmMapping$kotlinFunction$3
        //   364: aload           it
        //   366: areturn        
        //   367: pop            
        //   368: aload_0         /* $this$kotlinFunction */
        //   369: invokevirtual   java/lang/reflect/Method.getDeclaringClass:()Ljava/lang/Class;
        //   372: dup            
        //   373: ldc             "declaringClass"
        //   375: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   378: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   381: invokestatic    kotlin/reflect/full/KClasses.getFunctions:(Lkotlin/reflect/KClass;)Ljava/util/Collection;
        //   384: checkcast       Ljava/lang/Iterable;
        //   387: astore_1        /* $this$firstOrNull$iv */
        //   388: iconst_0       
        //   389: istore_2        /* $i$f$firstOrNull */
        //   390: aload_1         /* $this$firstOrNull$iv */
        //   391: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   396: astore_3       
        //   397: aload_3        
        //   398: invokeinterface java/util/Iterator.hasNext:()Z
        //   403: ifeq            441
        //   406: aload_3        
        //   407: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   412: astore          element$iv
        //   414: aload           element$iv
        //   416: checkcast       Lkotlin/reflect/KFunction;
        //   419: astore          it
        //   421: iconst_0       
        //   422: istore          $i$a$-firstOrNull-ReflectJvmMapping$kotlinFunction$4
        //   424: aload           it
        //   426: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaMethod:(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;
        //   429: aload_0         /* $this$kotlinFunction */
        //   430: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   433: ifeq            397
        //   436: aload           element$iv
        //   438: goto            442
        //   441: aconst_null    
        //   442: checkcast       Lkotlin/reflect/KFunction;
        //   445: areturn        
        //    Signature:
        //  (Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction<*>;
        //    StackMapTable: 00 11 FF 00 44 00 08 07 00 7E 00 00 00 00 07 00 A3 00 07 00 A9 00 00 F9 00 27 FF 00 12 00 05 07 00 7E 00 00 00 07 00 A9 00 00 FF 00 2D 00 00 00 00 40 07 00 04 FC 00 03 07 00 7E FF 00 27 00 06 07 00 7E 00 00 00 00 07 00 A9 00 00 FF 00 43 00 0A 07 00 7E 00 00 00 00 07 00 A9 07 00 04 00 00 07 00 7E 00 01 07 01 2E F8 00 2E 40 01 FF 00 08 00 01 07 00 7E 00 00 40 07 00 04 56 07 00 5E 00 FE 00 1C 00 00 07 00 A9 FF 00 2B 00 00 00 00 40 07 00 04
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
    
    @Nullable
    public static final <T> KFunction<T> getKotlinFunction(@NotNull final Constructor<T> $this$kotlinFunction) {
        Intrinsics.checkParameterIsNotNull($this$kotlinFunction, "$this$kotlinFunction");
        final Class<T> declaringClass = $this$kotlinFunction.getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "declaringClass");
        final Iterable $this$firstOrNull$iv = JvmClassMappingKt.getKotlinClass(declaringClass).getConstructors();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final KFunction it = (KFunction)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(getJavaConstructor((KFunction<?>)it), $this$kotlinFunction)) {
                final Object o = element$iv;
                return (KFunction<T>)o;
            }
        }
        final Object o = null;
        return (KFunction<T>)o;
    }
}
