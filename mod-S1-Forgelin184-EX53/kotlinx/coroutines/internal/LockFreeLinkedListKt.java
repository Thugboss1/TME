// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.PublishedApi;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016*\u00020\u0001H\u0001\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u0016\u0010\t\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u001c\u0010\f\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u0005\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0010\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003\"\u0016\u0010\u0012\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0003*\n\u0010\u0017\"\u00020\u00182\u00020\u0018*\u001c\u0010\u0019\u001a\u0004\b\u0000\u0010\u001a\"\b\u0012\u0004\u0012\u0002H\u001a0\u001b2\b\u0012\u0004\u0012\u0002H\u001a0\u001b*\f\b\u0002\u0010\u001c\"\u00020\u00152\u00020\u0015*\u001c\u0010\u001d\u001a\u0004\b\u0000\u0010\u001a\"\b\u0012\u0004\u0012\u0002H\u001a0\u001e2\b\u0012\u0004\u0012\u0002H\u001a0\u001e¨\u0006\u001f" }, d2 = { "ALREADY_REMOVED", "", "ALREADY_REMOVED$annotations", "()V", "getALREADY_REMOVED", "()Ljava/lang/Object;", "CONDITION_FALSE", "CONDITION_FALSE$annotations", "getCONDITION_FALSE", "FAILURE", "", "FAILURE$annotations", "LIST_EMPTY", "LIST_EMPTY$annotations", "getLIST_EMPTY", "REMOVE_PREPARED", "SUCCESS", "SUCCESS$annotations", "UNDECIDED", "UNDECIDED$annotations", "unwrap", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "AbstractAtomicDesc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "AddLastDesc", "T", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Node", "RemoveFirstDesc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "kotlinx-coroutines-core" })
public final class LockFreeLinkedListKt
{
    public static final int UNDECIDED = 0;
    public static final int SUCCESS = 1;
    public static final int FAILURE = 2;
    @NotNull
    private static final Object CONDITION_FALSE;
    @NotNull
    private static final Object ALREADY_REMOVED;
    @NotNull
    private static final Object LIST_EMPTY;
    private static final Object REMOVE_PREPARED;
    
    @NotNull
    public static final Object getCONDITION_FALSE() {
        return LockFreeLinkedListKt.CONDITION_FALSE;
    }
    
    @NotNull
    public static final Object getALREADY_REMOVED() {
        return LockFreeLinkedListKt.ALREADY_REMOVED;
    }
    
    @NotNull
    public static final Object getLIST_EMPTY() {
        return LockFreeLinkedListKt.LIST_EMPTY;
    }
    
    @PublishedApi
    @NotNull
    public static final LockFreeLinkedListNode unwrap(@NotNull final Object $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "$this$unwrap");
        Object o = $this$unwrap;
        if (!($this$unwrap instanceof Removed)) {
            o = null;
        }
        final Removed removed = (Removed)o;
        LockFreeLinkedListNode ref;
        if (removed == null || (ref = removed.ref) == null) {
            ref = (LockFreeLinkedListNode)$this$unwrap;
        }
        return ref;
    }
    
    static {
        CONDITION_FALSE = new Symbol("CONDITION_FALSE");
        ALREADY_REMOVED = new Symbol("ALREADY_REMOVED");
        LIST_EMPTY = new Symbol("LIST_EMPTY");
        REMOVE_PREPARED = new Symbol("REMOVE_PREPARED");
    }
}
