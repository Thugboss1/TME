// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001c\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006H\u0087\b¢\u0006\u0002\u0010\u0007*\u0010\b\u0007\u0010\b\"\u00020\u00032\u00020\u0003B\u0002\b\t¨\u0006\n" }, d2 = { "synchronized", "T", "lock", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "block", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "SynchronizedObject", "Lkotlinx/coroutines/InternalCoroutinesApi;", "kotlinx-coroutines-core" })
public final class SynchronizedKt
{
    @InternalCoroutinesApi
    public static final <T> T synchronized(@NotNull final Object lock, @NotNull final Function0<? extends T> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$synchronized */
        //     3: aload_0         /* lock */
        //     4: ldc             "lock"
        //     6: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     9: aload_1         /* block */
        //    10: ldc             "block"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: iconst_0       
        //    16: istore_3       
        //    17: iconst_0       
        //    18: istore          4
        //    20: aload_0         /* lock */
        //    21: monitorenter   
        //    22: nop            
        //    23: aload_1         /* block */
        //    24: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    29: astore          4
        //    31: iconst_1       
        //    32: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    35: aload_0         /* lock */
        //    36: monitorexit    
        //    37: iconst_1       
        //    38: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    41: aload           4
        //    43: goto            61
        //    46: astore          4
        //    48: iconst_1       
        //    49: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    52: aload_0         /* lock */
        //    53: monitorexit    
        //    54: iconst_1       
        //    55: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    58: aload           4
        //    60: athrow         
        //    61: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/lang/Object;Lkotlin/jvm/functions/Function0<+TT;>;)TT;
        //    StackMapTable: 00 02 FF 00 2E 00 04 07 00 04 07 00 29 01 01 00 01 07 00 38 FF 00 0E 00 05 07 00 04 07 00 29 01 01 07 00 04 00 01 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  22     31     46     61     Any
        //  46     48     46     61     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
