// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;

public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl
{
    public static final Factory Factory;
    
    @Nullable
    @Override
    protected FunctionDescriptor doSubstitute(@NotNull final CopyConfiguration configuration) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "configuration"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* configuration */
        //     8: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl.doSubstitute:(Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    11: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;
        //    14: dup            
        //    15: ifnull          21
        //    18: goto            24
        //    21: pop            
        //    22: aconst_null    
        //    23: areturn        
        //    24: astore_2        /* substituted */
        //    25: aload_2         /* substituted */
        //    26: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //    29: dup            
        //    30: ldc             "substituted.valueParameters"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: checkcast       Ljava/lang/Iterable;
        //    38: astore_3        /* $this$none$iv */
        //    39: iconst_0       
        //    40: istore          $i$f$none
        //    42: aload_3         /* $this$none$iv */
        //    43: instanceof      Ljava/util/Collection;
        //    46: ifeq            65
        //    49: aload_3         /* $this$none$iv */
        //    50: checkcast       Ljava/util/Collection;
        //    53: invokeinterface java/util/Collection.isEmpty:()Z
        //    58: ifeq            65
        //    61: iconst_1       
        //    62: goto            140
        //    65: aload_3         /* $this$none$iv */
        //    66: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    71: astore          5
        //    73: aload           5
        //    75: invokeinterface java/util/Iterator.hasNext:()Z
        //    80: ifeq            139
        //    83: aload           5
        //    85: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    90: astore          element$iv
        //    92: aload           element$iv
        //    94: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    97: astore          it
        //    99: iconst_0       
        //   100: istore          $i$a$-none-FunctionInvokeDescriptor$doSubstitute$1
        //   102: aload           it
        //   104: dup            
        //   105: ldc             "it"
        //   107: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   115: dup            
        //   116: ldc             "it.type"
        //   118: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   121: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.extractParameterNameFromFunctionTypeArgument:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   124: ifnull          131
        //   127: iconst_1       
        //   128: goto            132
        //   131: iconst_0       
        //   132: ifeq            73
        //   135: iconst_0       
        //   136: goto            140
        //   139: iconst_1       
        //   140: ifeq            148
        //   143: aload_2         /* substituted */
        //   144: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   147: areturn        
        //   148: aload_2         /* substituted */
        //   149: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //   152: dup            
        //   153: ldc             "substituted.valueParameters"
        //   155: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   158: checkcast       Ljava/lang/Iterable;
        //   161: astore          $this$map$iv
        //   163: iconst_0       
        //   164: istore          $i$f$map
        //   166: aload           $this$map$iv
        //   168: astore          6
        //   170: new             Ljava/util/ArrayList;
        //   173: dup            
        //   174: aload           $this$map$iv
        //   176: bipush          10
        //   178: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   181: invokespecial   java/util/ArrayList.<init>:(I)V
        //   184: checkcast       Ljava/util/Collection;
        //   187: astore          destination$iv$iv
        //   189: iconst_0       
        //   190: istore          $i$f$mapTo
        //   192: aload           $this$mapTo$iv$iv
        //   194: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   199: astore          9
        //   201: aload           9
        //   203: invokeinterface java/util/Iterator.hasNext:()Z
        //   208: ifeq            271
        //   211: aload           9
        //   213: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   218: astore          item$iv$iv
        //   220: aload           destination$iv$iv
        //   222: aload           item$iv$iv
        //   224: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   227: astore          11
        //   229: astore          13
        //   231: iconst_0       
        //   232: istore          $i$a$-map-FunctionInvokeDescriptor$doSubstitute$parameterNames$1
        //   234: aload           it
        //   236: dup            
        //   237: ldc             "it"
        //   239: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   242: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   247: dup            
        //   248: ldc             "it.type"
        //   250: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   253: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.extractParameterNameFromFunctionTypeArgument:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   256: astore          14
        //   258: aload           13
        //   260: aload           14
        //   262: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   267: pop            
        //   268: goto            201
        //   271: aload           destination$iv$iv
        //   273: checkcast       Ljava/util/List;
        //   276: astore_3        /* parameterNames */
        //   277: aload_2         /* substituted */
        //   278: aload_3         /* parameterNames */
        //   279: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.replaceParameterNames:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   282: areturn        
        //    StackMapTable: 00 0B FF 00 15 00 00 00 01 07 00 02 42 07 00 02 FF 00 28 00 04 00 00 07 00 02 07 00 22 00 00 FF 00 07 00 06 00 00 07 00 02 00 00 07 00 2E 00 00 39 40 01 F8 00 06 40 01 07 FF 00 34 00 0A 00 00 07 00 02 00 00 00 00 07 00 24 00 07 00 2E 00 00 F9 00 45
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
    @Override
    protected FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(source, "source");
        return new FunctionInvokeDescriptor(newOwner, (FunctionInvokeDescriptor)original, kind, this.isSuspend());
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isTailrec() {
        return false;
    }
    
    private final FunctionDescriptor replaceParameterNames(final List<Name> parameterNames) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //     4: invokeinterface java/util/List.size:()I
        //     9: aload_1         /* parameterNames */
        //    10: invokeinterface java/util/List.size:()I
        //    15: isub           
        //    16: istore_2        /* indexShift */
        //    17: iload_2         /* indexShift */
        //    18: ifeq            26
        //    21: iload_2         /* indexShift */
        //    22: iconst_1       
        //    23: if_icmpne       30
        //    26: iconst_1       
        //    27: goto            31
        //    30: iconst_0       
        //    31: istore_3       
        //    32: iconst_0       
        //    33: istore          4
        //    35: iconst_0       
        //    36: istore          5
        //    38: getstatic       kotlin/_Assertions.ENABLED:Z
        //    41: ifeq            68
        //    44: iload_3        
        //    45: ifne            68
        //    48: iconst_0       
        //    49: istore          6
        //    51: ldc             "Assertion failed"
        //    53: astore          6
        //    55: new             Ljava/lang/AssertionError;
        //    58: dup            
        //    59: aload           6
        //    61: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    64: checkcast       Ljava/lang/Throwable;
        //    67: athrow         
        //    68: aload_0         /* this */
        //    69: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getValueParameters:()Ljava/util/List;
        //    72: dup            
        //    73: ldc             "valueParameters"
        //    75: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    78: checkcast       Ljava/lang/Iterable;
        //    81: astore          $this$map$iv
        //    83: iconst_0       
        //    84: istore          $i$f$map
        //    86: aload           $this$map$iv
        //    88: astore          6
        //    90: new             Ljava/util/ArrayList;
        //    93: dup            
        //    94: aload           $this$map$iv
        //    96: bipush          10
        //    98: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   101: invokespecial   java/util/ArrayList.<init>:(I)V
        //   104: checkcast       Ljava/util/Collection;
        //   107: astore          destination$iv$iv
        //   109: iconst_0       
        //   110: istore          $i$f$mapTo
        //   112: aload           $this$mapTo$iv$iv
        //   114: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   119: astore          9
        //   121: aload           9
        //   123: invokeinterface java/util/Iterator.hasNext:()Z
        //   128: ifeq            248
        //   131: aload           9
        //   133: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   138: astore          item$iv$iv
        //   140: aload           destination$iv$iv
        //   142: aload           item$iv$iv
        //   144: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   147: astore          11
        //   149: astore          17
        //   151: iconst_0       
        //   152: istore          $i$a$-map-FunctionInvokeDescriptor$replaceParameterNames$newValueParameters$1
        //   154: aload           it
        //   156: dup            
        //   157: ldc             "it"
        //   159: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   162: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   167: dup            
        //   168: ldc             "it.name"
        //   170: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   173: astore          newName
        //   175: aload           it
        //   177: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   182: istore          parameterIndex
        //   184: iload           parameterIndex
        //   186: iload_2         /* indexShift */
        //   187: isub           
        //   188: istore          nameIndex
        //   190: iload           nameIndex
        //   192: iflt            217
        //   195: aload_1         /* parameterNames */
        //   196: iload           nameIndex
        //   198: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   203: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   206: astore          parameterName
        //   208: aload           parameterName
        //   210: ifnull          217
        //   213: aload           parameterName
        //   215: astore          newName
        //   217: aload           it
        //   219: aload_0         /* this */
        //   220: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   223: aload           newName
        //   225: iload           parameterIndex
        //   227: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.copy:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/name/Name;I)Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   232: nop            
        //   233: astore          18
        //   235: aload           17
        //   237: aload           18
        //   239: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   244: pop            
        //   245: goto            121
        //   248: aload           destination$iv$iv
        //   250: checkcast       Ljava/util/List;
        //   253: astore_3        /* newValueParameters */
        //   254: aload_0         /* this */
        //   255: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.EMPTY:Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   258: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.newCopyBuilder:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   261: aload_1         /* parameterNames */
        //   262: checkcast       Ljava/lang/Iterable;
        //   265: astore          5
        //   267: astore          17
        //   269: iconst_0       
        //   270: istore          $i$f$any
        //   272: aload           $this$any$iv
        //   274: instanceof      Ljava/util/Collection;
        //   277: ifeq            297
        //   280: aload           $this$any$iv
        //   282: checkcast       Ljava/util/Collection;
        //   285: invokeinterface java/util/Collection.isEmpty:()Z
        //   290: ifeq            297
        //   293: iconst_0       
        //   294: goto            353
        //   297: aload           $this$any$iv
        //   299: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   304: astore          7
        //   306: aload           7
        //   308: invokeinterface java/util/Iterator.hasNext:()Z
        //   313: ifeq            352
        //   316: aload           7
        //   318: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   323: astore          element$iv
        //   325: aload           element$iv
        //   327: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   330: astore          it
        //   332: iconst_0       
        //   333: istore          $i$a$-any-FunctionInvokeDescriptor$replaceParameterNames$copyConfiguration$1
        //   335: aload           it
        //   337: ifnonnull       344
        //   340: iconst_1       
        //   341: goto            345
        //   344: iconst_0       
        //   345: ifeq            306
        //   348: iconst_1       
        //   349: goto            353
        //   352: iconst_0       
        //   353: istore          18
        //   355: aload           17
        //   357: iload           18
        //   359: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration.setHasSynthesizedParameterNames:(Z)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   362: aload_3         /* newValueParameters */
        //   363: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration.setValueParameters:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   366: aload_0         /* this */
        //   367: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.getOriginal:()Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   370: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   373: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration.setOriginal:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;
        //   376: dup            
        //   377: ldc             "newCopyBuilder(TypeSubst\u2026   .setOriginal(original)"
        //   379: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   382: astore          copyConfiguration
        //   384: aload_0         /* this */
        //   385: aload           copyConfiguration
        //   387: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl.doSubstitute:(Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   390: dup            
        //   391: ifnonnull       397
        //   394: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   397: areturn        
        //    Signature:
        //  (Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/name/Name;>;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    StackMapTable: 00 0E FC 00 1A 01 03 40 01 24 FF 00 34 00 0A 07 00 02 07 00 59 01 00 00 00 00 07 00 24 00 07 00 2E 00 00 FF 00 5F 00 12 07 00 02 07 00 59 01 00 00 00 00 07 00 24 00 07 00 2E 00 07 00 37 00 07 00 B4 01 00 00 07 00 24 00 00 FF 00 1E 00 08 07 00 02 07 00 59 00 00 00 00 00 07 00 24 00 00 FF 00 30 00 12 07 00 02 00 00 07 00 59 00 07 00 22 00 00 00 00 00 00 00 00 00 00 00 07 00 C6 00 00 FF 00 08 00 12 07 00 02 00 00 07 00 59 00 00 00 07 00 2E 00 00 00 00 00 00 00 00 00 07 00 C6 00 00 25 40 01 FF 00 06 00 12 07 00 02 00 00 07 00 59 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 C6 00 00 40 01 FF 00 2B 00 00 00 01 07 00 47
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
    
    private FunctionInvokeDescriptor(final DeclarationDescriptor container, final FunctionInvokeDescriptor original, final Kind callableKind, final boolean isSuspend) {
        super(container, original, Annotations.Companion.getEMPTY(), OperatorNameConventions.INVOKE, callableKind, SourceElement.NO_SOURCE);
        this.setOperator(true);
        this.setSuspend(isSuspend);
        this.setHasStableParameterNames(false);
    }
    
    static {
        Factory = new Factory(null);
    }
    
    public static final class Factory
    {
        @NotNull
        public final FunctionInvokeDescriptor create(@NotNull final FunctionClassDescriptor functionClass, final boolean isSuspend) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "functionClass"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_1         /* functionClass */
            //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
            //    10: astore_3        /* typeParameters */
            //    11: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;
            //    14: dup            
            //    15: aload_1         /* functionClass */
            //    16: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    19: aconst_null    
            //    20: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.DECLARATION:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
            //    23: iload_2         /* isSuspend */
            //    24: aconst_null    
            //    25: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
            //    28: astore          result
            //    30: aload           result
            //    32: aconst_null    
            //    33: aload_1         /* functionClass */
            //    34: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getThisAsReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //    37: astore          16
            //    39: astore          15
            //    41: astore          14
            //    43: iconst_0       
            //    44: istore          5
            //    46: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //    49: astore          17
            //    51: aload           14
            //    53: aload           15
            //    55: aload           16
            //    57: aload           17
            //    59: aload_3         /* typeParameters */
            //    60: checkcast       Ljava/lang/Iterable;
            //    63: astore          5
            //    65: astore          17
            //    67: astore          16
            //    69: astore          15
            //    71: astore          14
            //    73: iconst_0       
            //    74: istore          $i$f$takeWhile
            //    76: new             Ljava/util/ArrayList;
            //    79: dup            
            //    80: invokespecial   java/util/ArrayList.<init>:()V
            //    83: astore          list$iv
            //    85: aload           $this$takeWhile$iv
            //    87: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    92: astore          8
            //    94: aload           8
            //    96: invokeinterface java/util/Iterator.hasNext:()Z
            //   101: ifeq            158
            //   104: aload           8
            //   106: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   111: astore          item$iv
            //   113: aload           item$iv
            //   115: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   118: astore          it
            //   120: iconst_0       
            //   121: istore          $i$a$-takeWhile-FunctionInvokeDescriptor$Factory$create$1
            //   123: aload           it
            //   125: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getVariance:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   130: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   133: if_acmpne       140
            //   136: iconst_1       
            //   137: goto            141
            //   140: iconst_0       
            //   141: ifne            147
            //   144: goto            158
            //   147: aload           list$iv
            //   149: aload           item$iv
            //   151: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   154: pop            
            //   155: goto            94
            //   158: aload           list$iv
            //   160: checkcast       Ljava/util/List;
            //   163: astore          18
            //   165: aload           14
            //   167: aload           15
            //   169: aload           16
            //   171: aload           17
            //   173: aload           18
            //   175: checkcast       Ljava/lang/Iterable;
            //   178: invokestatic    kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
            //   181: astore          5
            //   183: astore          17
            //   185: astore          16
            //   187: astore          15
            //   189: astore          14
            //   191: iconst_0       
            //   192: istore          $i$f$map
            //   194: aload           $this$map$iv
            //   196: astore          7
            //   198: new             Ljava/util/ArrayList;
            //   201: dup            
            //   202: aload           $this$map$iv
            //   204: bipush          10
            //   206: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   209: invokespecial   java/util/ArrayList.<init>:(I)V
            //   212: checkcast       Ljava/util/Collection;
            //   215: astore          destination$iv$iv
            //   217: iconst_0       
            //   218: istore          $i$f$mapTo
            //   220: aload           $this$mapTo$iv$iv
            //   222: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   227: astore          10
            //   229: aload           10
            //   231: invokeinterface java/util/Iterator.hasNext:()Z
            //   236: ifeq            298
            //   239: aload           10
            //   241: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   246: astore          item$iv$iv
            //   248: aload           destination$iv$iv
            //   250: aload           item$iv$iv
            //   252: checkcast       Lkotlin/collections/IndexedValue;
            //   255: astore          12
            //   257: astore          18
            //   259: iconst_0       
            //   260: istore          $i$a$-map-FunctionInvokeDescriptor$Factory$create$2
            //   262: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.Factory:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor$Factory;
            //   265: aload           result
            //   267: aload           it
            //   269: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
            //   272: aload           it
            //   274: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
            //   277: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   280: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor$Factory.createValueParameter:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor;ILkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
            //   283: astore          19
            //   285: aload           18
            //   287: aload           19
            //   289: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   294: pop            
            //   295: goto            229
            //   298: aload           destination$iv$iv
            //   300: checkcast       Ljava/util/List;
            //   303: astore          18
            //   305: aload           14
            //   307: aload           15
            //   309: aload           16
            //   311: aload           17
            //   313: aload           18
            //   315: aload_3         /* typeParameters */
            //   316: invokestatic    kotlin/collections/CollectionsKt.last:(Ljava/util/List;)Ljava/lang/Object;
            //   319: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   322: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   327: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   330: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Modality.ABSTRACT:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
            //   333: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Visibilities.PUBLIC:Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
            //   336: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.initialize:(Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl;
            //   339: pop            
            //   340: aload           result
            //   342: iconst_1       
            //   343: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionInvokeDescriptor.setHasSynthesizedParameterNames:(Z)V
            //   346: aload           result
            //   348: areturn        
            //    StackMapTable: 00 07 FF 00 5E 00 12 00 00 00 07 00 3B 07 00 07 00 00 07 00 32 07 00 3D 00 00 00 00 00 07 00 07 05 07 00 3F 07 00 3B 00 00 FF 00 2D 00 12 00 00 00 07 00 3B 07 00 07 00 00 07 00 32 07 00 3D 07 00 04 00 00 00 00 07 00 07 05 07 00 3F 07 00 3B 00 00 40 01 05 FF 00 0A 00 12 00 00 00 07 00 3B 07 00 07 00 00 07 00 32 00 00 00 00 00 00 07 00 07 05 07 00 3F 07 00 3B 00 00 FF 00 46 00 12 00 00 00 07 00 3B 07 00 07 00 00 00 07 00 64 00 07 00 3D 00 00 00 07 00 07 05 07 00 3F 07 00 3B 00 00 FF 00 44 00 12 00 00 00 07 00 3B 07 00 07 00 00 00 07 00 64 00 00 00 00 00 07 00 07 05 07 00 3F 07 00 3B 00 00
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private final ValueParameterDescriptor createValueParameter(final FunctionInvokeDescriptor containingDeclaration, final int index, final TypeParameterDescriptor typeParameter) {
            final String string = typeParameter.getName().asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "typeParameter.name.asString()");
            final String s;
            final String typeParameterName = s = string;
            String lowerCase = null;
            Label_0120: {
                switch (s.hashCode()) {
                    case 84: {
                        if (s.equals("T")) {
                            lowerCase = "instance";
                            break Label_0120;
                        }
                        break;
                    }
                    case 69: {
                        if (s.equals("E")) {
                            lowerCase = "receiver";
                            break Label_0120;
                        }
                        break;
                    }
                }
                final String s2 = typeParameterName;
                if (s2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                Intrinsics.checkExpressionValueIsNotNull(lowerCase = s2.toLowerCase(), "(this as java.lang.String).toLowerCase()");
            }
            final String name = lowerCase;
            final CallableDescriptor containingDeclaration2 = containingDeclaration;
            final ValueParameterDescriptor original = null;
            final Annotations empty = Annotations.Companion.getEMPTY();
            final Name identifier = Name.identifier(name);
            Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(name)");
            final SimpleType defaultType = typeParameter.getDefaultType();
            Intrinsics.checkExpressionValueIsNotNull(defaultType, "typeParameter.defaultType");
            final KotlinType outType = defaultType;
            final boolean declaresDefaultValue = false;
            final boolean isCrossinline = false;
            final boolean isNoinline = false;
            final KotlinType varargElementType = null;
            final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
            Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
            return new ValueParameterDescriptorImpl(containingDeclaration2, original, index, empty, identifier, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, no_SOURCE);
        }
        
        private Factory() {
        }
    }
}
