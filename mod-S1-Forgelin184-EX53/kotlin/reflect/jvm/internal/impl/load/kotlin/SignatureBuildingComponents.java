// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function1;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class SignatureBuildingComponents
{
    public static final SignatureBuildingComponents INSTANCE;
    
    @NotNull
    public final String javaLang(@NotNull final String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return "java/lang/" + name;
    }
    
    @NotNull
    public final String javaUtil(@NotNull final String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return "java/util/" + name;
    }
    
    @NotNull
    public final String javaFunction(@NotNull final String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return "java/util/function/" + name;
    }
    
    @NotNull
    public final String[] constructors(@NotNull final String... signatures) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "signatures"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* signatures */
        //     7: astore_2        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$map */
        //    10: aload_2         /* $this$map$iv */
        //    11: astore          4
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload_2         /* $this$map$iv */
        //    18: arraylength    
        //    19: invokespecial   java/util/ArrayList.<init>:(I)V
        //    22: checkcast       Ljava/util/Collection;
        //    25: astore          destination$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$mapTo
        //    30: aload           $this$mapTo$iv$iv
        //    32: astore          7
        //    34: aload           7
        //    36: arraylength    
        //    37: istore          8
        //    39: iconst_0       
        //    40: istore          9
        //    42: iload           9
        //    44: iload           8
        //    46: if_icmpge       110
        //    49: aload           7
        //    51: iload           9
        //    53: aaload         
        //    54: astore          item$iv$iv
        //    56: aload           destination$iv$iv
        //    58: aload           item$iv$iv
        //    60: astore          11
        //    62: astore          13
        //    64: iconst_0       
        //    65: istore          $i$a$-map-SignatureBuildingComponents$constructors$1
        //    67: new             Ljava/lang/StringBuilder;
        //    70: dup            
        //    71: invokespecial   java/lang/StringBuilder.<init>:()V
        //    74: ldc             "<init>("
        //    76: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    79: aload           it
        //    81: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    84: ldc             ")V"
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    92: astore          14
        //    94: aload           13
        //    96: aload           14
        //    98: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   103: pop            
        //   104: iinc            9, 1
        //   107: goto            42
        //   110: aload           destination$iv$iv
        //   112: checkcast       Ljava/util/List;
        //   115: checkcast       Ljava/util/Collection;
        //   118: astore_2        /* $this$toTypedArray$iv */
        //   119: iconst_0       
        //   120: istore_3        /* $i$f$toTypedArray */
        //   121: aload_2         /* $this$toTypedArray$iv */
        //   122: astore          thisCollection$iv
        //   124: aload           thisCollection$iv
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/String;
        //   130: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   135: dup            
        //   136: ifnonnull       149
        //   139: new             Lkotlin/TypeCastException;
        //   142: dup            
        //   143: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   145: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   148: athrow         
        //   149: checkcast       [Ljava/lang/String;
        //   152: areturn        
        //    StackMapTable: 00 03 FF 00 2A 00 0A 00 00 00 00 00 07 00 37 00 07 00 39 01 01 00 00 FF 00 43 00 06 00 00 00 00 00 07 00 37 00 00 FF 00 26 00 00 00 01 07 00 52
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
    public final LinkedHashSet<String> inJavaLang(@NotNull final String name, @NotNull final String... signatures) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(signatures, "signatures");
        return this.inClass(this.javaLang(name), (String[])Arrays.copyOf(signatures, signatures.length));
    }
    
    @NotNull
    public final LinkedHashSet<String> inJavaUtil(@NotNull final String name, @NotNull final String... signatures) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(signatures, "signatures");
        return this.inClass(this.javaUtil(name), (String[])Arrays.copyOf(signatures, signatures.length));
    }
    
    @NotNull
    public final LinkedHashSet<String> inClass(@NotNull final String internalName, @NotNull final String... signatures) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "internalName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* signatures */
        //     7: ldc             "signatures"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* signatures */
        //    13: astore_3       
        //    14: new             Ljava/util/LinkedHashSet;
        //    17: dup            
        //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore          destination$iv
        //    26: iconst_0       
        //    27: istore          $i$f$mapTo
        //    29: aload_3         /* $this$mapTo$iv */
        //    30: astore          6
        //    32: aload           6
        //    34: arraylength    
        //    35: istore          7
        //    37: iconst_0       
        //    38: istore          8
        //    40: iload           8
        //    42: iload           7
        //    44: if_icmpge       107
        //    47: aload           6
        //    49: iload           8
        //    51: aaload         
        //    52: astore          item$iv
        //    54: aload           destination$iv
        //    56: aload           item$iv
        //    58: astore          10
        //    60: astore          12
        //    62: iconst_0       
        //    63: istore          $i$a$-mapTo-SignatureBuildingComponents$inClass$1
        //    65: new             Ljava/lang/StringBuilder;
        //    68: dup            
        //    69: invokespecial   java/lang/StringBuilder.<init>:()V
        //    72: aload_1         /* internalName */
        //    73: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    76: bipush          46
        //    78: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    81: aload           it
        //    83: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    86: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    89: astore          13
        //    91: aload           12
        //    93: aload           13
        //    95: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   100: pop            
        //   101: iinc            8, 1
        //   104: goto            40
        //   107: aload           destination$iv
        //   109: checkcast       Ljava/util/LinkedHashSet;
        //   112: areturn        
        //    Signature:
        //  (Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 28 00 09 00 07 00 45 00 00 07 00 37 00 07 00 39 01 01 00 00 FF 00 42 00 05 00 00 00 00 07 00 37 00 00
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
    public final String signature(@NotNull final ClassDescriptor classDescriptor, @NotNull final String jvmDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        Intrinsics.checkParameterIsNotNull(jvmDescriptor, "jvmDescriptor");
        return this.signature(MethodSignatureMappingKt.getInternalName(classDescriptor), jvmDescriptor);
    }
    
    @NotNull
    public final String signature(@NotNull final String internalName, @NotNull final String jvmDescriptor) {
        Intrinsics.checkParameterIsNotNull(internalName, "internalName");
        Intrinsics.checkParameterIsNotNull(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }
    
    @NotNull
    public final String jvmDescriptor(@NotNull final String name, @NotNull final List<String> parameters, @NotNull final String ret) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(parameters, "parameters");
        Intrinsics.checkParameterIsNotNull(ret, "ret");
        return name + '(' + CollectionsKt___CollectionsKt.joinToString$default(parameters, "", null, null, 0, null, (Function1)SignatureBuildingComponents$jvmDescriptor.SignatureBuildingComponents$jvmDescriptor$1.INSTANCE, 30, null) + ')' + this.escapeClassName(ret);
    }
    
    private final String escapeClassName(final String internalName) {
        return (internalName.length() > 1) ? ('L' + internalName + ';') : internalName;
    }
    
    private SignatureBuildingComponents() {
    }
    
    static {
        INSTANCE = new SignatureBuildingComponents();
    }
}
