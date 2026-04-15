// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\r\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e" }, d2 = { "Lkotlinx/coroutines/NodeList;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lkotlinx/coroutines/Incomplete;", "()V", "isActive", "", "()Z", "list", "getList", "()Lkotlinx/coroutines/NodeList;", "getString", "", "state", "toString", "kotlinx-coroutines-core" })
public final class NodeList extends LockFreeLinkedListHead implements Incomplete
{
    @Override
    public boolean isActive() {
        return true;
    }
    
    @NotNull
    @Override
    public NodeList getList() {
        return this;
    }
    
    @NotNull
    public final String getString(@NotNull final String state) {
        Intrinsics.checkParameterIsNotNull(state, "state");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        $this$buildString.append("List{");
        $this$buildString.append(state);
        $this$buildString.append("}[");
        boolean first = true;
        final LockFreeLinkedListHead this_$iv = this;
        final int $i$f$forEach = 0;
        final Object next = this_$iv.getNext();
        if (next == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode cur$iv = (LockFreeLinkedListNode)next; Intrinsics.areEqual(cur$iv, this_$iv) ^ true; cur$iv = cur$iv.getNextNode()) {
            if (cur$iv instanceof JobNode) {
                final JobNode node = (JobNode)cur$iv;
                final int n2 = 0;
                if (first) {
                    first = false;
                }
                else {
                    $this$buildString.append(", ");
                }
                $this$buildString.append(node);
            }
        }
        $this$buildString.append("]");
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugKt.getDEBUG() ? this.getString("Active") : super.toString();
    }
}
