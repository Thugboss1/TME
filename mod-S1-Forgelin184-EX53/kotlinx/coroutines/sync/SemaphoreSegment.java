// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.sync;

import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlinx.coroutines.internal.Segment;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\t8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b" }, d2 = { "Lkotlinx/coroutines/sync/SemaphoreSegment;", "Lkotlinx/coroutines/internal/Segment;", "", "id", "prev", "<init>", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)V", "", "index", "", "cancel", "(I)Z", "", "expected", "value", "cas", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "get", "(I)Ljava/lang/Object;", "getAndSet", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "getRemoved", "()Z", "removed", "kotlinx-coroutines-core" })
final class SemaphoreSegment extends Segment<SemaphoreSegment>
{
    @NotNull
    AtomicReferenceArray acquirers;
    private volatile int cancelledSlots;
    private static final AtomicIntegerFieldUpdater cancelledSlots$FU;
    
    @Override
    public boolean getRemoved() {
        return this.cancelledSlots == SemaphoreKt.access$getSEGMENT_SIZE$p();
    }
    
    @Nullable
    public final Object get(final int index) {
        final int $i$f$get = 0;
        return this.acquirers.get(index);
    }
    
    public final boolean cas(final int index, @Nullable final Object expected, @Nullable final Object value) {
        final int $i$f$cas = 0;
        return this.acquirers.compareAndSet(index, expected, value);
    }
    
    @Nullable
    public final Object getAndSet(final int index, @Nullable final Object value) {
        final int $i$f$getAndSet = 0;
        return this.acquirers.getAndSet(index, value);
    }
    
    public final boolean cancel(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getCANCELLED$p:()Lkotlinx/coroutines/internal/Symbol;
        //     5: astore          value$iv
        //     7: iconst_0       
        //     8: istore          $i$f$getAndSet
        //    10: aload_3         /* this_$iv */
        //    11: getfield        kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    14: iload_1         /* index */
        //    15: aload           value$iv
        //    17: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.getAndSet:(ILjava/lang/Object;)Ljava/lang/Object;
        //    20: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getRESUMED$p:()Lkotlinx/coroutines/internal/Symbol;
        //    23: if_acmpeq       30
        //    26: iconst_1       
        //    27: goto            31
        //    30: iconst_0       
        //    31: istore_2        /* cancelled */
        //    32: aload_0         /* this */
        //    33: getstatic       kotlinx/coroutines/sync/SemaphoreSegment.cancelledSlots$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
        //    36: swap           
        //    37: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.incrementAndGet:(Ljava/lang/Object;)I
        //    40: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    43: if_icmpne       50
        //    46: aload_0         /* this */
        //    47: invokevirtual   kotlinx/coroutines/sync/SemaphoreSegment.remove:()V
        //    50: iload_2         /* cancelled */
        //    51: ireturn        
        //    StackMapTable: 00 03 FF 00 1E 00 06 07 00 02 01 00 07 00 02 07 00 52 01 00 00 40 01 FF 00 12 00 06 07 00 02 01 01 07 00 02 07 00 52 01 00 00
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
    public String toString() {
        return "SemaphoreSegment[id=" + this.getId() + ", hashCode=" + this.hashCode() + ']';
    }
    
    public SemaphoreSegment(final long id, @Nullable final SemaphoreSegment prev) {
        super(id, prev);
        this.acquirers = new AtomicReferenceArray(SemaphoreKt.access$getSEGMENT_SIZE$p());
        this.cancelledSlots = 0;
    }
    
    static {
        cancelledSlots$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreSegment.class, "cancelledSlots");
    }
}
