// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public final class AbstractStrictEqualityTypeChecker
{
    public static final AbstractStrictEqualityTypeChecker INSTANCE;
    
    public final boolean strictEqualTypes(@NotNull final TypeSystemContext context, @NotNull final KotlinTypeMarker a, @NotNull final KotlinTypeMarker b) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return this.strictEqualTypesInternal(context, a, b);
    }
    
    private final boolean strictEqualTypesInternal(@NotNull final TypeSystemContext $this$strictEqualTypesInternal, final KotlinTypeMarker a, final KotlinTypeMarker b) {
        if (a == b) {
            return true;
        }
        final SimpleTypeMarker simpleA = $this$strictEqualTypesInternal.asSimpleType(a);
        final SimpleTypeMarker simpleB = $this$strictEqualTypesInternal.asSimpleType(b);
        if (simpleA != null && simpleB != null) {
            return this.strictEqualSimpleTypes($this$strictEqualTypesInternal, simpleA, simpleB);
        }
        final FlexibleTypeMarker flexibleA = $this$strictEqualTypesInternal.asFlexibleType(a);
        final FlexibleTypeMarker flexibleB = $this$strictEqualTypesInternal.asFlexibleType(b);
        return flexibleA != null && flexibleB != null && this.strictEqualSimpleTypes($this$strictEqualTypesInternal, $this$strictEqualTypesInternal.lowerBound(flexibleA), $this$strictEqualTypesInternal.lowerBound(flexibleB)) && this.strictEqualSimpleTypes($this$strictEqualTypesInternal, $this$strictEqualTypesInternal.upperBound(flexibleA), $this$strictEqualTypesInternal.upperBound(flexibleB));
    }
    
    private final boolean strictEqualSimpleTypes(@NotNull final TypeSystemContext $this$strictEqualSimpleTypes, final SimpleTypeMarker a, final SimpleTypeMarker b) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* a */
        //     2: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //     5: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.argumentsCount:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)I
        //    10: aload_1         /* $this$strictEqualSimpleTypes */
        //    11: aload_3         /* b */
        //    12: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    15: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.argumentsCount:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)I
        //    20: if_icmpne       96
        //    23: aload_1         /* $this$strictEqualSimpleTypes */
        //    24: aload_2         /* a */
        //    25: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isMarkedNullable:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //    30: aload_1         /* $this$strictEqualSimpleTypes */
        //    31: aload_3         /* b */
        //    32: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isMarkedNullable:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //    37: if_icmpne       96
        //    40: aload_1         /* $this$strictEqualSimpleTypes */
        //    41: aload_2         /* a */
        //    42: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asDefinitelyNotNullType:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/DefinitelyNotNullTypeMarker;
        //    47: ifnonnull       54
        //    50: iconst_1       
        //    51: goto            55
        //    54: iconst_0       
        //    55: aload_1         /* $this$strictEqualSimpleTypes */
        //    56: aload_3         /* b */
        //    57: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asDefinitelyNotNullType:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/DefinitelyNotNullTypeMarker;
        //    62: ifnonnull       69
        //    65: iconst_1       
        //    66: goto            70
        //    69: iconst_0       
        //    70: if_icmpne       96
        //    73: aload_1         /* $this$strictEqualSimpleTypes */
        //    74: aload_1         /* $this$strictEqualSimpleTypes */
        //    75: aload_2         /* a */
        //    76: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    81: aload_1         /* $this$strictEqualSimpleTypes */
        //    82: aload_3         /* b */
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    88: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isEqualTypeConstructors:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    93: ifne            98
        //    96: iconst_0       
        //    97: ireturn        
        //    98: aload_1         /* $this$strictEqualSimpleTypes */
        //    99: aload_2         /* a */
        //   100: aload_3         /* b */
        //   101: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.identicalArguments:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   106: ifeq            111
        //   109: iconst_1       
        //   110: ireturn        
        //   111: iconst_0       
        //   112: istore          4
        //   114: aload_1         /* $this$strictEqualSimpleTypes */
        //   115: aload_2         /* a */
        //   116: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   119: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.argumentsCount:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)I
        //   124: istore          5
        //   126: iload           4
        //   128: iload           5
        //   130: if_icmpge       246
        //   133: aload_1         /* $this$strictEqualSimpleTypes */
        //   134: aload_2         /* a */
        //   135: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   138: iload           i
        //   140: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getArgument:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   145: astore          aArg
        //   147: aload_1         /* $this$strictEqualSimpleTypes */
        //   148: aload_3         /* b */
        //   149: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   152: iload           i
        //   154: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getArgument:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   159: astore          bArg
        //   161: aload_1         /* $this$strictEqualSimpleTypes */
        //   162: aload           aArg
        //   164: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isStarProjection:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Z
        //   169: aload_1         /* $this$strictEqualSimpleTypes */
        //   170: aload           bArg
        //   172: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isStarProjection:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Z
        //   177: if_icmpeq       182
        //   180: iconst_0       
        //   181: ireturn        
        //   182: aload_1         /* $this$strictEqualSimpleTypes */
        //   183: aload           aArg
        //   185: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isStarProjection:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Z
        //   190: ifne            240
        //   193: aload_1         /* $this$strictEqualSimpleTypes */
        //   194: aload           aArg
        //   196: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   201: aload_1         /* $this$strictEqualSimpleTypes */
        //   202: aload           bArg
        //   204: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   209: if_acmpeq       214
        //   212: iconst_0       
        //   213: ireturn        
        //   214: aload_0         /* this */
        //   215: aload_1         /* $this$strictEqualSimpleTypes */
        //   216: aload_1         /* $this$strictEqualSimpleTypes */
        //   217: aload           aArg
        //   219: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   224: aload_1         /* $this$strictEqualSimpleTypes */
        //   225: aload           bArg
        //   227: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   232: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractStrictEqualityTypeChecker.strictEqualTypesInternal:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   235: ifne            240
        //   238: iconst_0       
        //   239: ireturn        
        //   240: iinc            i, 1
        //   243: goto            126
        //   246: iconst_1       
        //   247: ireturn        
        //    StackMapTable: 00 0C 36 40 01 4D 01 FF 00 00 00 04 07 00 02 07 00 1E 07 00 48 07 00 48 00 02 01 01 FF 00 19 00 00 00 00 FF 00 01 00 04 07 00 02 07 00 1E 07 00 48 07 00 48 00 00 0C FD 00 0E 01 01 FD 00 37 07 00 5E 07 00 5E 1F F9 00 19 FF 00 05 00 00 00 00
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
    
    private AbstractStrictEqualityTypeChecker() {
    }
    
    static {
        INSTANCE = new AbstractStrictEqualityTypeChecker();
    }
}
