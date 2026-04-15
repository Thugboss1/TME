// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import kotlin.Lazy;
import kotlin.TypeCastException;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationHandler;
import kotlin.jvm.functions.Function0;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00004\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aI\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\u0010\u000b\u001a$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002\u001a\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¨\u0006\u0014²\u0006\u0014\u0010\u0015\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0002X\u008a\u0084\u0002²\u0006\u0014\u0010\u0016\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0002X\u008a\u0084\u0002" }, d2 = { "createAnnotationInstance", "T", "", "annotationClass", "Ljava/lang/Class;", "values", "", "", "methods", "", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "throwIllegalArgumentType", "", "index", "", "name", "expectedJvmType", "transformKotlinToJvm", "expectedType", "kotlin-reflection", "hashCode", "toString" })
public final class AnnotationConstructorCallerKt
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(AnnotationConstructorCallerKt.class, "kotlin-reflection"), "hashCode", "<v#0>")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(AnnotationConstructorCallerKt.class, "kotlin-reflection"), "toString", "<v#1>")) };
    }
    
    private static final Object transformKotlinToJvm(@Nullable final Object $this$transformKotlinToJvm, final Class<?> expectedType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: aload_3        
        //     3: instanceof      Ljava/lang/Class;
        //     6: ifeq            11
        //     9: aconst_null    
        //    10: areturn        
        //    11: aload_3        
        //    12: instanceof      Lkotlin/reflect/KClass;
        //    15: ifeq            28
        //    18: aload_0         /* $this$transformKotlinToJvm */
        //    19: checkcast       Lkotlin/reflect/KClass;
        //    22: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    25: goto            215
        //    28: aload_3        
        //    29: instanceof      [Ljava/lang/Object;
        //    32: ifeq            214
        //    35: aload_0         /* $this$transformKotlinToJvm */
        //    36: checkcast       [Ljava/lang/Object;
        //    39: instanceof      [Ljava/lang/Class;
        //    42: ifeq            47
        //    45: aconst_null    
        //    46: areturn        
        //    47: aload_0         /* $this$transformKotlinToJvm */
        //    48: checkcast       [Ljava/lang/Object;
        //    51: instanceof      [Lkotlin/reflect/KClass;
        //    54: ifeq            207
        //    57: aload_0         /* $this$transformKotlinToJvm */
        //    58: dup            
        //    59: ifnonnull       72
        //    62: new             Lkotlin/TypeCastException;
        //    65: dup            
        //    66: ldc             "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>"
        //    68: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    71: athrow         
        //    72: checkcast       [Lkotlin/reflect/KClass;
        //    75: astore          $this$map$iv
        //    77: iconst_0       
        //    78: istore          $i$f$map
        //    80: aload           $this$map$iv
        //    82: astore          6
        //    84: new             Ljava/util/ArrayList;
        //    87: dup            
        //    88: aload           $this$map$iv
        //    90: arraylength    
        //    91: invokespecial   java/util/ArrayList.<init>:(I)V
        //    94: checkcast       Ljava/util/Collection;
        //    97: astore          destination$iv$iv
        //    99: iconst_0       
        //   100: istore          $i$f$mapTo
        //   102: aload           $this$mapTo$iv$iv
        //   104: astore          9
        //   106: aload           9
        //   108: arraylength    
        //   109: istore          10
        //   111: iconst_0       
        //   112: istore          11
        //   114: iload           11
        //   116: iload           10
        //   118: if_icmpge       162
        //   121: aload           9
        //   123: iload           11
        //   125: aaload         
        //   126: astore          item$iv$iv
        //   128: aload           destination$iv$iv
        //   130: aload           item$iv$iv
        //   132: astore          13
        //   134: astore          15
        //   136: iconst_0       
        //   137: istore          $i$a$-unknown-Object
        //   139: aload           receiver
        //   141: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   144: astore          16
        //   146: aload           15
        //   148: aload           16
        //   150: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   155: pop            
        //   156: iinc            11, 1
        //   159: goto            114
        //   162: aload           destination$iv$iv
        //   164: checkcast       Ljava/util/List;
        //   167: checkcast       Ljava/util/Collection;
        //   170: astore          $this$toTypedArray$iv
        //   172: iconst_0       
        //   173: istore          $i$f$toTypedArray
        //   175: aload           $this$toTypedArray$iv
        //   177: astore          thisCollection$iv
        //   179: aload           thisCollection$iv
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Class;
        //   185: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   190: dup            
        //   191: ifnonnull       204
        //   194: new             Lkotlin/TypeCastException;
        //   197: dup            
        //   198: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   200: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   203: athrow         
        //   204: goto            215
        //   207: aload_0         /* $this$transformKotlinToJvm */
        //   208: checkcast       [Ljava/lang/Object;
        //   211: goto            215
        //   214: aload_0         /* $this$transformKotlinToJvm */
        //   215: astore_2        /* result */
        //   216: aload_1         /* expectedType */
        //   217: aload_2         /* result */
        //   218: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   221: ifeq            228
        //   224: aload_2         /* result */
        //   225: goto            229
        //   228: aconst_null    
        //   229: areturn        
        //    Signature:
        //  (Ljava/lang/Object;Ljava/lang/Class<*>;)Ljava/lang/Object;
        //    StackMapTable: 00 0C FD 00 0B 00 07 00 04 10 F9 00 12 FF 00 18 00 02 00 07 00 4E 00 01 07 00 04 FF 00 29 00 0C 00 07 00 4E 00 00 00 00 00 07 00 6A 00 07 00 5C 01 01 00 00 FF 00 2F 00 08 00 07 00 4E 00 00 00 00 00 07 00 6A 00 00 FF 00 29 00 02 00 07 00 4E 00 01 07 00 58 FF 00 02 00 02 07 00 04 07 00 4E 00 00 06 FF 00 00 00 02 00 07 00 4E 00 01 07 00 04 F9 00 0C 40 07 00 04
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
    
    private static final Void throwIllegalArgumentType(final int index, final String name, final Class<?> expectedJvmType) {
        final KClass kotlinClass = Intrinsics.areEqual(expectedJvmType, Class.class) ? Reflection.getOrCreateKotlinClass(KClass.class) : ((expectedJvmType.isArray() && Intrinsics.areEqual(expectedJvmType.getComponentType(), Class.class)) ? Reflection.getOrCreateKotlinClass(KClass[].class) : JvmClassMappingKt.getKotlinClass(expectedJvmType));
        String s;
        if (Intrinsics.areEqual(kotlinClass.getQualifiedName(), Reflection.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
            final StringBuilder append = new StringBuilder().append(kotlinClass.getQualifiedName()).append('<');
            final Class<?> componentType = JvmClassMappingKt.getJavaClass((KClass<Object>)kotlinClass).getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(componentType, "kotlinClass.java.componentType");
            s = append.append(JvmClassMappingKt.getKotlinClass(componentType).getQualifiedName()).append('>').toString();
        }
        else {
            s = kotlinClass.getQualifiedName();
        }
        final String typeString = s;
        throw new IllegalArgumentException("Argument #" + index + ' ' + name + " is not of the required type " + typeString);
    }
    
    @NotNull
    public static final <T> T createAnnotationInstance(@NotNull final Class<T> annotationClass, @NotNull final Map<String, ?> values, @NotNull final List<Method> methods) {
        Intrinsics.checkParameterIsNotNull(annotationClass, "annotationClass");
        Intrinsics.checkParameterIsNotNull(values, "values");
        Intrinsics.checkParameterIsNotNull(methods, "methods");
        final AnnotationConstructorCallerKt$createAnnotationInstance.AnnotationConstructorCallerKt$createAnnotationInstance$2 $fun$equals$2 = new AnnotationConstructorCallerKt$createAnnotationInstance.AnnotationConstructorCallerKt$createAnnotationInstance$2((Class)annotationClass, (List)methods, (Map)values);
        final Lazy<Object> lazy = LazyKt__LazyJVMKt.lazy((Function0<?>)new AnnotationConstructorCallerKt$createAnnotationInstance$hashCode.AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2((Map)values));
        final KProperty kProperty = AnnotationConstructorCallerKt.$$delegatedProperties[0];
        final Lazy hashCode = lazy;
        final Lazy<Object> lazy2 = LazyKt__LazyJVMKt.lazy((Function0<?>)new AnnotationConstructorCallerKt$createAnnotationInstance$toString.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2((Class)annotationClass, (Map)values));
        final KProperty kProperty2 = AnnotationConstructorCallerKt.$$delegatedProperties[1];
        final Lazy toString = lazy2;
        final Object proxyInstance;
        final Object result = proxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[] { annotationClass }, (InvocationHandler)new AnnotationConstructorCallerKt$createAnnotationInstance$result.AnnotationConstructorCallerKt$createAnnotationInstance$result$1((Class)annotationClass, toString, kProperty2, hashCode, kProperty, $fun$equals$2, (Map)values));
        if (proxyInstance == null) {
            throw new TypeCastException("null cannot be cast to non-null type T");
        }
        return (T)proxyInstance;
    }
}
