// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Member;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import kotlin.Metadata;
import java.lang.reflect.Method;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\u0016\u0017B\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J%\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0004¢\u0006\u0002\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "Ljava/lang/reflect/Method;", "unboxMethod", "parameterTypes", "", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Method;Ljava/util/List;)V", "member", "getMember", "()Ljava/lang/reflect/Method;", "getParameterTypes", "()Ljava/util/List;", "returnType", "getReturnType", "()Ljava/lang/reflect/Type;", "callMethod", "", "instance", "args", "", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "Bound", "Unbound", "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound;", "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Bound;", "kotlin-reflection" })
public abstract class InternalUnderlyingValOfInlineClass implements Caller<Method>
{
    @NotNull
    private final Type returnType;
    private final Method unboxMethod;
    @NotNull
    private final List<Type> parameterTypes;
    
    @Nullable
    @Override
    public final Method getMember() {
        return null;
    }
    
    @NotNull
    @Override
    public final Type getReturnType() {
        return this.returnType;
    }
    
    @Nullable
    protected final Object callMethod(@Nullable final Object instance, @NotNull final Object[] args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        return this.unboxMethod.invoke(instance, Arrays.copyOf(args, args.length));
    }
    
    @NotNull
    @Override
    public final List<Type> getParameterTypes() {
        return this.parameterTypes;
    }
    
    private InternalUnderlyingValOfInlineClass(final Method unboxMethod, final List<? extends Type> parameterTypes) {
        this.unboxMethod = unboxMethod;
        this.parameterTypes = (List<Type>)parameterTypes;
        final Class<?> returnType = this.unboxMethod.getReturnType();
        Intrinsics.checkExpressionValueIsNotNull(returnType, "unboxMethod.returnType");
        this.returnType = returnType;
    }
    
    public void checkArguments(@NotNull final Object[] args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        DefaultImpls.checkArguments((Caller<? extends Member>)this, args);
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound;", "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass;", "unboxMethod", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    public static final class Unbound extends InternalUnderlyingValOfInlineClass
    {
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
            //     7: aload_1         /* args */
            //     8: invokevirtual   kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound.checkArguments:([Ljava/lang/Object;)V
            //    11: aload_0         /* this */
            //    12: aload_1         /* args */
            //    13: iconst_0       
            //    14: aaload         
            //    15: getstatic       kotlin/reflect/jvm/internal/calls/CallerImpl.Companion:Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;
            //    18: aload_1         /* args */
            //    19: astore_3       
            //    20: astore_2       
            //    21: astore          10
            //    23: astore          9
            //    25: iconst_0       
            //    26: istore          $i$f$dropFirst
            //    28: aload_3         /* $this$dropFirst$iv */
            //    29: arraylength    
            //    30: iconst_1       
            //    31: if_icmpgt       41
            //    34: iconst_0       
            //    35: anewarray       Ljava/lang/Object;
            //    38: goto            77
            //    41: aload_3         /* $this$dropFirst$iv */
            //    42: astore          5
            //    44: iconst_1       
            //    45: istore          6
            //    47: aload_3         /* $this$dropFirst$iv */
            //    48: arraylength    
            //    49: istore          7
            //    51: iconst_0       
            //    52: istore          8
            //    54: aload           5
            //    56: iload           6
            //    58: iload           7
            //    60: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;
            //    63: dup            
            //    64: ifnonnull       77
            //    67: new             Lkotlin/TypeCastException;
            //    70: dup            
            //    71: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
            //    73: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
            //    76: athrow         
            //    77: astore          11
            //    79: aload           9
            //    81: aload           10
            //    83: aload           11
            //    85: invokevirtual   kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound.callMethod:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            //    88: areturn        
            //    StackMapTable: 00 02 FF 00 29 00 0B 00 00 00 07 00 32 00 00 00 00 00 07 00 02 07 00 30 00 00 FF 00 23 00 0B 00 00 00 00 00 00 00 00 00 07 00 02 07 00 30 00 01 07 00 32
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
        
        public Unbound(@NotNull final Method unboxMethod) {
            Intrinsics.checkParameterIsNotNull(unboxMethod, "unboxMethod");
            super(unboxMethod, CollectionsKt__CollectionsJVMKt.listOf(unboxMethod.getDeclaringClass()), null);
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Bound;", "Lkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "unboxMethod", "Ljava/lang/reflect/Method;", "boundReceiver", "", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    public static final class Bound extends InternalUnderlyingValOfInlineClass implements BoundCaller
    {
        private final Object boundReceiver;
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            return this.callMethod(this.boundReceiver, args);
        }
        
        public Bound(@NotNull final Method unboxMethod, @Nullable final Object boundReceiver) {
            Intrinsics.checkParameterIsNotNull(unboxMethod, "unboxMethod");
            super(unboxMethod, CollectionsKt__CollectionsKt.emptyList(), null);
            this.boundReceiver = boundReceiver;
        }
    }
}
