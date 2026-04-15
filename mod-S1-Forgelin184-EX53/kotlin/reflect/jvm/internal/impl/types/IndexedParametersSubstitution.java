// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin._Assertions;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public final class IndexedParametersSubstitution extends TypeSubstitution
{
    @NotNull
    private final TypeParameterDescriptor[] parameters;
    @NotNull
    private final TypeProjection[] arguments;
    private final boolean approximateCapturedTypes;
    
    @Override
    public boolean isEmpty() {
        return this.arguments.length == 0;
    }
    
    @Override
    public boolean approximateContravariantCapturedTypes() {
        return this.approximateCapturedTypes;
    }
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        ClassifierDescriptor declarationDescriptor;
        if (!((declarationDescriptor = key.getConstructor().getDeclarationDescriptor()) instanceof TypeParameterDescriptor)) {
            declarationDescriptor = null;
        }
        final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)declarationDescriptor;
        if (typeParameterDescriptor == null) {
            return null;
        }
        final TypeParameterDescriptor parameter = typeParameterDescriptor;
        final int index = parameter.getIndex();
        if (index < this.parameters.length && Intrinsics.areEqual(this.parameters[index].getTypeConstructor(), parameter.getTypeConstructor())) {
            return this.arguments[index];
        }
        return null;
    }
    
    @NotNull
    public final TypeParameterDescriptor[] getParameters() {
        return this.parameters;
    }
    
    @NotNull
    public final TypeProjection[] getArguments() {
        return this.arguments;
    }
    
    public IndexedParametersSubstitution(@NotNull final TypeParameterDescriptor[] parameters, @NotNull final TypeProjection[] arguments, final boolean approximateCapturedTypes) {
        Intrinsics.checkParameterIsNotNull(parameters, "parameters");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        this.parameters = parameters;
        this.arguments = arguments;
        this.approximateCapturedTypes = approximateCapturedTypes;
        final boolean b = this.parameters.length <= this.arguments.length;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Number of arguments should not be less then number of parameters, but: parameters=" + this.parameters.length + ", args=" + this.arguments.length));
        }
    }
    
    public IndexedParametersSubstitution(@NotNull final List<? extends TypeParameterDescriptor> parameters, @NotNull final List<? extends TypeProjection> argumentsList) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "parameters"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* argumentsList */
        //     7: ldc             "argumentsList"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_1         /* parameters */
        //    14: checkcast       Ljava/util/Collection;
        //    17: astore_3       
        //    18: astore          6
        //    20: iconst_0       
        //    21: istore          $i$f$toTypedArray
        //    23: aload_3         /* $this$toTypedArray$iv */
        //    24: astore          thisCollection$iv
        //    26: aload           thisCollection$iv
        //    28: iconst_0       
        //    29: anewarray       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    32: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    37: dup            
        //    38: ifnonnull       51
        //    41: new             Lkotlin/TypeCastException;
        //    44: dup            
        //    45: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //    47: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    50: athrow         
        //    51: astore          7
        //    53: aload           6
        //    55: aload           7
        //    57: checkcast       [Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    60: aload_2         /* argumentsList */
        //    61: checkcast       Ljava/util/Collection;
        //    64: astore_3       
        //    65: astore          7
        //    67: astore          6
        //    69: iconst_0       
        //    70: istore          $i$f$toTypedArray
        //    72: aload_3         /* $this$toTypedArray$iv */
        //    73: astore          thisCollection$iv
        //    75: aload           thisCollection$iv
        //    77: iconst_0       
        //    78: anewarray       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    81: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    86: dup            
        //    87: ifnonnull       100
        //    90: new             Lkotlin/TypeCastException;
        //    93: dup            
        //    94: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //    96: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    99: athrow         
        //   100: astore          8
        //   102: aload           6
        //   104: aload           7
        //   106: aload           8
        //   108: checkcast       [Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   111: iconst_0       
        //   112: iconst_4       
        //   113: aconst_null    
        //   114: invokespecial   kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.<init>:([Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;[Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   117: return         
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;>;)V
        //    StackMapTable: 00 02 FF 00 33 00 07 06 00 07 00 81 00 00 00 06 00 01 07 00 83 FF 00 30 00 08 06 00 00 00 00 00 06 07 00 84 00 01 07 00 83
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
