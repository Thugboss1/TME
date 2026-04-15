// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import java.util.List;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Member;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0010" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader;", "", "()V", "cache", "Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;", "getCache", "()Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;", "setCache", "(Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;)V", "buildCache", "member", "Ljava/lang/reflect/Member;", "loadParameterNames", "", "", "Cache", "descriptors.runtime" })
final class Java8ParameterNamesLoader
{
    @Nullable
    private static Cache cache;
    public static final Java8ParameterNamesLoader INSTANCE;
    
    @NotNull
    public final Cache buildCache(@NotNull final Member member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        final Class methodOrConstructorClass = member.getClass();
        Method method;
        try {
            method = methodOrConstructorClass.getMethod("getParameters", (Class[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            return new Cache(null, null);
        }
        final Method getParameters = method;
        final Class parameterClass = ReflectClassUtilKt.getSafeClassLoader(methodOrConstructorClass).loadClass("java.lang.reflect.Parameter");
        return new Cache(getParameters, parameterClass.getMethod("getName", (Class[])new Class[0]));
    }
    
    @Nullable
    public final List<String> loadParameterNames(@NotNull final Member member) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "member"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: getstatic       kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader.cache:Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;
        //     9: astore_2        /* cache */
        //    10: aload_2         /* cache */
        //    11: ifnonnull       24
        //    14: aload_0         /* this */
        //    15: aload_1         /* member */
        //    16: invokevirtual   kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader.buildCache:(Ljava/lang/reflect/Member;)Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;
        //    19: astore_2        /* cache */
        //    20: aload_2         /* cache */
        //    21: putstatic       kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader.cache:Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;
        //    24: aload_2         /* cache */
        //    25: invokevirtual   kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache.getGetParameters:()Ljava/lang/reflect/Method;
        //    28: dup            
        //    29: ifnull          35
        //    32: goto            38
        //    35: pop            
        //    36: aconst_null    
        //    37: areturn        
        //    38: astore_3        /* getParameters */
        //    39: aload_2         /* cache */
        //    40: invokevirtual   kotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache.getGetName:()Ljava/lang/reflect/Method;
        //    43: dup            
        //    44: ifnull          50
        //    47: goto            53
        //    50: pop            
        //    51: aconst_null    
        //    52: areturn        
        //    53: astore          getName
        //    55: aload_3         /* getParameters */
        //    56: aload_1         /* member */
        //    57: iconst_0       
        //    58: anewarray       Ljava/lang/Object;
        //    61: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //    64: dup            
        //    65: ifnonnull       78
        //    68: new             Lkotlin/TypeCastException;
        //    71: dup            
        //    72: ldc             "null cannot be cast to non-null type kotlin.Array<*>"
        //    74: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    77: athrow         
        //    78: checkcast       [Ljava/lang/Object;
        //    81: astore          $this$map$iv
        //    83: iconst_0       
        //    84: istore          $i$f$map
        //    86: aload           $this$map$iv
        //    88: astore          7
        //    90: new             Ljava/util/ArrayList;
        //    93: dup            
        //    94: aload           $this$map$iv
        //    96: arraylength    
        //    97: invokespecial   java/util/ArrayList.<init>:(I)V
        //   100: checkcast       Ljava/util/Collection;
        //   103: astore          destination$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$f$mapTo
        //   108: aload           $this$mapTo$iv$iv
        //   110: astore          10
        //   112: aload           10
        //   114: arraylength    
        //   115: istore          11
        //   117: iconst_0       
        //   118: istore          12
        //   120: iload           12
        //   122: iload           11
        //   124: if_icmpge       191
        //   127: aload           10
        //   129: iload           12
        //   131: aaload         
        //   132: astore          item$iv$iv
        //   134: aload           destination$iv$iv
        //   136: aload           item$iv$iv
        //   138: astore          14
        //   140: astore          16
        //   142: iconst_0       
        //   143: istore          $i$a$-map-Java8ParameterNamesLoader$loadParameterNames$1
        //   145: aload           getName
        //   147: aload           param
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   156: dup            
        //   157: ifnonnull       170
        //   160: new             Lkotlin/TypeCastException;
        //   163: dup            
        //   164: ldc             "null cannot be cast to non-null type kotlin.String"
        //   166: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   169: athrow         
        //   170: checkcast       Ljava/lang/String;
        //   173: astore          17
        //   175: aload           16
        //   177: aload           17
        //   179: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   184: pop            
        //   185: iinc            12, 1
        //   188: goto            120
        //   191: aload           destination$iv$iv
        //   193: checkcast       Ljava/util/List;
        //   196: areturn        
        //    Signature:
        //  (Ljava/lang/reflect/Member;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 09 FF 00 18 00 03 00 07 00 5E 07 00 21 00 00 FF 00 0A 00 00 00 01 07 00 40 FF 00 02 00 03 00 07 00 5E 07 00 21 00 01 07 00 40 FF 00 0B 00 00 00 01 07 00 40 FF 00 02 00 04 00 07 00 5E 00 07 00 40 00 01 07 00 40 FF 00 18 00 05 00 00 00 00 07 00 40 00 01 07 00 04 FF 00 29 00 0D 00 00 00 00 07 00 40 00 00 00 07 00 79 00 07 00 72 01 01 00 00 FF 00 31 00 11 00 00 00 00 07 00 40 00 00 00 07 00 79 00 07 00 72 01 01 00 00 00 07 00 79 00 01 07 00 04 FF 00 14 00 09 00 00 00 00 00 00 00 00 07 00 79 00 00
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
    
    private Java8ParameterNamesLoader() {
    }
    
    static {
        INSTANCE = new Java8ParameterNamesLoader();
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/Java8ParameterNamesLoader$Cache;", "", "getParameters", "Ljava/lang/reflect/Method;", "getName", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "getGetName", "()Ljava/lang/reflect/Method;", "getGetParameters", "descriptors.runtime" })
    public static final class Cache
    {
        @Nullable
        private final Method getParameters;
        @Nullable
        private final Method getName;
        
        @Nullable
        public final Method getGetParameters() {
            return this.getParameters;
        }
        
        @Nullable
        public final Method getGetName() {
            return this.getName;
        }
        
        public Cache(@Nullable final Method getParameters, @Nullable final Method getName) {
            this.getParameters = getParameters;
            this.getName = getName;
        }
    }
}
