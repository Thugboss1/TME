// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import kotlin.Metadata;
import java.lang.reflect.Member;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001cB#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller;", "M", "Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "caller", "isDefault", "", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "data", "Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "member", "getMember", "()Ljava/lang/reflect/Member;", "parameterTypes", "", "Ljava/lang/reflect/Type;", "getParameterTypes", "()Ljava/util/List;", "returnType", "getReturnType", "()Ljava/lang/reflect/Type;", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoxUnboxData", "kotlin-reflection" })
public final class InlineClassAwareCaller<M extends Member> implements Caller<M>
{
    private final BoxUnboxData data;
    private final Caller<M> caller;
    private final boolean isDefault;
    
    @Override
    public M getMember() {
        return this.caller.getMember();
    }
    
    @NotNull
    @Override
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
    
    @NotNull
    @Override
    public List<Type> getParameterTypes() {
        return this.caller.getParameterTypes();
    }
    
    @Nullable
    @Override
    public Object call(@NotNull final Object[] args) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "args"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;
        //    10: astore          5
        //    12: aload           5
        //    14: invokevirtual   kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData.component1:()Lkotlin/ranges/IntRange;
        //    17: astore_2       
        //    18: aload           5
        //    20: invokevirtual   kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData.component2:()[Ljava/lang/reflect/Method;
        //    23: astore_3       
        //    24: aload           5
        //    26: invokevirtual   kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData.component3:()Ljava/lang/reflect/Method;
        //    29: astore          box
        //    31: aload_1         /* args */
        //    32: astore          6
        //    34: iconst_0       
        //    35: istore          7
        //    37: aload           6
        //    39: aload           6
        //    41: arraylength    
        //    42: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    45: dup            
        //    46: ldc             "java.util.Arrays.copyOf(this, size)"
        //    48: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    51: dup            
        //    52: ifnonnull       65
        //    55: new             Lkotlin/TypeCastException;
        //    58: dup            
        //    59: ldc             "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
        //    61: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    64: athrow         
        //    65: astore          unboxed
        //    67: aload_2         /* range */
        //    68: dup            
        //    69: invokevirtual   kotlin/ranges/IntRange.getFirst:()I
        //    72: istore          6
        //    74: invokevirtual   kotlin/ranges/IntRange.getLast:()I
        //    77: istore          7
        //    79: iload           6
        //    81: iload           7
        //    83: if_icmpgt       142
        //    86: aload_3         /* unbox */
        //    87: iload           index
        //    89: aaload         
        //    90: astore          method
        //    92: aload_1         /* args */
        //    93: iload           index
        //    95: aaload         
        //    96: astore          arg
        //    98: aload           unboxed
        //   100: iload           index
        //   102: aload           method
        //   104: ifnull          126
        //   107: aload           arg
        //   109: ifnull          126
        //   112: aload           method
        //   114: aload           arg
        //   116: iconst_0       
        //   117: anewarray       Ljava/lang/Object;
        //   120: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   123: goto            128
        //   126: aload           arg
        //   128: aastore        
        //   129: iload           index
        //   131: iload           7
        //   133: if_icmpeq       142
        //   136: iinc            index, 1
        //   139: goto            86
        //   142: aload_0         /* this */
        //   143: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   146: aload           unboxed
        //   148: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   153: astore          result
        //   155: aload           box
        //   157: dup            
        //   158: ifnull          181
        //   161: aconst_null    
        //   162: iconst_1       
        //   163: anewarray       Ljava/lang/Object;
        //   166: dup            
        //   167: iconst_0       
        //   168: aload           result
        //   170: aastore        
        //   171: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   174: dup            
        //   175: ifnull          181
        //   178: goto            184
        //   181: pop            
        //   182: aload           result
        //   184: areturn        
        //    StackMapTable: 00 07 FF 00 41 00 05 07 00 02 07 00 67 07 00 69 07 00 6B 07 00 6D 00 01 07 00 67 FF 00 14 00 08 07 00 02 07 00 67 00 07 00 6B 07 00 6D 07 00 67 01 01 00 00 FF 00 27 00 0A 07 00 02 07 00 67 00 07 00 6B 07 00 6D 07 00 67 01 01 00 07 00 05 00 02 07 00 67 01 FF 00 01 00 08 07 00 02 07 00 67 00 07 00 6B 07 00 6D 07 00 67 01 01 00 03 07 00 67 01 07 00 05 FF 00 0D 00 06 07 00 02 00 00 00 07 00 6D 07 00 67 00 00 FF 00 26 00 07 00 00 00 00 00 00 07 00 05 00 01 07 00 05 FF 00 02 00 00 00 01 07 00 05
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
    
    public InlineClassAwareCaller(@NotNull final CallableMemberDescriptor descriptor, @NotNull final Caller<? extends M> caller, final boolean isDefault) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "descriptor"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* caller */
        //     7: ldc             "caller"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: aload_2         /* caller */
        //    18: putfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //    21: aload_0         /* this */
        //    22: iload_3         /* isDefault */
        //    23: putfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.isDefault:Z
        //    26: aload_0         /* this */
        //    27: aload_0         /* this */
        //    28: astore          4
        //    30: astore          31
        //    32: iconst_0       
        //    33: istore          5
        //    35: iconst_0       
        //    36: istore          6
        //    38: aload           4
        //    40: checkcast       Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller;
        //    43: astore          $this$run
        //    45: iconst_0       
        //    46: istore          $i$a$-run-InlineClassAwareCaller$data$1
        //    48: aload_1         /* descriptor */
        //    49: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    54: dup            
        //    55: ifnonnull       61
        //    58: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    61: dup            
        //    62: ldc             "descriptor.returnType!!"
        //    64: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    67: invokestatic    kotlin/reflect/jvm/internal/calls/InlineClassAwareCallerKt.toInlineClass:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;
        //    70: dup            
        //    71: ifnull          81
        //    74: aload_1         /* descriptor */
        //    75: invokestatic    kotlin/reflect/jvm/internal/calls/InlineClassAwareCallerKt.getBoxMethod:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;
        //    78: goto            83
        //    81: pop            
        //    82: aconst_null    
        //    83: astore          box
        //    85: aload_1         /* descriptor */
        //    86: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    89: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Z
        //    92: ifeq            137
        //    95: getstatic       kotlin/ranges/IntRange.Companion:Lkotlin/ranges/IntRange$Companion;
        //    98: invokevirtual   kotlin/ranges/IntRange$Companion.getEMPTY:()Lkotlin/ranges/IntRange;
        //   101: astore          10
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/reflect/Method;
        //   107: astore          13
        //   109: aload           10
        //   111: aload           13
        //   113: aload           box
        //   115: astore          33
        //   117: astore          34
        //   119: astore          35
        //   121: new             Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;
        //   124: dup            
        //   125: aload           35
        //   127: aload           34
        //   129: aload           33
        //   131: invokespecial   kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData.<init>:(Lkotlin/ranges/IntRange;[Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
        //   134: goto            798
        //   137: nop            
        //   138: aload           $this$run
        //   140: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   143: instanceof      Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;
        //   146: ifeq            153
        //   149: iconst_m1      
        //   150: goto            226
        //   153: aload_1         /* descriptor */
        //   154: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   157: ifeq            179
        //   160: aload           $this$run
        //   162: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   165: instanceof      Lkotlin/reflect/jvm/internal/calls/BoundCaller;
        //   168: ifeq            175
        //   171: iconst_m1      
        //   172: goto            226
        //   175: iconst_0       
        //   176: goto            226
        //   179: aload_1         /* descriptor */
        //   180: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getDispatchReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   185: ifnull          225
        //   188: aload           $this$run
        //   190: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.caller:Lkotlin/reflect/jvm/internal/calls/Caller;
        //   193: instanceof      Lkotlin/reflect/jvm/internal/calls/BoundCaller;
        //   196: ifne            225
        //   199: aload_1         /* descriptor */
        //   200: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   205: dup            
        //   206: ldc             "descriptor.containingDeclaration"
        //   208: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   211: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isInlineClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   214: ifeq            221
        //   217: iconst_0       
        //   218: goto            226
        //   221: iconst_1       
        //   222: goto            226
        //   225: iconst_0       
        //   226: istore          shift
        //   228: aload           $this$run
        //   230: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.isDefault:Z
        //   233: ifeq            240
        //   236: iconst_2       
        //   237: goto            241
        //   240: iconst_0       
        //   241: istore          extraArgumentsTail
        //   243: new             Ljava/util/ArrayList;
        //   246: dup            
        //   247: invokespecial   java/util/ArrayList.<init>:()V
        //   250: astore          16
        //   252: iconst_0       
        //   253: istore          17
        //   255: iconst_0       
        //   256: istore          18
        //   258: aload           16
        //   260: astore          kotlinParameterTypes
        //   262: iconst_0       
        //   263: istore          $i$a$-also-InlineClassAwareCaller$data$1$kotlinParameterTypes$1
        //   265: aload_1         /* descriptor */
        //   266: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getExtensionReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   271: dup            
        //   272: ifnull          283
        //   275: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   280: goto            285
        //   283: pop            
        //   284: aconst_null    
        //   285: astore          extensionReceiverType
        //   287: aload           extensionReceiverType
        //   289: ifnull          303
        //   292: aload           kotlinParameterTypes
        //   294: aload           extensionReceiverType
        //   296: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   299: pop            
        //   300: goto            426
        //   303: aload_1         /* descriptor */
        //   304: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   307: ifeq            375
        //   310: aload_1         /* descriptor */
        //   311: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   314: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getConstructedClass:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   319: dup            
        //   320: ldc             "descriptor.constructedClass"
        //   322: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   325: astore          constructedClass
        //   327: aload           constructedClass
        //   329: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.isInner:()Z
        //   334: ifeq            426
        //   337: aload           kotlinParameterTypes
        //   339: aload           constructedClass
        //   341: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   346: dup            
        //   347: ifnonnull       360
        //   350: new             Lkotlin/TypeCastException;
        //   353: dup            
        //   354: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   356: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   359: athrow         
        //   360: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   363: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   368: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   371: pop            
        //   372: goto            426
        //   375: aload_1         /* descriptor */
        //   376: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   381: dup            
        //   382: ldc             "descriptor.containingDeclaration"
        //   384: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   387: astore          containingDeclaration
        //   389: aload           containingDeclaration
        //   391: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   394: ifeq            426
        //   397: aload           containingDeclaration
        //   399: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   402: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.isInline:()Z
        //   407: ifeq            426
        //   410: aload           kotlinParameterTypes
        //   412: aload           containingDeclaration
        //   414: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   417: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   422: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   425: pop            
        //   426: aload_1         /* descriptor */
        //   427: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   432: dup            
        //   433: ldc             "descriptor.valueParameters"
        //   435: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   438: checkcast       Ljava/lang/Iterable;
        //   441: astore          $this$mapTo$iv
        //   443: iconst_0       
        //   444: istore          $i$f$mapTo
        //   446: aload           $this$mapTo$iv
        //   448: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   453: astore          24
        //   455: aload           24
        //   457: invokeinterface java/util/Iterator.hasNext:()Z
        //   462: ifeq            513
        //   465: aload           24
        //   467: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   472: astore          item$iv
        //   474: aload           kotlinParameterTypes
        //   476: checkcast       Ljava/util/Collection;
        //   479: aload           item$iv
        //   481: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   484: astore          26
        //   486: astore          27
        //   488: iconst_0       
        //   489: istore          $i$a$-unknown-InlineClassAwareCaller$data$1$kotlinParameterTypes$1$1
        //   491: aload           p1
        //   493: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   498: astore          29
        //   500: aload           27
        //   502: aload           29
        //   504: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   509: pop            
        //   510: goto            455
        //   513: aload           kotlinParameterTypes
        //   515: checkcast       Ljava/util/Collection;
        //   518: pop            
        //   519: nop            
        //   520: nop            
        //   521: nop            
        //   522: aload           16
        //   524: checkcast       Ljava/util/List;
        //   527: astore          kotlinParameterTypes
        //   529: aload           kotlinParameterTypes
        //   531: invokeinterface java/util/List.size:()I
        //   536: iload           shift
        //   538: iadd           
        //   539: iload           extraArgumentsTail
        //   541: iadd           
        //   542: istore          expectedArgsSize
        //   544: aload           $this$run
        //   546: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   549: invokestatic    kotlin/reflect/jvm/internal/calls/CallerKt.getArity:(Lkotlin/reflect/jvm/internal/calls/Caller;)I
        //   552: iload           expectedArgsSize
        //   554: if_icmpeq       660
        //   557: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   560: dup            
        //   561: new             Ljava/lang/StringBuilder;
        //   564: dup            
        //   565: invokespecial   java/lang/StringBuilder.<init>:()V
        //   568: ldc_w           "Inconsistent number of parameters in the descriptor and Java reflection object: "
        //   571: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   574: aload           $this$run
        //   576: checkcast       Lkotlin/reflect/jvm/internal/calls/Caller;
        //   579: invokestatic    kotlin/reflect/jvm/internal/calls/CallerKt.getArity:(Lkotlin/reflect/jvm/internal/calls/Caller;)I
        //   582: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   585: ldc_w           " != "
        //   588: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   591: iload           expectedArgsSize
        //   593: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   596: bipush          10
        //   598: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   601: ldc_w           "Calling: "
        //   604: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   607: aload_1         /* descriptor */
        //   608: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   611: bipush          10
        //   613: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   616: ldc_w           "Parameter types: "
        //   619: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   622: aload           $this$run
        //   624: invokevirtual   kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.getParameterTypes:()Ljava/util/List;
        //   627: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   630: ldc_w           ")\n"
        //   633: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   636: ldc_w           "Default: "
        //   639: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   642: aload           $this$run
        //   644: getfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.isDefault:Z
        //   647: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   650: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   653: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   656: checkcast       Ljava/lang/Throwable;
        //   659: athrow         
        //   660: iconst_0       
        //   661: istore          18
        //   663: iconst_0       
        //   664: istore          19
        //   666: iload           shift
        //   668: iload           18
        //   670: invokestatic    java/lang/Math.max:(II)I
        //   673: aload           kotlinParameterTypes
        //   675: invokeinterface java/util/List.size:()I
        //   680: iload           shift
        //   682: iadd           
        //   683: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //   686: astore          argumentRange
        //   688: iload           expectedArgsSize
        //   690: anewarray       Ljava/lang/reflect/Method;
        //   693: astore          19
        //   695: iconst_0       
        //   696: istore          20
        //   698: iload           20
        //   700: iload           expectedArgsSize
        //   702: if_icmpge       780
        //   705: aload           19
        //   707: iload           20
        //   709: iload           20
        //   711: istore          21
        //   713: istore          11
        //   715: astore          12
        //   717: iconst_0       
        //   718: istore          $i$a$-<init>-InlineClassAwareCaller$data$1$unbox$1
        //   720: aload           argumentRange
        //   722: iload           i
        //   724: invokevirtual   kotlin/ranges/IntRange.contains:(I)Z
        //   727: ifeq            764
        //   730: aload           kotlinParameterTypes
        //   732: iload           i
        //   734: iload           shift
        //   736: isub           
        //   737: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   742: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   745: invokestatic    kotlin/reflect/jvm/internal/calls/InlineClassAwareCallerKt.toInlineClass:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;
        //   748: dup            
        //   749: ifnull          759
        //   752: aload_1         /* descriptor */
        //   753: invokestatic    kotlin/reflect/jvm/internal/calls/InlineClassAwareCallerKt.getUnboxMethod:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;
        //   756: goto            765
        //   759: pop            
        //   760: aconst_null    
        //   761: goto            765
        //   764: aconst_null    
        //   765: astore          10
        //   767: aload           12
        //   769: iload           11
        //   771: aload           10
        //   773: aastore        
        //   774: iinc            20, 1
        //   777: goto            698
        //   780: aload           19
        //   782: astore          unbox
        //   784: new             Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;
        //   787: dup            
        //   788: aload           argumentRange
        //   790: aload           unbox
        //   792: aload           box
        //   794: invokespecial   kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData.<init>:(Lkotlin/ranges/IntRange;[Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
        //   797: nop            
        //   798: astore          32
        //   800: aload           31
        //   802: aload           32
        //   804: putfield        kotlin/reflect/jvm/internal/calls/InlineClassAwareCaller.data:Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;
        //   807: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller<+TM;>;Z)V
        //    StackMapTable: 00 1B FF 00 3D 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 98 53 07 00 A6 41 07 00 6D FF 00 35 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 07 00 6D 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 0F 15 03 29 03 40 01 FF 00 0D 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 07 00 6D 00 00 00 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 FF 00 29 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 07 00 6D 00 00 00 00 01 01 07 00 D0 00 00 07 00 D0 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 D6 41 07 00 98 11 FF 00 38 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 07 00 6D 00 00 00 00 01 01 07 00 D0 00 00 07 00 D0 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 02 07 00 D0 07 00 EE 0E 32 FF 00 1C 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 07 00 6D 00 00 00 00 01 01 07 00 D0 00 00 07 00 D0 00 00 00 00 07 01 02 00 00 00 00 00 00 07 00 02 00 00 FF 00 39 00 20 00 07 00 90 00 00 00 00 00 07 00 02 00 07 00 6D 00 00 00 00 01 01 07 00 D0 00 00 07 00 D0 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 92 00 20 00 07 00 90 00 00 00 00 00 00 00 07 00 6D 00 00 00 00 01 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 11 07 00 02 00 00 FF 00 25 00 20 00 07 00 90 00 00 00 00 00 00 00 07 00 6D 00 00 00 00 01 00 01 07 00 69 00 07 00 6B 01 00 00 00 00 00 00 00 00 00 07 01 11 07 00 02 00 00 FF 00 3C 00 20 00 07 00 90 00 00 00 00 00 00 00 07 00 6D 00 01 07 00 6B 00 01 00 01 07 00 69 00 07 00 6B 01 00 00 00 00 00 00 00 00 00 07 01 11 07 00 02 00 01 07 00 A6 04 40 07 00 6D FF 00 0E 00 20 00 00 00 00 00 00 00 00 00 07 00 6D 00 00 00 00 00 00 00 07 00 69 00 07 00 6B 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 11 00 20 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 30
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
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u0086\u0002J\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0086\u0002¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "", "argumentRange", "Lkotlin/ranges/IntRange;", "unbox", "", "Ljava/lang/reflect/Method;", "box", "(Lkotlin/ranges/IntRange;[Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "getArgumentRange", "()Lkotlin/ranges/IntRange;", "getBox", "()Ljava/lang/reflect/Method;", "getUnbox", "()[Ljava/lang/reflect/Method;", "[Ljava/lang/reflect/Method;", "component1", "component2", "component3", "kotlin-reflection" })
    private static final class BoxUnboxData
    {
        @NotNull
        private final IntRange argumentRange;
        @NotNull
        private final Method[] unbox;
        @Nullable
        private final Method box;
        
        @NotNull
        public final IntRange component1() {
            return this.argumentRange;
        }
        
        @NotNull
        public final Method[] component2() {
            return this.unbox;
        }
        
        @Nullable
        public final Method component3() {
            return this.box;
        }
        
        public BoxUnboxData(@NotNull final IntRange argumentRange, @NotNull final Method[] unbox, @Nullable final Method box) {
            Intrinsics.checkParameterIsNotNull(argumentRange, "argumentRange");
            Intrinsics.checkParameterIsNotNull(unbox, "unbox");
            this.argumentRange = argumentRange;
            this.unbox = unbox;
            this.box = box;
        }
    }
}
