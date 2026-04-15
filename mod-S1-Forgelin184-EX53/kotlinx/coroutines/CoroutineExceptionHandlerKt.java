// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a%\u0010\u0000\u001a\u00020\u00012\u001a\b\u0004\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086\b\u001a\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0005H\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0000¨\u0006\r" }, d2 = { "CoroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handler", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext;", "", "", "handleCoroutineException", "context", "exception", "handlerException", "originalException", "thrownException", "kotlinx-coroutines-core" })
public final class CoroutineExceptionHandlerKt
{
    @InternalCoroutinesApi
    public static final void handleCoroutineException(@NotNull final CoroutineContext context, @NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        try {
            final CoroutineExceptionHandler coroutineExceptionHandler = context.get((CoroutineContext.Key<CoroutineExceptionHandler>)CoroutineExceptionHandler.Key);
            if (coroutineExceptionHandler != null) {
                final CoroutineExceptionHandler it = coroutineExceptionHandler;
                final int n = 0;
                it.handleException(context, exception);
                return;
            }
        }
        catch (final Throwable t) {
            CoroutineExceptionHandlerImplKt.handleCoroutineExceptionImpl(context, handlerException(exception, t));
            return;
        }
        CoroutineExceptionHandlerImplKt.handleCoroutineExceptionImpl(context, exception);
    }
    
    @NotNull
    public static final Throwable handlerException(@NotNull final Throwable originalException, @NotNull final Throwable thrownException) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "originalException"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* thrownException */
        //     7: ldc             "thrownException"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* originalException */
        //    13: aload_1         /* thrownException */
        //    14: if_acmpne       19
        //    17: aload_0         /* originalException */
        //    18: areturn        
        //    19: new             Ljava/lang/RuntimeException;
        //    22: dup            
        //    23: ldc             "Exception while trying to handle coroutine exception"
        //    25: aload_1         /* thrownException */
        //    26: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    29: astore_2       
        //    30: iconst_0       
        //    31: istore_3       
        //    32: iconst_0       
        //    33: istore          4
        //    35: aload_2        
        //    36: astore          $this$apply
        //    38: iconst_0       
        //    39: istore          $i$a$-apply-CoroutineExceptionHandlerKt$handlerException$1
        //    41: aload           $this$apply
        //    43: checkcast       Ljava/lang/Throwable;
        //    46: astore          7
        //    48: aload_0         /* originalException */
        //    49: astore          other$iv
        //    51: iconst_0       
        //    52: istore          $i$f$addSuppressedThrowable
        //    54: aload           $this$addSuppressedThrowable$iv
        //    56: aload           other$iv
        //    58: invokestatic    kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //    61: nop            
        //    62: nop            
        //    63: aload_2        
        //    64: checkcast       Ljava/lang/Throwable;
        //    67: areturn        
        //    StackMapTable: 00 01 13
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
    public static final CoroutineExceptionHandler CoroutineExceptionHandler(@NotNull final Function2<? super CoroutineContext, ? super Throwable, Unit> handler) {
        final int $i$f$CoroutineExceptionHandler = 0;
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        return (CoroutineExceptionHandler)new CoroutineExceptionHandlerKt$CoroutineExceptionHandler.CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1((Function2)handler, (CoroutineContext.Key)CoroutineExceptionHandler.Key);
    }
}
