// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import kotlin.TypeCastException;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001:\u0004KLMNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\f\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0010\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001c\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00042\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\f\b\u0000\u0010\u001e*\u00060\u0000j\u0002`\u00042\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\f\u0012\b\u0012\u00060\u0000j\u0002`\u00040\"¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b'\u0010\bJ\u001b\u0010(\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0003J,\u0010,\u001a\u00020+2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0081\b¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u0001H\u0086\b¢\u0006\u0004\b1\u00102J.\u00103\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b5\u0010&J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J/\u0010>\u001a\u00020=2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010<\u001a\u00020+H\u0001¢\u0006\u0004\b>\u0010?J'\u0010C\u001a\u00020\u00062\n\u0010@\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0000¢\u0006\u0004\bA\u0010BR\u0013\u0010D\u001a\u00020\n8F@\u0006¢\u0006\u0006\u001a\u0004\bD\u00100R\u0013\u0010\u0014\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bE\u00102R\u0017\u0010G\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bF\u0010&R\u0013\u0010@\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bH\u00102R\u0017\u0010J\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bI\u0010&¨\u0006O" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "addLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lkotlin/Function0;", "", "condition", "addLastIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Z", "Lkotlin/Function1;", "predicate", "addLastIfPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;)Z", "addLastIfPrevAndIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "next", "addNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "addOneIfEmpty", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "_prev", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "correctPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "T", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeAddLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "describeRemoveFirst", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "findHead", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "finishAdd", "finishRemove", "helpDelete", "helpRemove", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "makeCondAddOp", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "markPrev", "remove", "()Z", "removeFirstIfIsInstanceOf", "()Ljava/lang/Object;", "removeFirstIfIsInstanceOfOrPeekIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "removeFirstOrNull", "Lkotlinx/coroutines/internal/Removed;", "removed", "()Lkotlinx/coroutines/internal/Removed;", "", "toString", "()Ljava/lang/String;", "condAdd", "", "tryCondAddNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I", "prev", "validateNode$kotlinx_coroutines_core", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "validateNode", "isRemoved", "getNext", "getNextNode", "nextNode", "getPrev", "getPrevNode", "prevNode", "AbstractAtomicDesc", "AddLastDesc", "CondAddOp", "RemoveFirstDesc", "kotlinx-coroutines-core" })
@InternalCoroutinesApi
public class LockFreeLinkedListNode
{
    volatile Object _next;
    static final AtomicReferenceFieldUpdater _next$FU;
    volatile Object _prev;
    static final AtomicReferenceFieldUpdater _prev$FU;
    private volatile Object _removedRef;
    private static final AtomicReferenceFieldUpdater _removedRef$FU;
    
    private final Removed removed() {
        Removed removed;
        if ((removed = (Removed)this._removedRef) == null) {
            final Removed it = new Removed(this);
            final int n = 0;
            LockFreeLinkedListNode._removedRef$FU.lazySet(this, it);
            removed = it;
        }
        return removed;
    }
    
    @PublishedApi
    @NotNull
    public final CondAddOp makeCondAddOp(@NotNull final LockFreeLinkedListNode node, @NotNull final Function0<Boolean> condition) {
        final int $i$f$makeCondAddOp = 0;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        return (CondAddOp)new LockFreeLinkedListNode$makeCondAddOp.LockFreeLinkedListNode$makeCondAddOp$1((Function0)condition, node, node);
    }
    
    public final boolean isRemoved() {
        return this.getNext() instanceof Removed;
    }
    
    @NotNull
    public final Object getNext() {
        final LockFreeLinkedListNode $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object next;
        while (true) {
            next = $this$loop$iv._next;
            final int n = 0;
            if (!(next instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor)next).perform(this);
        }
        return next;
    }
    
    @NotNull
    public final LockFreeLinkedListNode getNextNode() {
        return LockFreeLinkedListKt.unwrap(this.getNext());
    }
    
    @NotNull
    public final Object getPrev() {
        final LockFreeLinkedListNode $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object prev = $this$loop$iv._prev;
            final int n = 0;
            if (prev instanceof Removed) {
                return prev;
            }
            final Object o = prev;
            if (o == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode)o;
            if (((LockFreeLinkedListNode)prev).getNext() == this) {
                return prev;
            }
            this.correctPrev((LockFreeLinkedListNode)prev, null);
        }
    }
    
    @NotNull
    public final LockFreeLinkedListNode getPrevNode() {
        return LockFreeLinkedListKt.unwrap(this.getPrev());
    }
    
    public final boolean addOneIfEmpty(@NotNull final LockFreeLinkedListNode node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        LockFreeLinkedListNode._prev$FU.lazySet(node, this);
        LockFreeLinkedListNode._next$FU.lazySet(node, this);
        while (true) {
            final Object next = this.getNext();
            if (next != this) {
                return false;
            }
            if (LockFreeLinkedListNode._next$FU.compareAndSet(this, this, node)) {
                node.finishAdd(this);
                return true;
            }
        }
    }
    
    public final void addLast(@NotNull final LockFreeLinkedListNode node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        while (true) {
            final Object prev2 = this.getPrev();
            if (prev2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode prev = (LockFreeLinkedListNode)prev2;
            if (prev.addNext(node, this)) {
                return;
            }
        }
    }
    
    @NotNull
    public final <T extends LockFreeLinkedListNode> AddLastDesc<T> describeAddLast(@NotNull final T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        return new AddLastDesc<T>(this, node);
    }
    
    public final boolean addLastIf(@NotNull final LockFreeLinkedListNode node, @NotNull final Function0<Boolean> condition) {
        final int $i$f$addLastIf = 0;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        final LockFreeLinkedListNode this_$iv = this;
        final int $i$f$makeCondAddOp = 0;
        final CondAddOp condAdd = (CondAddOp)new LockFreeLinkedListNode$makeCondAddOp.LockFreeLinkedListNode$makeCondAddOp$1((Function0)condition, node, node);
        while (true) {
            final Object prev2 = this.getPrev();
            if (prev2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode prev = (LockFreeLinkedListNode)prev2;
            switch (prev.tryCondAddNext(node, this, condAdd)) {
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    public final boolean addLastIfPrev(@NotNull final LockFreeLinkedListNode node, @NotNull final Function1<? super LockFreeLinkedListNode, Boolean> predicate) {
        final int $i$f$addLastIfPrev = 0;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        while (true) {
            final Object prev2 = this.getPrev();
            if (prev2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode prev = (LockFreeLinkedListNode)prev2;
            if (!predicate.invoke(prev)) {
                return false;
            }
            if (prev.addNext(node, this)) {
                return true;
            }
        }
    }
    
    public final boolean addLastIfPrevAndIf(@NotNull final LockFreeLinkedListNode node, @NotNull final Function1<? super LockFreeLinkedListNode, Boolean> predicate, @NotNull final Function0<Boolean> condition) {
        final int $i$f$addLastIfPrevAndIf = 0;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        final LockFreeLinkedListNode this_$iv = this;
        final int $i$f$makeCondAddOp = 0;
        final CondAddOp condAdd = (CondAddOp)new LockFreeLinkedListNode$makeCondAddOp.LockFreeLinkedListNode$makeCondAddOp$1((Function0)condition, node, node);
        while (true) {
            final Object prev2 = this.getPrev();
            if (prev2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode prev = (LockFreeLinkedListNode)prev2;
            if (!predicate.invoke(prev)) {
                return false;
            }
            switch (prev.tryCondAddNext(node, this, condAdd)) {
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    @PublishedApi
    public final boolean addNext(@NotNull final LockFreeLinkedListNode node, @NotNull final LockFreeLinkedListNode next) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        LockFreeLinkedListNode._prev$FU.lazySet(node, this);
        LockFreeLinkedListNode._next$FU.lazySet(node, next);
        if (!LockFreeLinkedListNode._next$FU.compareAndSet(this, next, node)) {
            return false;
        }
        node.finishAdd(next);
        return true;
    }
    
    @PublishedApi
    public final int tryCondAddNext(@NotNull final LockFreeLinkedListNode node, @NotNull final LockFreeLinkedListNode next, @NotNull final CondAddOp condAdd) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        Intrinsics.checkParameterIsNotNull(condAdd, "condAdd");
        LockFreeLinkedListNode._prev$FU.lazySet(node, this);
        LockFreeLinkedListNode._next$FU.lazySet(node, next);
        condAdd.oldNext = next;
        if (!LockFreeLinkedListNode._next$FU.compareAndSet(this, next, condAdd)) {
            return 0;
        }
        return (condAdd.perform(this) == null) ? 1 : 2;
    }
    
    public boolean remove() {
        while (true) {
            final Object next = this.getNext();
            if (next instanceof Removed) {
                return false;
            }
            if (next == this) {
                return false;
            }
            final Object o = next;
            if (o == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final Removed removed = ((LockFreeLinkedListNode)o).removed();
            if (LockFreeLinkedListNode._next$FU.compareAndSet(this, next, removed)) {
                this.finishRemove((LockFreeLinkedListNode)next);
                return true;
            }
        }
    }
    
    public final void helpRemove() {
        Object next;
        if (!((next = this.getNext()) instanceof Removed)) {
            next = null;
        }
        final Removed removed2 = (Removed)next;
        if (removed2 != null) {
            final Removed removed = removed2;
            this.finishRemove(removed.ref);
            return;
        }
        throw new IllegalStateException("Must be invoked on a removed node".toString());
    }
    
    @Nullable
    public final LockFreeLinkedListNode removeFirstOrNull() {
        while (true) {
            final Object next = this.getNext();
            if (next == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode first = (LockFreeLinkedListNode)next;
            if (first == this) {
                return null;
            }
            if (first.remove()) {
                return first;
            }
            first.helpDelete();
        }
    }
    
    @NotNull
    public final RemoveFirstDesc<LockFreeLinkedListNode> describeRemoveFirst() {
        return new RemoveFirstDesc<LockFreeLinkedListNode>(this);
    }
    
    private final void finishAdd(final LockFreeLinkedListNode next) {
        final LockFreeLinkedListNode $this$loop$iv = next;
        final int $i$f$loop = 0;
        while (true) {
            final Object nextPrev = $this$loop$iv._prev;
            final int n = 0;
            if (nextPrev instanceof Removed || this.getNext() != next) {
                return;
            }
            if (LockFreeLinkedListNode._prev$FU.compareAndSet(next, nextPrev, this)) {
                if (this.getNext() instanceof Removed) {
                    final Object o = nextPrev;
                    if (o == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    next.correctPrev((LockFreeLinkedListNode)o, null);
                }
            }
        }
    }
    
    private final void finishRemove(final LockFreeLinkedListNode next) {
        this.helpDelete();
        next.correctPrev(LockFreeLinkedListKt.unwrap(this._prev), null);
    }
    
    private final LockFreeLinkedListNode markPrev() {
        final LockFreeLinkedListNode $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object prev = $this$loop$iv._prev;
            final int n = 0;
            if (prev instanceof Removed) {
                return ((Removed)prev).ref;
            }
            LockFreeLinkedListNode head;
            if (prev == this) {
                head = this.findHead();
            }
            else {
                final Object o = prev;
                if (o == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
                head = (LockFreeLinkedListNode)o;
            }
            final Removed removedPrev = head.removed();
            if (LockFreeLinkedListNode._prev$FU.compareAndSet(this, prev, removedPrev)) {
                return (LockFreeLinkedListNode)prev;
            }
        }
    }
    
    private final LockFreeLinkedListNode findHead() {
        Object cur = this;
        while (!(cur instanceof LockFreeLinkedListHead)) {
            cur = ((LockFreeLinkedListNode)cur).getNextNode();
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (cur == this) {
                    throw new AssertionError();
                }
                continue;
            }
        }
        return (LockFreeLinkedListNode)cur;
    }
    
    @PublishedApi
    public final void helpDelete() {
        LockFreeLinkedListNode last = null;
        LockFreeLinkedListNode prev = this.markPrev();
        final Object next2 = this._next;
        if (next2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Removed");
        }
        LockFreeLinkedListNode next = ((Removed)next2).ref;
        while (true) {
            final Object nextNext = next.getNext();
            if (nextNext instanceof Removed) {
                next.markPrev();
                next = ((Removed)nextNext).ref;
            }
            else {
                final Object prevNext = prev.getNext();
                if (prevNext instanceof Removed) {
                    if (last != null) {
                        prev.markPrev();
                        LockFreeLinkedListNode._next$FU.compareAndSet(last, prev, ((Removed)prevNext).ref);
                        prev = last;
                        last = null;
                    }
                    else {
                        prev = LockFreeLinkedListKt.unwrap(prev._prev);
                    }
                }
                else if (prevNext != this) {
                    last = prev;
                    final Object o = prevNext;
                    if (o == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    prev = (LockFreeLinkedListNode)o;
                    if (prev == next) {
                        return;
                    }
                    continue;
                }
                else {
                    if (LockFreeLinkedListNode._next$FU.compareAndSet(prev, this, next)) {
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    private final LockFreeLinkedListNode correctPrev(final LockFreeLinkedListNode _prev, final OpDescriptor op) {
        LockFreeLinkedListNode prev = _prev;
        LockFreeLinkedListNode last = null;
        while (true) {
            final Object prevNext = prev._next;
            if (prevNext == op) {
                return prev;
            }
            if (prevNext instanceof OpDescriptor) {
                ((OpDescriptor)prevNext).perform(prev);
            }
            else if (prevNext instanceof Removed) {
                if (last != null) {
                    prev.markPrev();
                    LockFreeLinkedListNode._next$FU.compareAndSet(last, prev, ((Removed)prevNext).ref);
                    prev = last;
                    last = null;
                }
                else {
                    prev = LockFreeLinkedListKt.unwrap(prev._prev);
                }
            }
            else {
                final Object oldPrev = this._prev;
                if (oldPrev instanceof Removed) {
                    return null;
                }
                if (prevNext != this) {
                    last = prev;
                    final Object o = prevNext;
                    if (o == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    prev = (LockFreeLinkedListNode)o;
                }
                else {
                    if (oldPrev == prev) {
                        return null;
                    }
                    if (LockFreeLinkedListNode._prev$FU.compareAndSet(this, oldPrev, prev) && !(prev._prev instanceof Removed)) {
                        return null;
                    }
                    continue;
                }
            }
        }
    }
    
    public final void validateNode$kotlinx_coroutines_core(@NotNull final LockFreeLinkedListNode prev, @NotNull final LockFreeLinkedListNode next) {
        Intrinsics.checkParameterIsNotNull(prev, "prev");
        Intrinsics.checkParameterIsNotNull(next, "next");
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (prev != this._prev) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (next != this._next) {
                throw new AssertionError();
            }
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }
    
    public LockFreeLinkedListNode() {
        this._next = this;
        this._prev = this;
        this._removedRef = null;
    }
    
    static {
        _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
        _prev$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
        _removedRef$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0011\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "newNode", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "oldNext", "complete", "", "affected", "failure", "", "kotlinx-coroutines-core" })
    @PublishedApi
    public abstract static class CondAddOp extends AtomicOp<LockFreeLinkedListNode>
    {
        @JvmField
        @Nullable
        public LockFreeLinkedListNode oldNext;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode newNode;
        
        @Override
        public void complete(@NotNull final LockFreeLinkedListNode affected, @Nullable final Object failure) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            final boolean success = failure == null;
            final LockFreeLinkedListNode update = success ? this.newNode : this.oldNext;
            if (update != null && LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, update) && success) {
                final LockFreeLinkedListNode newNode = this.newNode;
                final LockFreeLinkedListNode oldNext = this.oldNext;
                if (oldNext == null) {
                    Intrinsics.throwNpe();
                }
                newNode.finishAdd(oldNext);
            }
        }
        
        public CondAddOp(@NotNull final LockFreeLinkedListNode newNode) {
            Intrinsics.checkParameterIsNotNull(newNode, "newNode");
            this.newNode = newNode;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\f\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\n\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\r2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u000fR\u001e\u0010\u001a\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00028\u00008\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u001e\u0010\u001d\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\u0005\u001a\u00060\u0001j\u0002`\u00028\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001e" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "T", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "queue", "node", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "next", "", "finishOnSuccess", "", "onPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "getOriginalNext", "originalNext", "kotlinx-coroutines-core" })
    public static class AddLastDesc<T extends LockFreeLinkedListNode> extends AbstractAtomicDesc
    {
        private volatile Object _affectedNode;
        private static final AtomicReferenceFieldUpdater _affectedNode$FU;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode queue;
        @JvmField
        @NotNull
        public final T node;
        
        @NotNull
        @Override
        protected final LockFreeLinkedListNode takeAffectedNode(@NotNull final OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                final Object prev2 = this.queue._prev;
                if (prev2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
                final LockFreeLinkedListNode prev = (LockFreeLinkedListNode)prev2;
                final Object next = prev._next;
                if (next == this.queue) {
                    return prev;
                }
                if (next == op) {
                    return prev;
                }
                if (next instanceof OpDescriptor) {
                    ((OpDescriptor)next).perform(prev);
                }
                else {
                    final LockFreeLinkedListNode affected = this.queue.correctPrev(prev, op);
                    if (affected != null) {
                        return affected;
                    }
                    continue;
                }
            }
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getAffectedNode() {
            return (LockFreeLinkedListNode)this._affectedNode;
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getOriginalNext() {
            return this.queue;
        }
        
        @Override
        protected boolean retry(@NotNull final LockFreeLinkedListNode affected, @NotNull final Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next != this.queue;
        }
        
        @Nullable
        @Override
        protected Object onPrepare(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            AddLastDesc._affectedNode$FU.compareAndSet(this, null, affected);
            return null;
        }
        
        @NotNull
        @Override
        protected Object updatedNext(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            LockFreeLinkedListNode._prev$FU.compareAndSet(this.node, this.node, affected);
            LockFreeLinkedListNode._next$FU.compareAndSet(this.node, this.node, this.queue);
            return this.node;
        }
        
        @Override
        protected void finishOnSuccess(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            this.node.finishAdd(this.queue);
        }
        
        public AddLastDesc(@NotNull final LockFreeLinkedListNode queue, @NotNull final T node) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            Intrinsics.checkParameterIsNotNull(node, "node");
            this.queue = queue;
            this.node = node;
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (this.node._next != this.node || this.node._prev != this.node) {
                    throw new AssertionError();
                }
            }
            this._affectedNode = null;
        }
        
        static {
            _affectedNode$FU = AtomicReferenceFieldUpdater.newUpdater(AddLastDesc.class, Object.class, "_affectedNode");
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\f\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010!\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0019\u0010'\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$¨\u0006(" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "T", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "queue", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "", "failure", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "next", "", "finishOnSuccess", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "onPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "node", "validatePrepared", "(Ljava/lang/Object;)Z", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "getOriginalNext", "originalNext", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "getResult", "()Ljava/lang/Object;", "result$annotations", "()V", "result", "kotlinx-coroutines-core" })
    public static class RemoveFirstDesc<T> extends AbstractAtomicDesc
    {
        private volatile Object _affectedNode;
        private static final AtomicReferenceFieldUpdater _affectedNode$FU;
        private volatile Object _originalNext;
        private static final AtomicReferenceFieldUpdater _originalNext$FU;
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode queue;
        
        public final T getResult() {
            final LockFreeLinkedListNode affectedNode = this.getAffectedNode();
            if (affectedNode == null) {
                Intrinsics.throwNpe();
            }
            return (T)affectedNode;
        }
        
        @NotNull
        @Override
        protected final LockFreeLinkedListNode takeAffectedNode(@NotNull final OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            final Object next = this.queue.getNext();
            if (next == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            return (LockFreeLinkedListNode)next;
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getAffectedNode() {
            return (LockFreeLinkedListNode)this._affectedNode;
        }
        
        @Nullable
        @Override
        protected final LockFreeLinkedListNode getOriginalNext() {
            return (LockFreeLinkedListNode)this._originalNext;
        }
        
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return (affected == this.queue) ? LockFreeLinkedListKt.getLIST_EMPTY() : null;
        }
        
        protected boolean validatePrepared(final T node) {
            return true;
        }
        
        @Override
        protected final boolean retry(@NotNull final LockFreeLinkedListNode affected, @NotNull final Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (!(next instanceof Removed)) {
                return false;
            }
            affected.helpDelete();
            return true;
        }
        
        @Nullable
        @Override
        protected final Object onPrepare(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (affected instanceof LockFreeLinkedListHead) {
                    throw new AssertionError();
                }
            }
            if (!this.validatePrepared(affected)) {
                return LockFreeLinkedListKt.access$getREMOVE_PREPARED$p();
            }
            RemoveFirstDesc._affectedNode$FU.compareAndSet(this, null, affected);
            RemoveFirstDesc._originalNext$FU.compareAndSet(this, null, next);
            return null;
        }
        
        @NotNull
        @Override
        protected final Object updatedNext(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next.removed();
        }
        
        @Override
        protected final void finishOnSuccess(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            affected.finishRemove(next);
        }
        
        public RemoveFirstDesc(@NotNull final LockFreeLinkedListNode queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.queue = queue;
            this._affectedNode = null;
            this._originalNext = null;
        }
        
        static {
            _affectedNode$FU = AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_affectedNode");
            _originalNext$FU = AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_originalNext");
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u0005H\u0014J \u0010\u0011\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\"\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0014J\u0014\u0010\u0017\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u0018H\u0014J \u0010\u0019\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$R\u001a\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u001b" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "()V", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "originalNext", "getOriginalNext", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "", "affected", "finishOnSuccess", "next", "onPrepare", "prepare", "retry", "", "takeAffectedNode", "Lkotlinx/coroutines/internal/OpDescriptor;", "updatedNext", "PrepareOp", "kotlinx-coroutines-core" })
    public abstract static class AbstractAtomicDesc extends AtomicDesc
    {
        @Nullable
        protected abstract LockFreeLinkedListNode getAffectedNode();
        
        @Nullable
        protected abstract LockFreeLinkedListNode getOriginalNext();
        
        @NotNull
        protected LockFreeLinkedListNode takeAffectedNode(@NotNull final OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            final LockFreeLinkedListNode affectedNode = this.getAffectedNode();
            if (affectedNode == null) {
                Intrinsics.throwNpe();
            }
            return affectedNode;
        }
        
        @Nullable
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return null;
        }
        
        protected boolean retry(@NotNull final LockFreeLinkedListNode affected, @NotNull final Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return false;
        }
        
        @Nullable
        protected abstract Object onPrepare(@NotNull final LockFreeLinkedListNode p0, @NotNull final LockFreeLinkedListNode p1);
        
        @NotNull
        protected abstract Object updatedNext(@NotNull final LockFreeLinkedListNode p0, @NotNull final LockFreeLinkedListNode p1);
        
        protected abstract void finishOnSuccess(@NotNull final LockFreeLinkedListNode p0, @NotNull final LockFreeLinkedListNode p1);
        
        @Nullable
        @Override
        public final Object prepare(@NotNull final AtomicOp<?> op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                final LockFreeLinkedListNode affected = this.takeAffectedNode(op);
                final Object next = affected._next;
                if (next == op) {
                    return null;
                }
                if (op.isDecided()) {
                    return null;
                }
                if (next instanceof OpDescriptor) {
                    ((OpDescriptor)next).perform(affected);
                }
                else {
                    final Object failure = this.failure(affected);
                    if (failure != null) {
                        return failure;
                    }
                    if (this.retry(affected, next)) {
                        continue;
                    }
                    final Object o = next;
                    if (o == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    final PrepareOp prepareOp = new PrepareOp((LockFreeLinkedListNode)o, (AtomicOp<? super LockFreeLinkedListNode>)op, this);
                    if (!LockFreeLinkedListNode._next$FU.compareAndSet(affected, next, prepareOp)) {
                        continue;
                    }
                    final Object prepFail = prepareOp.perform(affected);
                    if (prepFail == LockFreeLinkedListKt.access$getREMOVE_PREPARED$p()) {
                        continue;
                    }
                    return prepFail;
                }
            }
        }
        
        @Override
        public final void complete(@NotNull final AtomicOp<?> op, @Nullable final Object failure) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            final boolean success = failure == null;
            final LockFreeLinkedListNode affectedNode2 = this.getAffectedNode();
            if (affectedNode2 == null) {
                final AbstractAtomicDesc $this$run = this;
                final int n = 0;
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n2 = 0;
                    if (success) {
                        throw new AssertionError();
                    }
                }
                return;
            }
            final LockFreeLinkedListNode affectedNode = affectedNode2;
            final LockFreeLinkedListNode originalNext2 = this.getOriginalNext();
            if (originalNext2 != null) {
                final LockFreeLinkedListNode originalNext = originalNext2;
                final Object update = success ? this.updatedNext(affectedNode, originalNext) : originalNext;
                if (LockFreeLinkedListNode._next$FU.compareAndSet(affectedNode, op, update) && success) {
                    this.finishOnSuccess(affectedNode, originalNext);
                }
                return;
            }
            final AbstractAtomicDesc $this$run2 = this;
            final int n3 = 0;
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n4 = 0;
                if (success) {
                    throw new AssertionError();
                }
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "next", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "desc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/AtomicOp;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;)V", "perform", "", "affected", "kotlinx-coroutines-core" })
        private static final class PrepareOp extends OpDescriptor
        {
            @JvmField
            @NotNull
            public final LockFreeLinkedListNode next;
            @JvmField
            @NotNull
            public final AtomicOp<LockFreeLinkedListNode> op;
            @JvmField
            @NotNull
            public final AbstractAtomicDesc desc;
            
            @Nullable
            @Override
            public Object perform(@Nullable final Object affected) {
                if (affected == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
                final LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode)affected;
                final Object decision = this.desc.onPrepare((LockFreeLinkedListNode)affected, this.next);
                if (decision != null) {
                    if (decision == LockFreeLinkedListKt.access$getREMOVE_PREPARED$p()) {
                        final Removed removed = this.next.removed();
                        if (LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, removed)) {
                            ((LockFreeLinkedListNode)affected).helpDelete();
                        }
                    }
                    else {
                        this.op.tryDecide(decision);
                        LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, this.next);
                    }
                    return decision;
                }
                final Object update = this.op.isDecided() ? this.next : this.op;
                LockFreeLinkedListNode._next$FU.compareAndSet(affected, this, update);
                return null;
            }
            
            public PrepareOp(@NotNull final LockFreeLinkedListNode next, @NotNull final AtomicOp<? super LockFreeLinkedListNode> op, @NotNull final AbstractAtomicDesc desc) {
                Intrinsics.checkParameterIsNotNull(next, "next");
                Intrinsics.checkParameterIsNotNull(op, "op");
                Intrinsics.checkParameterIsNotNull(desc, "desc");
                this.next = next;
                this.op = (AtomicOp<LockFreeLinkedListNode>)op;
                this.desc = desc;
            }
        }
    }
}
