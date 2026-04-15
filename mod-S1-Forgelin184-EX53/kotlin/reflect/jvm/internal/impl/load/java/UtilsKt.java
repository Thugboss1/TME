// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class UtilsKt
{
    @Nullable
    public static final JavaDefaultValue lexicalCastFrom(@NotNull final KotlinType $this$lexicalCastFrom, @NotNull final String value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$lexicalCastFrom"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* value */
        //     7: ldc             "value"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$lexicalCastFrom */
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    16: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    21: astore_2        /* typeDescriptor */
        //    22: aload_2         /* typeDescriptor */
        //    23: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    26: ifeq            116
        //    29: aload_2         /* typeDescriptor */
        //    30: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    33: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    38: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.ENUM_CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    41: if_acmpne       116
        //    44: aload_2         /* typeDescriptor */
        //    45: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    48: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedInnerClassesScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    53: aload_1         /* value */
        //    54: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    57: dup            
        //    58: ldc             "Name.identifier(value)"
        //    60: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_BACKEND:Lkotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    69: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedClassifier:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    74: astore_3        /* descriptor */
        //    75: aload_3         /* descriptor */
        //    76: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    79: ifeq            114
        //    82: aload_3         /* descriptor */
        //    83: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    86: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    91: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.ENUM_ENTRY:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    94: if_acmpne       114
        //    97: new             Lkotlin/reflect/jvm/internal/impl/load/java/EnumEntry;
        //   100: dup            
        //   101: aload_3         /* descriptor */
        //   102: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   105: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/EnumEntry.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)V
        //   108: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/JavaDefaultValue;
        //   111: goto            115
        //   114: aconst_null    
        //   115: areturn        
        //   116: aload_0         /* $this$lexicalCastFrom */
        //   117: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNotNullable:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   120: astore_3        /* type */
        //   121: aload_1         /* value */
        //   122: invokestatic    kotlin/reflect/jvm/internal/impl/utils/NumbersKt.extractRadix:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/utils/NumberWithRadix;
        //   125: astore          6
        //   127: aload           6
        //   129: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/NumberWithRadix.component1:()Ljava/lang/String;
        //   132: astore          4
        //   134: aload           6
        //   136: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/NumberWithRadix.component2:()I
        //   139: istore          radix
        //   141: nop            
        //   142: nop            
        //   143: aload_3         /* type */
        //   144: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isBoolean:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   147: ifeq            167
        //   150: aload_1         /* value */
        //   151: astore          7
        //   153: iconst_0       
        //   154: istore          8
        //   156: aload           7
        //   158: invokestatic    java/lang/Boolean.parseBoolean:(Ljava/lang/String;)Z
        //   161: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   164: goto            292
        //   167: aload_3         /* type */
        //   168: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isChar:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   171: ifeq            184
        //   174: aload_1         /* value */
        //   175: checkcast       Ljava/lang/CharSequence;
        //   178: invokestatic    kotlin/text/StringsKt.singleOrNull:(Ljava/lang/CharSequence;)Ljava/lang/Character;
        //   181: goto            292
        //   184: aload_3         /* type */
        //   185: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isByte:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   188: ifeq            201
        //   191: aload           number
        //   193: iload           radix
        //   195: invokestatic    kotlin/text/StringsKt.toByteOrNull:(Ljava/lang/String;I)Ljava/lang/Byte;
        //   198: goto            292
        //   201: aload_3         /* type */
        //   202: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isShort:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   205: ifeq            218
        //   208: aload           number
        //   210: iload           radix
        //   212: invokestatic    kotlin/text/StringsKt.toShortOrNull:(Ljava/lang/String;I)Ljava/lang/Short;
        //   215: goto            292
        //   218: aload_3         /* type */
        //   219: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isInt:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   222: ifeq            235
        //   225: aload           number
        //   227: iload           radix
        //   229: invokestatic    kotlin/text/StringsKt.toIntOrNull:(Ljava/lang/String;I)Ljava/lang/Integer;
        //   232: goto            292
        //   235: aload_3         /* type */
        //   236: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isLong:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   239: ifeq            252
        //   242: aload           number
        //   244: iload           radix
        //   246: invokestatic    kotlin/text/StringsKt.toLongOrNull:(Ljava/lang/String;I)Ljava/lang/Long;
        //   249: goto            292
        //   252: aload_3         /* type */
        //   253: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isFloat:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   256: ifeq            266
        //   259: aload_1         /* value */
        //   260: invokestatic    kotlin/text/StringsKt.toFloatOrNull:(Ljava/lang/String;)Ljava/lang/Float;
        //   263: goto            292
        //   266: aload_3         /* type */
        //   267: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isDouble:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   270: ifeq            280
        //   273: aload_1         /* value */
        //   274: invokestatic    kotlin/text/StringsKt.toDoubleOrNull:(Ljava/lang/String;)Ljava/lang/Double;
        //   277: goto            292
        //   280: aload_3         /* type */
        //   281: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isString:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   284: ifeq            291
        //   287: aload_1         /* value */
        //   288: goto            292
        //   291: aconst_null    
        //   292: astore          7
        //   294: goto            302
        //   297: astore          e
        //   299: aconst_null    
        //   300: astore          7
        //   302: aload           7
        //   304: astore          result
        //   306: aload           result
        //   308: ifnull          326
        //   311: new             Lkotlin/reflect/jvm/internal/impl/load/java/Constant;
        //   314: dup            
        //   315: aload           result
        //   317: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/Constant.<init>:(Ljava/lang/Object;)V
        //   320: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/JavaDefaultValue;
        //   323: goto            327
        //   326: aconst_null    
        //   327: areturn        
        //    StackMapTable: 00 11 F9 00 72 40 07 00 55 FD 00 00 07 00 17 07 00 57 FF 00 32 00 06 00 07 00 57 00 07 00 17 07 00 57 01 00 00 10 10 10 10 F9 00 10 0D 0D FF 00 0A 00 00 00 00 40 07 00 B7 44 07 00 0B FF 00 04 00 08 00 00 00 00 00 00 00 07 00 B7 00 00 FF 00 17 00 00 00 00 40 07 00 55
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  141    294    297    302    Ljava/lang/IllegalArgumentException;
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
